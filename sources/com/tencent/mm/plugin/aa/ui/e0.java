package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class e0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f68426a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AAQueryListUI f68427b;

    public e0(AAQueryListUI aAQueryListUI, boolean z16) {
        this.f68427b = aAQueryListUI;
        this.f68426a = z16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.c cVar = (h65.c) obj;
        List list = (List) cVar.a(0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AAQueryListUI", "record list size: %s, h5Url: %s, lastFlag: %s", Integer.valueOf(list.size()), cVar.a(1), cVar.a(2));
        boolean zK0 = x8.K0((String) cVar.a(1));
        AAQueryListUI aAQueryListUI = this.f68427b;
        if (!zK0) {
            aAQueryListUI.f68271s = (String) cVar.a(1);
        }
        if (this.f68426a) {
            ((ArrayList) aAQueryListUI.f68265m.f68637d).clear();
        }
        w wVar = aAQueryListUI.f68265m;
        wVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AAQueryListAdapter", "addNewRecord: %s", list);
        if (list.size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AAQueryListAdapter", "addNewRecord size: %s", Integer.valueOf(list.size()));
            ((ArrayList) wVar.f68637d).addAll(list);
            wVar.notifyDataSetChanged();
        }
        Dialog dialog = aAQueryListUI.f68266n;
        if (dialog != null) {
            dialog.dismiss();
            aAQueryListUI.f68266n = null;
        }
        if (aAQueryListUI.f68264i.getVisibility() != 0) {
            aAQueryListUI.f68264i.setVisibility(0);
        }
        aAQueryListUI.f68267o = false;
        if (!((Boolean) cVar.a(2)).booleanValue()) {
            aAQueryListUI.f68268p = true;
        }
        if (aAQueryListUI.f68264i.getFooterViewsCount() > 0) {
            aAQueryListUI.f68264i.removeFooterView(aAQueryListUI.f68269q);
        }
        if (aAQueryListUI.f68268p) {
            if (x8.K0(aAQueryListUI.f68271s)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AAQueryListUI", "empty h5 url!", null);
                aAQueryListUI.f68270r.setVisibility(8);
            } else {
                TextView bottomLinkTv = aAQueryListUI.f68270r.getBottomLinkTv();
                bottomLinkTv.setClickable(true);
                bottomLinkTv.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(aAQueryListUI));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(aAQueryListUI.getString(R.string.f45706a6));
                spannableStringBuilder.setSpan(new b(new f0(aAQueryListUI)), 0, spannableStringBuilder.length(), 18);
                bottomLinkTv.setText(spannableStringBuilder);
            }
            if (aAQueryListUI.f68270r.getVisibility() == 0) {
                aAQueryListUI.f68264i.addFooterView(aAQueryListUI.f68270r, null, false);
            }
        }
        return null;
    }
}

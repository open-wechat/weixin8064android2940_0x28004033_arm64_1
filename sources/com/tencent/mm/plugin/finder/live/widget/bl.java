package com.tencent.mm.plugin.finder.live.widget;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class bl implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ kl f111348d;

    public bl(kl klVar) {
        this.f111348d = klVar;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        kl klVar = this.f111348d;
        String str = klVar.f112343y;
        if (!(str.length() > 0)) {
            str = null;
        }
        if (str != null && (3 == i16 || keyEvent.getAction() == 66)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLinkInviteAnchorWidget", "loadSearchData query:" + klVar.f112343y, null);
            klVar.f112334p.setVisibility(8);
            View view = klVar.f112335q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveLinkInviteAnchorWidget", "loadSearchData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLinkInviteAnchorWidget", "loadSearchData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            klVar.f112342x.clear();
            klVar.f112344z = 0;
            klVar.A = null;
            klVar.B = md2.j4.f304079a.m();
            String str2 = klVar.f112343y;
            if (!(str2 == null || str2.length() == 0)) {
                bv4.m mVarC = bv4.n0.c(dz0.pa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                String query = klVar.f112343y;
                int i17 = klVar.f112344z;
                String requestId = klVar.B;
                com.tencent.mm.protobuf.g gVar = klVar.A;
                kotlin.jvm.internal.o.g(query, "query");
                kotlin.jvm.internal.o.g(requestId, "requestId");
                rg0.j1.d().g(new g32.h6(query, i17, requestId, gVar, 11, null, null, null, null, null, false, com.tencent.mm.plugin.appbrand.jsapi.wb.CTRL_INDEX, null));
                rg0.j1.d().a(3820, klVar);
            }
            com.tencent.mm.sdk.platformtools.x8.s0(klVar.f112333o);
        }
        return true;
    }
}

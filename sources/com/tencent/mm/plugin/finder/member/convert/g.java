package com.tencent.mm.plugin.finder.member.convert;

import android.content.Intent;
import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.LinkedList;
import ph5.d0;
import wq4.q04;

/* loaded from: classes.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q04 f114214d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f114215e;

    /* renamed from: f */
    public final /* synthetic */ s0 f114216f;

    public g(q04 q04Var, BaseFinderFeed baseFinderFeed, s0 s0Var) {
        this.f114214d = q04Var;
        this.f114215e = baseFinderFeed;
        this.f114216f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/convert/MemberImageConvert$refreshPosterMedia$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        StringBuilder sb6 = new StringBuilder();
        q04 q04Var = this.f114214d;
        sb6.append(q04Var.getString(0));
        sb6.append(q04Var.getString(18));
        intent.putExtra("nowUrl", sb6.toString());
        intent.putExtra("thumbUrl", q04Var.getString(1) + q04Var.getString(19));
        BaseFinderFeed baseFinderFeed = this.f114215e;
        LinkedList<q04> mediaList = baseFinderFeed.getFeedObject().getMediaList();
        ArrayList arrayList2 = new ArrayList(d0.q(mediaList, 10));
        for (q04 q04Var2 : mediaList) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(q04Var2.getString(0));
            String string = q04Var2.getString(18);
            if (string == null) {
                string = "";
            }
            sb7.append(string);
            arrayList2.add(sb7.toString());
        }
        intent.putExtra("urlList", (String[]) arrayList2.toArray(new String[0]));
        intent.putExtra("isFromWebView", false);
        intent.putExtra("ShowIndicator", false);
        if (baseFinderFeed.getFeedObject().getMediaList().size() > 0) {
            intent.putExtra("ShowGalleryIndicator", true);
        }
        intent.putExtra("BottomSheetStyle", 0);
        intent.putExtra("shouldShowScanQrCodeMenu", true);
        oq4.l.j(this.f114216f.f20431e, "subapp", ".ui.gallery.GestureGalleryUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/convert/MemberImageConvert$refreshPosterMedia$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

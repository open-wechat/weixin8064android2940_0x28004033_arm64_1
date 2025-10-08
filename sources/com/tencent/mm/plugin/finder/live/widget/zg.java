package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import wq4.jo1;
import wq4.po1;

/* loaded from: classes3.dex */
public final class zg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jo1 f113797d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ah f113798e;

    public zg(jo1 jo1Var, ah ahVar) {
        this.f113797d = jo1Var;
        this.f113798e = ahVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansModifyGiftWidget$updateViews$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("selectGift click dot, ");
        po1 po1Var = new po1();
        jo1 gift = this.f113797d;
        com.tencent.mm.protobuf.g byteString = gift.getByteString(15);
        byte[] bArr = byteString != null ? byteString.f181696a : null;
        if (bArr == null) {
            po1Var = null;
        } else {
            try {
                po1Var.parseFrom(bArr);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        sb6.append(po1Var != null ? po1Var.getString(1) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFansModifyGiftWidget", sb6.toString(), null);
        kotlin.jvm.internal.o.f(gift, "$gift");
        this.f113798e.g(gift);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansModifyGiftWidget$updateViews$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

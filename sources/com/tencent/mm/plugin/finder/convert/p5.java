package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.be2;

/* loaded from: classes2.dex */
public final class p5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98538d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ be2 f98539e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w5 f98540f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f98541g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderItem f98542h;

    public p5(c75.s0 s0Var, be2 be2Var, w5 w5Var, View view, FinderItem finderItem) {
        this.f98538d = s0Var;
        this.f98539e = be2Var;
        this.f98540f = w5Var;
        this.f98541g = view;
        this.f98542h = finderItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshPromotionInfo$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        w5 w5Var = this.f98540f;
        View view2 = this.f98541g;
        FinderItem finderItem = this.f98542h;
        c75.s0 s0Var = this.f98538d;
        sVar.f135536d = new o5(sVar, w5Var, view2, finderItem, s0Var);
        y42.t2 t2Var = y42.t2.f429717a;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) this.f98539e.getCustom(2);
        kotlin.jvm.internal.o.d(finderJumpInfo);
        y42.t2.I(t2Var, context, new y42.l0(finderJumpInfo), null, sVar, null, 20, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshPromotionInfo$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

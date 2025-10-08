package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.h30;

/* loaded from: classes2.dex */
public final class i3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h30 f97983d;

    /* renamed from: e */
    public final /* synthetic */ String f97984e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f97985f;

    /* renamed from: g */
    public final /* synthetic */ f4 f97986g;

    /* renamed from: h */
    public final /* synthetic */ sf2.y0 f97987h;

    public i3(h30 h30Var, String str, c75.s0 s0Var, f4 f4Var, sf2.y0 y0Var) {
        this.f97983d = h30Var;
        this.f97984e = str;
        this.f97985f = s0Var;
        this.f97986g = f4Var;
        this.f97987h = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$24$3$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) this.f97983d.getCustom(1);
        kotlin.jvm.internal.o.d(finderJumpInfo);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedCommentConvert", "onItemClick click, " + this.f97984e + " jumpInfo=" + j42.b0.d(finderJumpInfo), null);
        y42.t2 t2Var = y42.t2.f429717a;
        Context context = this.f97985f.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        y42.l0 l0Var = new y42.l0(finderJumpInfo);
        l0Var.f429616f = this.f97986g.f97746g;
        l0Var.f429617g = this.f97987h.f355659d.y0();
        l0Var.f429627q = CdnLogic.kAppTypeTingImage;
        y42.t2.g(t2Var, context, l0Var, 0, this.f97985f, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$24$3$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

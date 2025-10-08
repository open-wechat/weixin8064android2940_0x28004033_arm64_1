package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class vl implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f99095d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f99096e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ lm f99097f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99098g;

    public vl(FinderVideoLayout finderVideoLayout, sf2.r1 r1Var, lm lmVar, c75.s0 s0Var) {
        this.f99095d = finderVideoLayout;
        this.f99096e = r1Var;
        this.f99097f = lmVar;
        this.f99098g = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$convertMedia$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = this.f99095d.isSelectedToPlay;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoConvert", "setOnClickListener onMediaClick  " + this.f99096e + ", isViewSelected=" + z16, null);
        if (z16) {
            lm.I1(this.f99097f, this.f99098g, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$convertMedia$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

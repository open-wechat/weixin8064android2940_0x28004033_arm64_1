package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.R;
import wq4.lh4;

/* loaded from: classes.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f117308d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f117309e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f117310f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ lh4 f117311g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(kotlin.jvm.internal.c0 c0Var, h3 h3Var, di5.l lVar, lh4 lh4Var) {
        super(0);
        this.f117308d = c0Var;
        this.f117309e = h3Var;
        this.f117310f = lVar;
        this.f117311g = lh4Var;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f117308d.f292771d) {
            this.f117310f.invoke(this.f117311g);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderProfileDraftUIC", "getDetail failed.", null);
            h3 h3Var = this.f117309e;
            tw4.u7.makeText(h3Var.getContext(), h3Var.getString(R.string.dgq), 0).show();
        }
        return oh5.f0.f319900a;
    }
}

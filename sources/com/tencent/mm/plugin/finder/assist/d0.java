package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;
import wq4.nn0;

/* loaded from: classes2.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f96597d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f96598e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f96599f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f96600g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f96601h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f96602i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(j0 j0Var, Context context, Intent intent, int i16, int i17, String str) {
        super(1);
        this.f96597d = j0Var;
        this.f96598e = context;
        this.f96599f = intent;
        this.f96600g = i16;
        this.f96601h = i17;
        this.f96602i = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar != null) {
            ff2.f.f228669a.g(this.f96602i, fVar);
        }
        if (fVar != null && fVar.f66520a == 0 && fVar.f66521b == 0) {
            j0 j0Var = this.f96597d;
            Context context = this.f96598e;
            Intent intent = this.f96599f;
            int i16 = this.f96600g;
            int i17 = this.f96601h;
            String str = this.f96602i;
            nn0 nn0Var = (nn0) fVar.f66523d;
            Integer numValueOf = nn0Var != null ? Integer.valueOf(nn0Var.f405818d) : null;
            nn0 nn0Var2 = (nn0) fVar.f66523d;
            j0Var.Bf(context, intent, i16, i17, str, numValueOf, nn0Var2 != null ? Integer.valueOf(nn0Var2.f405819e) : null);
        } else {
            this.f96597d.Bf(this.f96598e, this.f96599f, this.f96600g, this.f96601h, this.f96602i, null, null);
        }
        return oh5.f0.f319900a;
    }
}

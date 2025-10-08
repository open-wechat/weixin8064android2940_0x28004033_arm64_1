package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes9.dex */
public final class l1 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f99901d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f99902e;

    public l1(s1 s1Var) {
        this.f99902e = s1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        j9 it = (j9) obj;
        kotlin.jvm.internal.o.g(it, "it");
        s1 s1Var = this.f99902e;
        boolean z16 = it.f99557a;
        ra raVar = it.f99559c;
        if (!z16 || this.f99901d) {
            if (!z16) {
                s1Var.f100109n = null;
                s1Var.f100110o = f1.f99689d;
            }
            if (raVar != null && raVar.G0("FinderEntrance")) {
                s1Var.f100111p |= 256;
            } else {
                if (raVar != null && raVar.G0("FinderLiveEntrance")) {
                    s1Var.f100111p |= 512;
                }
            }
        } else {
            s1Var.ma("tabChange");
            oh5.l lVarGa = s1Var.ga(true);
            s1Var.f100109n = (ra) lVarGa.f319907d;
            s1Var.f100110o = (f1) lVarGa.f319908e;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.NewDiscoveryRedDotHandler", String.valueOf(raVar), null);
        }
        this.f99901d = z16;
    }
}

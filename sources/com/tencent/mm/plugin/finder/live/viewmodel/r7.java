package com.tencent.mm.plugin.finder.live.viewmodel;

import wq4.ny2;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class r7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w7 f110913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f110914e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f110915f;

    public r7(w7 w7Var, String str, String str2) {
        this.f110913d = w7Var;
        this.f110914e = str;
        this.f110915f = str2;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        String string;
        kotlinx.coroutines.flow.i2 i2Var;
        ny2 ny2Var;
        zw2 zw2Var;
        if (g4Var.z()) {
            com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f110913d.f111027g;
            if (iVar == null || (i2Var = ((zd2.z0) iVar.P0(zd2.z0.class)).f444365i) == null || (ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) i2Var).getValue()) == null || (zw2Var = (zw2) ny2Var.getCustom(1)) == null || (string = zw2Var.getString(20)) == null) {
                string = "";
            }
            boolean z16 = string.length() == 0;
            String str = this.f110914e;
            if (z16) {
                g4Var.f(1, str);
            } else {
                g4Var.o(1, str, string);
            }
            g4Var.f(2, this.f110915f);
        }
    }
}

package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.InputStream;

/* loaded from: classes3.dex */
public final class ea extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ka f106488d;

    /* renamed from: e */
    public final /* synthetic */ String f106489e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea(ka kaVar, String str) {
        super(0);
        this.f106488d = kaVar;
        this.f106489e = str;
    }

    @Override // di5.a
    public Object invoke() {
        ka kaVar = this.f106488d;
        kaVar.K0(0);
        String str = this.f106489e;
        if (com.tencent.mm.vfs.w6.k(str == null ? "" : str)) {
            com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str != null ? str : "");
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            InputStream inputStreamE = com.tencent.mm.vfs.w6.E(z7VarA, com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null));
            kotlin.jvm.internal.o.f(inputStreamE, "openRead(...)");
            Bitmap bitmapK = com.tencent.mm.sdk.platformtools.x.K(inputStreamE);
            kaVar.f107146q.setImageDrawable(new BitmapDrawable(kaVar.f3734d.getContext().getResources(), bitmapK));
            ((zd2.v0) kaVar.P0(zd2.v0.class)).A4 = bitmapK;
        } else if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.s0(str != null ? str : ""));
            cVarA.f247285d = new da(kaVar);
            cVarA.f();
        }
        com.tencent.mm.sdk.platformtools.m2.j(kaVar.f107145p, "liveCoverUrl:" + str + ", business(LiveCommonSlice::class.java).audioModeHolderBm:" + ((zd2.v0) kaVar.P0(zd2.v0.class)).A4, null);
        return oh5.f0.f319900a;
    }
}

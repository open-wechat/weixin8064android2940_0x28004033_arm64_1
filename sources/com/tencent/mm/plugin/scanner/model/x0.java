package com.tencent.mm.plugin.scanner.model;

import android.content.Context;
import android.content.res.AssetManager;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;

/* loaded from: classes3.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f149757d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f149758e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(Context context, boolean z16) {
        super(1);
        this.f149757d = context;
        this.f149758e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Throwable {
        AssetManager assets = (AssetManager) obj;
        kotlin.jvm.internal.o.g(assets, "assets");
        a1 a1Var = a1.f149479a;
        Context context = this.f149757d;
        z7 z7VarA = z7.a(a1Var.b(context));
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
        com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        String str2 = a1Var.b(context) + "csc_detect_model.bin";
        boolean z16 = this.f149758e;
        a1.a(a1Var, assets, "scan_goods/version/csc_detect_model.bin", str2, z16);
        a1.a(a1Var, assets, "scan_goods/version/csc_detect_model.param", a1Var.b(context) + "csc_detect_model.param", z16);
        a1.a(a1Var, assets, "scan_goods/version/csc_scancls_model.bin", a1Var.b(context) + "csc_scancls_model.bin", z16);
        a1.a(a1Var, assets, "scan_goods/version/csc_scancls_model.param", a1Var.b(context) + "csc_scancls_model.param", z16);
        return oh5.f0.f319900a;
    }
}

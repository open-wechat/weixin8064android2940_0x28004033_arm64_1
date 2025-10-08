package nz4;

import android.content.Intent;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.storage.i8;

/* loaded from: classes13.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f315709d;

    public m(v vVar) {
        this.f315709d = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        v vVar = this.f315709d;
        if (vVar.f315765e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadBasicUIC", "onDownLoadImpl hasTryOpen", null);
            return;
        }
        boolean z16 = true;
        vVar.f315765e = true;
        jy4.e eVarK3 = vVar.K3();
        if (eVarK3 == null || (str = eVarK3.f284748w) == null) {
            str = "";
        }
        jy4.e eVarK32 = vVar.K3();
        Integer numValueOf = eVarK32 != null ? Integer.valueOf(eVarK32.f284744s) : null;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.File.FileDownLoadBasicUIC", "onDownLoadImpl appDataType = " + numValueOf, null);
        if (numValueOf == null || numValueOf.intValue() != 0) {
            if ((numValueOf != null && numValueOf.intValue() == 74) || (numValueOf != null && numValueOf.intValue() == 6)) {
                vVar.a4(str, numValueOf.intValue());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadBasicUIC", "onDownLoadImpl", null);
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                if (vVar.O3()) {
                    z16 = false;
                } else {
                    ft4.f fVarD3 = vVar.D3();
                    if (fVarD3 != null) {
                        fVarD3.v(new jy4.r());
                    }
                }
                if (!z16) {
                    vVar.Y3();
                }
            } else if (numValueOf != null && numValueOf.intValue() == 7) {
                Intent intent = new Intent();
                jy4.e eVarK33 = vVar.K3();
                i8 i8Var = eVarK33 != null ? eVarK33.f284733e : null;
                intent.putExtra("App_MsgId", i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
                intent.putExtra("App_MsgTalker", i8Var != null ? i8Var.V0() : null);
                BaseMvvmActivity baseMvvmActivityC3 = vVar.C3();
                if (baseMvvmActivityC3 != null) {
                    baseMvvmActivityC3.setResult(-1, intent);
                    baseMvvmActivityC3.finish();
                }
            } else {
                vVar.U3(0);
                ft4.f fVarD32 = vVar.D3();
                if (fVarD32 != null) {
                    fVarD32.v(new jy4.x());
                }
                vVar.V3(8);
            }
        } else if (!vVar.a4(str, numValueOf.intValue())) {
            vVar.V3(8);
            vVar.M3().b().setVisibility(8);
            jy4.e eVarK34 = vVar.K3();
            String str2 = eVarK34 != null ? eVarK34.f284748w : null;
            ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).getClass();
            String strG = com.tencent.mm.pluginsdk.ui.tools.f.g(str2);
            kotlin.jvm.internal.o.f(strG, "getMimeTypeByExt(...)");
            if (yy0.t1.b(strG)) {
                vVar.M3().g().setVisibility(8);
                vVar.U3(8);
            } else {
                vVar.U3(0);
                ft4.f fVarD33 = vVar.D3();
                if (fVarD33 != null) {
                    fVarD33.v(new jy4.x());
                }
            }
            vVar.X3();
        }
        ft4.f fVarD34 = vVar.D3();
        if (fVarD34 != null) {
            fVarD34.v(new jy4.r());
        }
    }
}

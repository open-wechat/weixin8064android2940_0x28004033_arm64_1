package fl3;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerImageLoaderDemoUI;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.storage.i8;
import gl.v7;
import java.security.NoSuchAlgorithmException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.g9;

/* loaded from: classes7.dex */
public final class j2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerImageLoaderDemoUI f231396d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pe0.k f231397e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(RepairerImageLoaderDemoUI repairerImageLoaderDemoUI, pe0.k kVar, Continuation continuation) {
        super(2, continuation);
        this.f231396d = repairerImageLoaderDemoUI;
        this.f231397e = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j2(this.f231396d, this.f231397e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws NoSuchAlgorithmException {
        j2 j2Var = (j2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        lt4.d0 d0VarI = v7.f253138y0.i();
        d0VarI.f300465d = v7.f253129p1.i(new Integer(3)).d(v7.f253130q1.i(new Integer(0)));
        d0VarI.e(v7.f253131r1.u());
        d0VarI.c(1, 0);
        lt4.g0 g0VarA = d0VarI.a();
        xu4.a0 a0Var = rg0.j1.u().f345459f;
        if (!a0Var.z()) {
            a0Var = null;
        }
        i8 i8Var = (i8) g0VarA.o(a0Var, i8.class);
        if (i8Var != null) {
            String strR = com.tencent.mm.storage.d3.E4(i8Var.V0()) ? g9.r(i8Var.j()) : i8Var.j();
            on4.d dVar = new on4.d();
            kotlin.jvm.internal.o.d(strR);
            dVar.fromXml(strR);
            String str = "RepairerDragComponentDemoUI_" + i8Var.getMsgId() + "_mid";
            RepairerImageLoaderDemoUI repairerImageLoaderDemoUI = this.f231396d;
            String strO = new com.tencent.mm.vfs.r6((com.tencent.mm.vfs.r6) ((oh5.n) repairerImageLoaderDemoUI.m).getValue(), str).o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            iu0.a aVar2 = new iu0.a(str);
            String strC = dVar.o().C();
            if (strC == null || wk5.n0.K(strC)) {
                String strO2 = dVar.o().o();
                if (strO2 == null) {
                    strO2 = "";
                }
                aVar2.f272434b = strO2;
                String strK = dVar.o().k();
                if (strK == null) {
                    strK = "";
                }
                aVar2.f272435c = strK;
                String md52 = dVar.o().getMd5();
                aVar2.f272438f = md52 != null ? md52 : "";
                aVar2.f272439g = dVar.o().getLength();
                aVar2.f272436d = 2;
            } else {
                String strP = dVar.o().P();
                if (strP == null) {
                    strP = "";
                }
                aVar2.f272434b = strP;
                String strK2 = dVar.o().k();
                if (strK2 == null) {
                    strK2 = "";
                }
                aVar2.f272435c = strK2;
                aVar2.f272436d = 19;
                String md53 = dVar.o().getMd5();
                aVar2.f272438f = md53 != null ? md53 : "";
                aVar2.f272439g = dVar.o().H();
            }
            aVar2.f272437e = strO;
            wv.h hVar = (wv.h) ((pe0.k0) bv4.n0.c(pe0.k0.class));
            pe0.k kVar = this.f231397e;
            String strAa = hVar.aa(kVar, aVar2);
            pe0.n0 n0Var = (pe0.n0) bv4.n0.c(pe0.n0.class);
            hl.y1 y1Var = (hl.y1) ((oh5.n) repairerImageLoaderDemoUI.f).getValue();
            if (y1Var.f263063d == null) {
                y1Var.f263063d = (ImageView) y1Var.f263060a.findViewById(R.id.bdm);
            }
            ct4.z zVarYa = ((qy2.g) n0Var).ya(strAa, kVar, y1Var.f263063d, strO);
            zVarYa.l("KeyCdnParams", aVar2);
            LifecycleScope lifecycleScopeL6 = repairerImageLoaderDemoUI.L6();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(lifecycleScopeL6, kotlinx.coroutines.internal.b0.f293133a, null, new i2(repairerImageLoaderDemoUI, zVarYa, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}

package q23;

import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.plugin.appbrand.jsruntime.l1;
import com.tencent.mm.vfs.w6;
import yr.n3;

/* loaded from: classes8.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332622d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(b1 b1Var) {
        super(0);
        this.f332622d = b1Var;
    }

    @Override // di5.a
    public Object invoke() throws Exception {
        DisplayMetrics displayMetricsD = js4.e.d();
        com.tencent.magicbrush.a aVar = new com.tencent.magicbrush.a();
        b1 b1Var = this.f332622d;
        String bizName = b1Var.A;
        kotlin.jvm.internal.o.g(bizName, "bizName");
        String strConcat = "MB.".concat(wk5.p0.y0(wk5.n0.T(bizName, "Magic"), 10));
        kotlin.jvm.internal.o.g(strConcat, "<set-?>");
        ki5.v[] vVarArr = com.tencent.magicbrush.b0.G;
        aVar.f30053t.b(aVar, vVarArr[11], strConcat);
        aVar.e(ng.b.NativeLocker);
        ki5.v vVar = vVarArr[9];
        Boolean bool = Boolean.FALSE;
        aVar.f30051r.b(aVar, vVar, bool);
        aVar.f(b1Var.f332569t.getNativeHandle());
        aVar.f30037d.b(aVar, vVarArr[0], Float.valueOf(displayMetricsD.density));
        aVar.f30038e.b(aVar, vVarArr[1], Integer.valueOf((int) (displayMetricsD.widthPixels / displayMetricsD.density)));
        aVar.f30039f.b(aVar, vVarArr[2], Integer.valueOf((int) (displayMetricsD.heightPixels / displayMetricsD.density)));
        aVar.f30047n.b(aVar, vVarArr[7], bool);
        aVar.f30045l.b(aVar, vVarArr[5], bool);
        aVar.f30057x.b(aVar, vVarArr[15], Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_minigame_enable_program_binary, 0) == 1));
        ((xr.k) ((n3) bv4.n0.c(n3.class))).getClass();
        String strA = l1.a();
        kotlin.jvm.internal.o.f(strA, "retrieveMBShaderCachePath(...)");
        aVar.g(strA);
        ki5.v vVar2 = vVarArr[16];
        com.tencent.magicbrush.c cVar = aVar.f30058y;
        Object objA = cVar.a(aVar, vVar2);
        kotlin.jvm.internal.o.f(objA, "<get-programBinaryPath>(...)");
        if (!TextUtils.isEmpty((String) objA)) {
            Object objA2 = cVar.a(aVar, vVarArr[16]);
            kotlin.jvm.internal.o.f(objA2, "<get-programBinaryPath>(...)");
            aVar.g(String.valueOf(w6.i((String) objA2, true)));
        }
        oh5.g gVar = b1.M;
        aVar.f30056w.b(aVar, vVarArr[14], Float.valueOf(((Number) ((oh5.n) b1.M).getValue()).intValue()));
        aVar.f30034a = b1Var.f332556d;
        aVar.f30036c = new j(b1Var);
        String strD = vj0.b.D();
        kotlin.jvm.internal.o.f(strD, "DATAROOT_SDCARD_PATH(...)");
        aVar.f30050q.b(aVar, vVarArr[8], strD);
        aVar.f30035b = b1Var.F();
        aVar.f30042i = b1Var;
        aVar.f30040g = new k(b1Var);
        aVar.f30059z.b(aVar, vVarArr[17], bool);
        aVar.A.b(aVar, vVarArr[18], bool);
        aVar.B.b(aVar, vVarArr[19], new m());
        MagicBrush magicBrushH = aVar.h();
        kotlin.jvm.internal.o.d(magicBrushH);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        vs4.c.a();
        magicBrushH.f30027k.a(new g(b1Var));
        magicBrushH.f30020d.setMaxDecodeDimension(8192, 8192);
        magicBrushH.f30020d.addImageStreamFetcher(new h(b1Var), true);
        magicBrushH.f30028l.a(new i(b1Var));
        b1Var.f332567r = magicBrushH;
        return oh5.f0.f319900a;
    }
}

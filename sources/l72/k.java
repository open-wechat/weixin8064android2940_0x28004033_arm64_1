package l72;

import android.graphics.Rect;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePlayer;
import ei0.v0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import lc0.a0;
import lc0.y;
import ni0.s;
import ri0.a2;
import wm4.c2;
import wm4.d2;
import wm4.k4;
import wm4.z0;
import xd2.p;
import xh0.t;
import zk5.w;
import zk5.x0;

/* loaded from: classes3.dex */
public final class k extends d72.b implements h72.c {

    /* renamed from: m, reason: collision with root package name */
    public final Map f296379m;

    /* renamed from: n, reason: collision with root package name */
    public w f296380n;

    /* renamed from: o, reason: collision with root package name */
    public q2 f296381o;

    /* renamed from: p, reason: collision with root package name */
    public l92.b f296382p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f296383q;

    /* renamed from: r, reason: collision with root package name */
    public final Map f296384r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f296379m = new LinkedHashMap();
        this.f296384r = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:262:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.graphics.Rect, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v51 */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object N3(l72.k r33, l72.a r34, wm4.x0 r35, kotlin.coroutines.Continuation r36) {
        /*
            Method dump skipped, instructions count: 1582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l72.k.N3(l72.k, l72.a, wm4.x0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Float[] R3(k kVar, h0 h0Var, h0 h0Var2) {
        p pVar = (p) h0Var.f292782d;
        Float[] fArrS3 = kVar.S3(pVar != null ? pVar.f422719a : null);
        p pVar2 = (p) h0Var2.f292782d;
        Float[] fArrS32 = kVar.S3(pVar2 != null ? pVar2.f422719a : null);
        float f16 = 0.5f;
        if (fArrS3 == null || fArrS32 == null) {
            m2.e("FinderLivePkGiftAnimationScheduleController", "#computatioStartPosBoundary something null. just return direct", null);
            return new Float[]{Float.valueOf(0.5f), Float.valueOf(0.5f)};
        }
        float f17 = fArrS3[0].floatValue() < fArrS32[0].floatValue() ? 0.0f : fArrS3[0].floatValue() > fArrS32[0].floatValue() ? 1.0f : 0.5f;
        if (fArrS3[1].floatValue() < fArrS32[1].floatValue()) {
            f16 = 0.0f;
        } else if (fArrS3[1].floatValue() > fArrS32[1].floatValue()) {
            f16 = 1.0f;
        }
        return new Float[]{Float.valueOf(f17), Float.valueOf(f16)};
    }

    @Override // h72.c
    public void O1(l92.b micInfoData) {
        kotlin.jvm.internal.o.g(micInfoData, "micInfoData");
        this.f296382p = micInfoData;
        v0 v0VarD3 = D3();
        if ((v0VarD3 != null && v0VarD3.V()) && !this.f296383q) {
            this.f296383q = true;
            m2.j("FinderLivePkGiftAnimationScheduleController", "#onMicInfoChanged isCurrentVisitorOnMic=" + this.f296383q, null);
            Q3();
            P3();
            return;
        }
        v0 v0VarD32 = D3();
        if (((v0VarD32 == null || v0VarD32.V()) ? false : true) && this.f296383q) {
            this.f296383q = false;
            m2.j("FinderLivePkGiftAnimationScheduleController", "#onMicInfoChanged isCurrentVisitorOnMic=" + this.f296383q, null);
            Q3();
            P3();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0361  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O3(ld2.g1 r39) {
        /*
            Method dump skipped, instructions count: 923
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l72.k.O3(ld2.g1):void");
    }

    public final void P3() {
        xh0.w wVar;
        yh0.o oVar;
        v0 v0VarD3 = D3();
        if (v0VarD3 != null && (v0VarD3 instanceof s) && (wVar = ((s) v0VarD3).G1.f356126a) != null && (wVar instanceof t)) {
            TXLivePlayer tXLivePlayerM = ((t) wVar).m();
            if ((tXLivePlayerM instanceof yh0.i) && (oVar = ((yh0.i) tXLivePlayerM).f436889b) != null) {
                oVar.D2(null);
            }
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f296379m;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ((a2) ((b) entry.getValue()).f296343a).b();
            d2 d2Var = (d2) ((b) entry.getValue()).f296344b;
            d2Var.getClass();
            m2.j("FinderLivePkGiftEffect", "#destroy", null);
            z0 z0Var = d2Var.f393726a;
            z0Var.getClass();
            c2 c16 = d2Var.f393734i;
            kotlin.jvm.internal.o.g(c16, "c");
            z0Var.f393978a.remove(c16);
            d2Var.f393730e = null;
            d2Var.f393732g = null;
            v0 v0VarD32 = D3();
            if (v0VarD32 != null) {
                v0VarD32.g0((String) entry.getKey(), null);
            }
            m2.j("FinderLivePkGiftAnimationScheduleController", "#destroyAndClearAllWeEffectInstance sdkId=" + ((String) entry.getKey()), null);
        }
        linkedHashMap.clear();
    }

    public final void Q3() {
        q2 q2Var = this.f296381o;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        w wVar = this.f296380n;
        if (wVar != null) {
            x0.a(wVar, null, 1, null);
        }
        ((LinkedHashMap) this.f296384r).clear();
    }

    public final Float[] S3(String str) {
        l92.b bVar;
        Rect rect;
        if ((str == null || str.length() == 0) || (bVar = this.f296382p) == null || (rect = (Rect) bVar.f296808a.get(str)) == null) {
            return null;
        }
        Rect rect2 = bVar.f296810c;
        float f16 = rect2.right - rect2.left;
        float f17 = rect2.bottom - rect2.top;
        return new Float[]{Float.valueOf(f16 > 0.0f ? (rect.left - r4) / f16 : 0.0f), Float.valueOf(f17 > 0.0f ? (rect.top - r2) / f17 : 0.0f), Float.valueOf(f16 > 0.0f ? (rect.right - rect.left) / f16 : 0.0f), Float.valueOf(f17 > 0.0f ? (rect.bottom - rect.top) / f17 : 0.0f)};
    }

    public final b T3(String str) {
        if (str.length() == 0) {
            return null;
        }
        Map map = this.f296379m;
        b bVar = (b) ((LinkedHashMap) map).get(str);
        if (bVar != null) {
            return bVar;
        }
        z0 z0Var = new z0();
        ((kc0.k) ((a0) n0.c(a0.class))).getClass();
        d2 d2Var = new d2(z0Var);
        a2 a2Var = new a2();
        a2Var.a(d2Var);
        m2.j("FinderLivePkGiftOnlyProcess", "#setJsonMessageCallback " + a2Var.hashCode() + " cb=" + Integer.valueOf(z0Var.hashCode()), null);
        a2Var.f346114d = z0Var;
        y yVar = a2Var.f346111a;
        if (yVar != null) {
            ((k4) yVar).F(z0Var);
        }
        b bVar2 = new b(a2Var, d2Var);
        map.put(str, bVar2);
        m2.j("FinderLivePkGiftAnimationScheduleController", "#getOrCreateEffectInstance sdkId=".concat(str), null);
        return bVar2;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        Q3();
        P3();
    }
}

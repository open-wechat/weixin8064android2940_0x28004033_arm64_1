package r82;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.trtc.TXChorusMusicPlayer;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import wq4.nz3;
import wq4.oz3;
import wq4.pz3;
import wq4.sq1;
import wq4.th1;
import wq4.uq1;
import wq4.vq1;

/* loaded from: classes3.dex */
public final class j2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f343232d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TXChorusMusicPlayer.TXChorusRole f343233e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ae2.g f343234f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sq1 f343235g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ sq1 f343236h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f343237i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(o2 o2Var, TXChorusMusicPlayer.TXChorusRole tXChorusRole, ae2.g gVar, sq1 sq1Var, sq1 sq1Var2, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f343232d = o2Var;
        this.f343233e = tXChorusRole;
        this.f343234f = gVar;
        this.f343235g = sq1Var;
        this.f343236h = sq1Var2;
        this.f343237i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j2(this.f343232d, this.f343233e, this.f343234f, this.f343235g, this.f343236h, this.f343237i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j2 j2Var = (j2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        vq1 vq1Var;
        uq1 uq1Var;
        vq1 vq1Var2;
        uq1 uq1Var2;
        ei0.v0 v0VarD3;
        gi0.e eVar;
        gi0.e eVar2;
        gi0.e eVar3;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        o2 o2Var = this.f343232d;
        ei0.v0 v0VarD32 = o2Var.D3();
        if (v0VarD32 != null && (eVar3 = v0VarD32.f221491m) != null) {
            eVar3.a(gi0.b.f247236a.a().f270145f, true);
        }
        ei0.v0 v0VarD33 = o2Var.D3();
        int iB = (v0VarD33 == null || (eVar2 = v0VarD33.f221491m) == null) ? -1 : eVar2.b();
        if (iB != -1) {
            ((g3) o2Var.a4().f2606q).i(Integer.valueOf(iB));
            if (!o2Var.a4().f2604o) {
                kotlinx.coroutines.flow.i2 i2Var = o2Var.a4().f2603n;
                o2Var.a4().getClass();
                ((g3) i2Var).i(Boolean.valueOf(iB == 2));
            }
        }
        if (o2Var.b4().D3() == 1 && (v0VarD3 = o2Var.D3()) != null && (eVar = v0VarD3.f221491m) != null) {
            eVar.f(1);
        }
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        boolean zIsBluetoothA2dpOn = ((AudioManager) systemService).isBluetoothA2dpOn();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "onStartSing audioRouteType: " + iB + " isBluetoothA2dpOn: " + zIsBluetoothA2dpOn, null);
        if (iB == 3 && zIsBluetoothA2dpOn) {
            ah0.v.V(l1.f343246d);
        }
        kotlinx.coroutines.flow.i2 i2Var2 = o2Var.a4().f2601i;
        if (i2Var2 != null) {
            ((g3) i2Var2).i(0);
        }
        if (o2Var.e4().f2613n != null) {
            o2Var.q4();
        }
        boolean zF3 = o2Var.b4().F3();
        TXChorusMusicPlayer.TXChorusRole tXChorusRole = TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger;
        TXChorusMusicPlayer.TXChorusRole tXChorusRole2 = this.f343233e;
        byte b16 = tXChorusRole2 == tXChorusRole;
        sq1 sq1Var = this.f343235g;
        int i16 = o2Var.e4().f2620u;
        pz3 pz3Var = new pz3();
        sq1 sq1Var2 = this.f343235g;
        pz3Var.f407817d = sq1Var2.f410092d;
        pz3Var.f407818e = sq1Var2.f410093e;
        pz3Var.f407819f = sq1Var2.f410103r;
        pz3Var.f407822i = 1;
        sq1 sq1Var3 = this.f343236h;
        if (sq1Var3 == null || (vq1Var2 = sq1Var3.f410100o) == null || (uq1Var2 = vq1Var2.f412736d) == null || (str = uq1Var2.f411871e) == null) {
            str = "";
        }
        pz3Var.f407820g = str;
        ae2.g gVar = this.f343234f;
        if (zF3 && b16 != false) {
            pz3Var.f407832v = 1;
            pz3Var.f407833w = ((Boolean) ((g3) ((ae2.e) gVar.business(ae2.e.class)).f2598f).getValue()).booleanValue() ? 1 : 0;
            pz3Var.f407834x = ((Number) ((g3) ((ae2.e) gVar.business(ae2.e.class)).f2600h).getValue()).intValue();
            pz3Var.f407835y = (float) (((Number) ((g3) ((ae2.e) gVar.business(ae2.e.class)).f2601i).getValue()).doubleValue() / 12.0d);
        }
        oz3 oz3Var = new oz3();
        nz3 nz3Var = new nz3();
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        gVar.f2613n = new ae2.i(sq1Var, i16, pz3Var, oz3Var, nz3Var, string, this.f343233e);
        e4 e4Var = o2Var.f343280z;
        e4Var.d();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "stopTRTCSEITimer", null);
        e4Var.c(20L, 20L);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "startTRTCSEITimer", null);
        ld2.u.d(o2Var, null, null, new i2(o2Var, sq1Var3, tXChorusRole2, null), 3, null);
        String mic_sdk_user_id = sq1Var2.f410103r;
        kotlin.jvm.internal.o.f(mic_sdk_user_id, "mic_sdk_user_id");
        th1 th1VarD4 = o2Var.d4(mic_sdk_user_id);
        String strK5 = o2Var.V3().k5();
        String str2 = strK5 == null ? "" : strK5;
        String str3 = sq1Var2.f410093e;
        String str4 = str3 == null ? "" : str3;
        String str5 = sq1Var2.f410092d;
        String str6 = str5 == null ? "" : str5;
        String str7 = (sq1Var3 == null || (vq1Var = sq1Var3.f410100o) == null || (uq1Var = vq1Var.f412736d) == null) ? null : uq1Var.f411871e;
        o2Var.e4().C3(new ae2.v(new ae2.m(str2, th1VarD4, str4, str6, str7 == null ? "" : str7, o2Var.b4().C3())), false);
        return oh5.f0.f319900a;
    }
}

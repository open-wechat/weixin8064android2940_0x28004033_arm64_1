package r82;

import android.content.res.Resources;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveErrorReportStruct;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TXChorusMusicPlayer;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.p2;
import kotlinx.coroutines.q2;
import md2.j4;
import md2.k4;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.nc;
import wq4.ky3;
import wq4.ly3;
import wq4.mz3;
import wq4.n42;
import wq4.oz3;
import wq4.pz3;
import wq4.sq1;
import wq4.th1;
import wq4.uq1;
import wq4.v61;
import wq4.vq1;

/* loaded from: classes3.dex */
public final class o2 extends d72.b implements n92.b, h72.c, ei0.w0, h72.f0 {
    public long A;
    public boolean B;
    public boolean C;
    public final oh5.g D;
    public final oh5.g E;
    public q2 F;
    public boolean G;
    public final List H;
    public q2 I;

    /* renamed from: J */
    public q2 f343266J;
    public q2 K;
    public q2 L;
    public q2 M;
    public q2 N;
    public TXChorusMusicPlayer.TXChorusRole P;
    public int Q;
    public boolean R;
    public q2 S;

    /* renamed from: m */
    public final oh5.g f343267m;

    /* renamed from: n */
    public final oh5.g f343268n;

    /* renamed from: o */
    public final oh5.g f343269o;

    /* renamed from: p */
    public final oh5.g f343270p;

    /* renamed from: q */
    public final oh5.g f343271q;

    /* renamed from: r */
    public final oh5.g f343272r;

    /* renamed from: s */
    public final oh5.g f343273s;

    /* renamed from: t */
    public long f343274t;

    /* renamed from: u */
    public long f343275u;

    /* renamed from: v */
    public String f343276v;

    /* renamed from: w */
    public q2 f343277w;

    /* renamed from: x */
    public final oh5.g f343278x;

    /* renamed from: y */
    public q2 f343279y;

    /* renamed from: z */
    public final e4 f343280z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f343267m = oh5.h.a(new w1(this));
        this.f343268n = oh5.h.a(new x(this));
        this.f343269o = oh5.h.a(new y(this));
        this.f343270p = oh5.h.a(new k0(this));
        this.f343271q = oh5.h.a(new l0(this));
        this.f343272r = oh5.h.a(new m0(this));
        this.f343273s = oh5.h.a(new j0(this));
        this.f343274t = W3().f444317q.getLong(0);
        this.f343275u = W3().f444313m;
        this.f343276v = V3().f444185n;
        this.f343278x = oh5.h.a(p1.f343283d);
        this.f343280z = new e4("sing_trtc_sei_sender", (d4) new l2(this), true);
        this.D = oh5.h.a(new i0(this, store));
        this.E = oh5.h.a(new h0(this));
        this.H = Collections.synchronizedList(new LinkedList());
        this.Q = 2;
    }

    public static final void N3(o2 o2Var, boolean z16, JSONObject jSONObject, long j16, sq1 sq1Var) throws JSONException {
        uq1 uq1Var;
        jSONObject.putOpt("liveId", Long.valueOf(o2Var.W3().f444317q.getLong(0)));
        jSONObject.putOpt("objectId", Long.valueOf(o2Var.W3().f444313m));
        jSONObject.putOpt("uniqueId", sq1Var.f410093e);
        vq1 vq1Var = sq1Var.f410100o;
        String str = (vq1Var == null || (uq1Var = vq1Var.f412736d) == null) ? null : uq1Var.f411871e;
        if (str == null) {
            str = "";
        }
        jSONObject.putOpt("songName", str);
        FinderLiveErrorReportStruct finderLiveErrorReportStruct = new FinderLiveErrorReportStruct();
        finderLiveErrorReportStruct.f54318e = 201;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("result", z16 ? 1 : 0);
        jSONObject2.put("songPrepareCost", wk5.i0.t(String.valueOf(j16), ",", ";", false, 4, null));
        jSONObject2.put("errMsg", jSONObject);
        String string = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderLiveErrorReportStruct.f54319f = finderLiveErrorReportStruct.b("opMsg", wk5.i0.r(string, ",", ";", false), true);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "reportSongResourceLoad success: " + z16 + " errMsg: " + jSONObject, null);
        finderLiveErrorReportStruct.k();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void t4(r82.o2 r12, wq4.sq1 r13, com.tencent.trtc.TXChorusMusicPlayer.TXChorusRole r14, di5.l r15, int r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.o2.t4(r82.o2, wq4.sq1, com.tencent.trtc.TXChorusMusicPlayer$TXChorusRole, di5.l, int, java.lang.Object):void");
    }

    @Override // ei0.w0
    public void E0(int i16, int i17, String str) {
        String str2;
        ae2.m mVar;
        if (W3().N3() && i16 == 20) {
            e3 e3Var = e4().f2609g;
            Object obj = e3Var != null ? (ae2.a0) ((g3) e3Var).getValue() : null;
            ae2.b0 b0Var = obj instanceof ae2.b0 ? (ae2.b0) obj : null;
            if (b0Var == null || (mVar = b0Var.f2585a) == null || (str2 = mVar.f2660a) == null) {
                str2 = "";
            }
            O3(str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0066  */
    @Override // h72.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I(java.lang.String r11, org.json.JSONObject r12) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.o2.I(java.lang.String, org.json.JSONObject):void");
    }

    @Override // h72.c
    public void O1(l92.b micInfoData) {
        List list;
        kotlin.jvm.internal.o.g(micInfoData, "micInfoData");
        boolean z16 = false;
        if (!micInfoData.f296809b.containsKey(V3().k5())) {
            if (this.R) {
                P3();
                this.R = false;
                if (this.P == TXChorusMusicPlayer.TXChorusRole.TXChorusRoleBackSinger) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "exitChorusSing, currRole:" + this.P, null);
                    if (this.P == null) {
                        return;
                    }
                    R3("exitChorusSing");
                    return;
                }
                return;
            }
            return;
        }
        ei0.v0 v0VarD3 = D3();
        if (v0VarD3 != null && v0VarD3.V() == this.R) {
            return;
        }
        P3();
        ei0.v0 v0VarD32 = D3();
        if (v0VarD32 != null && v0VarD32.V()) {
            z16 = true;
        }
        this.R = z16;
        if (!z16 || (list = (List) ((g3) e4().A).getValue()) == null) {
            return;
        }
        j4(list, true);
    }

    public final void O3(String str) {
        ei0.v0 v0VarD3;
        if (k4.f304092a.B1()) {
            return;
        }
        ei0.v0 v0VarD32 = D3();
        boolean z16 = true;
        if (v0VarD32 != null && v0VarD32.V()) {
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (z16) {
                return;
            }
            boolean zD0 = x8.D0(V3().k5(), str);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "adjustSingMute isSelf: " + zD0, null);
            if (zD0) {
                ei0.v0 v0VarD33 = D3();
                if (v0VarD33 == null) {
                    return;
                }
                v0VarD33.s0(100);
                return;
            }
            ei0.v0 v0VarD34 = D3();
            if (v0VarD34 != null) {
                v0VarD34.s0(80);
            }
            if (V3().G4 || c4().o4() || (v0VarD3 = D3()) == null) {
                return;
            }
            v0VarD3.r0(80);
        }
    }

    public final void P3() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "checkChangeLinkState", null);
        if (k4.f304092a.B1() || !(((g3) e4().f2609g).getValue() instanceof ae2.t)) {
            return;
        }
        e4().C3(new ae2.t(), true);
    }

    public final void Q3(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "checkDestroySingEngine source: " + str, null);
        p82.a aVarX3 = X3();
        if (aVarX3 != null) {
            ((s82.v) aVarX3).h("stopSing");
        }
    }

    public final void R3(String str) {
        Boolean boolValueOf;
        ei0.v0 v0VarD3;
        gi0.e eVar;
        gi0.e eVar2;
        TRTCCloud tRTCCloudR;
        StringBuilder sb6 = new StringBuilder("checkDestroySingRes source: ");
        sb6.append(str);
        sb6.append(" isSing: ");
        p82.a aVarX3 = X3();
        if (aVarX3 != null) {
            p82.b bVar = ((s82.v) aVarX3).f353805i;
            boolValueOf = Boolean.valueOf(bVar != null && ((s82.z) bVar).b());
        } else {
            boolValueOf = null;
        }
        sb6.append(boolValueOf);
        sb6.append(" seiInfoListSize: ");
        List list = this.H;
        sb6.append(list.size());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", sb6.toString(), null);
        q2 q2Var = this.f343279y;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        Q3("checkDestroySingRes");
        if (!list.isEmpty()) {
            if (this.B && this.C && this.P != TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger) {
                return;
            }
            mz3 mz3VarT3 = T3(list);
            ei0.v0 v0VarD32 = D3();
            if (v0VarD32 != null && (tRTCCloudR = v0VarD32.R()) != null) {
                tRTCCloudR.sendSEIMsg(mz3VarT3.toByteArray(), 1);
            }
        }
        list.clear();
        this.G = false;
        ae2.g gVarE4 = e4();
        gVarE4.getClass();
        gVarE4.f2612m = "";
        if (e4().f2613n != null) {
            q4();
        }
        e4().f2613n = null;
        e4().f2614o = null;
        this.A = 0L;
        u4(null);
        this.B = false;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "KtvEnableChorus: false", null);
        this.C = false;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "CurSongEnableChorus: false", null);
        qh0.g gVar = qh0.g.f336979a;
        qh0.g.f336981c = false;
        com.tencent.mm.sdk.platformtools.m2.j("LiveCorePluginManager", "isCurSongEnableChorus=false", null);
        if (k4()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "onEndSing", null);
            ei0.v0 v0VarD33 = D3();
            if (v0VarD33 != null && (eVar2 = v0VarD33.f221491m) != null) {
                eVar2.a(gi0.b.f247236a.a().f270145f, false);
            }
            ((g3) a4().f2603n).i(Boolean.FALSE);
            ei0.v0 v0VarD34 = D3();
            if (v0VarD34 != null) {
                v0VarD34.b0(V3().G4 || c4().o4());
            }
            if (b4().D3() != 1 || (v0VarD3 = D3()) == null || (eVar = v0VarD3.f221491m) == null) {
                return;
            }
            eVar.f(0);
        }
    }

    public void S3(sq1 songInfo, di5.l lVar) {
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        ld2.u.d(this, null, null, new a0(this, songInfo, lVar, null), 3, null);
    }

    public final mz3 T3(List list) {
        pz3 pz3Var;
        mz3 mz3Var = new mz3();
        ae2.i iVar = e4().f2613n;
        if (iVar != null) {
            sh0.v vVar = sh0.v.f356151e;
            mz3Var.f405273d = 256;
            ly3 ly3Var = new ly3();
            long j16 = this.A + 1;
            this.A = j16;
            ly3Var.f404509e = j16;
            ly3Var.f404510f = iVar.f2628b;
            ly3Var.f404514m = iVar.f2632f;
            ly3Var.f404511g = V3().k5();
            String str = e4().f2612m;
            if (str == null) {
                str = "";
            }
            ly3Var.f404512h = str;
            synchronized (iVar.f2629c) {
                pz3Var = new pz3();
                byte[] byteArray = iVar.f2629c.toByteArray();
                if (byteArray != null) {
                    try {
                        pz3Var.parseFrom(byteArray);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                }
            }
            ly3Var.f404513i = pz3Var;
            ly3Var.f404508d.addAll(list);
            ly3Var.f404515n = b4().C3();
            mz3Var.f405277h = ly3Var;
        }
        return mz3Var;
    }

    public final n42 U3() {
        n42 n42Var = new n42();
        n42Var.f405371d = e4().f2620u;
        n42Var.f405372e = e4().f2621v;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "genSyncKtvReq first_song_version: " + n42Var.f405371d + " song_list_version: " + n42Var.f405372e, null);
        return n42Var;
    }

    public final zd2.v0 V3() {
        return (zd2.v0) this.f343268n.getValue();
    }

    public final zd2.x0 W3() {
        return (zd2.x0) this.f343269o.getValue();
    }

    public final p82.a X3() {
        return (p82.a) ((oh5.n) this.D).getValue();
    }

    public final v82.f Y3() {
        return (v82.f) ((oh5.n) this.f343273s).getValue();
    }

    public final ae2.e a4() {
        return (ae2.e) ((oh5.n) this.f343270p).getValue();
    }

    public final ae2.j b4() {
        return (ae2.j) ((oh5.n) this.f343271q).getValue();
    }

    public final zd2.d4 c4() {
        return (zd2.d4) ((oh5.n) this.f343272r).getValue();
    }

    public final th1 d4(String str) {
        Object next;
        if (x8.D0(W3().f444316p.f411178n, str)) {
            return c4().M3().f422736r;
        }
        List listL3 = c4().L3();
        kotlin.jvm.internal.o.f(listL3, "<get-allLinkMicUserList>(...)");
        synchronized (listL3) {
            Iterator it = listL3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((xd2.p) next).f422719a, str)) {
                    break;
                }
            }
        }
        xd2.p pVar = (xd2.p) next;
        if (pVar != null) {
            return pVar.f422736r;
        }
        return null;
    }

    public final ae2.g e4() {
        return (ae2.g) ((oh5.n) this.f343267m).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f4(java.lang.String r18, java.lang.String r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.o2.f4(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object g4(wq4.sq1 r5, java.lang.String r6, kotlin.coroutines.Continuation r7) throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            boolean r0 = r7 instanceof r82.f0
            if (r0 == 0) goto L13
            r0 = r7
            r82.f0 r0 = (r82.f0) r0
            int r1 = r0.f343195h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f343195h = r1
            goto L18
        L13:
            r82.f0 r0 = new r82.f0
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f343193f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f343195h
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.f343192e
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r0.f343191d
            r82.o2 r5 = (r82.o2) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L55
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Class<k72.r0> r7 = k72.r0.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r7 = r4.controller(r7)
            k72.r0 r7 = (k72.r0) r7
            if (r7 == 0) goto L58
            r0.f343191d = r4
            r0.f343192e = r6
            r0.f343195h = r3
            r2 = 10
            java.lang.Object r7 = r7.X3(r2, r5, r3, r0)
            if (r7 != r1) goto L54
            return r1
        L54:
            r5 = r4
        L55:
            wq4.gq1 r7 = (wq4.gq1) r7
            goto L5a
        L58:
            r7 = 0
            r5 = r4
        L5a:
            if (r7 == 0) goto L80
            android.content.Context r7 = com.tencent.mm.sdk.platformtools.a3.f181960a
            if (r6 != 0) goto L70
            android.content.res.Resources r6 = r7.getResources()
            r0 = 2131764093(0x7f10237d, float:1.915931E38)
            java.lang.String r6 = r6.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.o.f(r6, r0)
        L70:
            r0 = 0
            android.widget.Toast r6 = tw4.u7.makeText(r7, r6, r0)
            r6.show()
            java.lang.String r6 = "finishSing"
            r5.Q3(r6)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        L80:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.o2.g4(wq4.sq1, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h4(wq4.ly3 r17) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.o2.h4(wq4.ly3):void");
    }

    public final void i4(pz3 pz3Var, th1 th1Var, ly3 ly3Var) {
        ae2.a0 tVar;
        pz3 pz3Var2;
        String str = pz3Var.f407819f;
        String str2 = str == null ? "" : str;
        String str3 = pz3Var.f407818e;
        String str4 = str3 == null ? "" : str3;
        String str5 = pz3Var.f407817d;
        String str6 = str5 == null ? "" : str5;
        String str7 = pz3Var.f407820g;
        ae2.m mVar = new ae2.m(str2, th1Var, str4, str6, str7 == null ? "" : str7, ly3Var.f404515n);
        int i16 = pz3Var.f407822i;
        if (i16 == 0) {
            tVar = new ae2.t();
        } else if (i16 != 1) {
            tVar = null;
            if (i16 == 2) {
                String str8 = pz3Var.f407817d;
                ae2.r rVarB = ld2.w1.b(str8 != null ? str8 : "");
                tVar = new ae2.b0(mVar, rVarB != null ? rVarB.f2681b : null);
            } else if (i16 == 3) {
                String str9 = pz3Var.f407819f;
                String str10 = str9 == null ? "" : str9;
                String str11 = pz3Var.f407828r;
                tVar = new ae2.z(mVar, new ae2.m(str10, null, "", "", str11 == null ? "" : str11, ly3Var.f404515n), pz3Var);
            } else if (i16 == 4) {
                tVar = new ae2.v(mVar);
            }
        } else {
            tVar = new ae2.v(mVar);
        }
        if (tVar != null) {
            e4().C3(tVar, false);
        }
        ae2.g gVarE4 = e4();
        ae2.y yVar = new ae2.y(ly3Var);
        gVarE4.getClass();
        ((p2) gVarE4.f2610h).e(yVar);
        if (this.P != TXChorusMusicPlayer.TXChorusRole.TXChorusRoleBackSinger || (pz3Var2 = ly3Var.f404513i) == null) {
            return;
        }
        ((g3) a4().f2600h).i(Integer.valueOf(pz3Var2.f407834x));
        ((g3) a4().f2598f).i(Boolean.valueOf(pz3Var2.f407833w == 1));
        ((g3) a4().f2601i).i(Integer.valueOf(Math.max(-12, Math.min(12, (int) (pz3Var2.f407835y * 12)))));
    }

    public final void j4(List list, boolean z16) {
        kotlin.jvm.internal.o.g(list, "list");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ld2.w1.c((sq1) it.next());
        }
        boolean z17 = true;
        if (list.isEmpty() && k4.f304092a.A1()) {
            n4(e4().f2620u, true);
        }
        sq1 sq1Var = (sq1) ph5.n0.X(list);
        boolean zG3 = e4().G3(sq1Var);
        boolean zF3 = b4().F3();
        this.B = zF3;
        TXChorusMusicPlayer.TXChorusRole tXChorusRole = null;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "KtvEnableChorus: " + zF3, null);
        boolean z18 = sq1Var != null && sq1Var.f410105t == 1;
        this.C = z18;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "CurSongEnableChorus: " + z18, null);
        qh0.g gVar = qh0.g.f336979a;
        boolean z19 = this.B && this.C && z16;
        qh0.g.f336981c = z19;
        com.tencent.mm.sdk.platformtools.m2.j("LiveCorePluginManager", "isCurSongEnableChorus=" + z19, null);
        if (!qh0.g.f336981c) {
            m4(sq1Var, zG3);
            return;
        }
        ei0.v0 v0Var = nc.f334685c;
        if (!(v0Var != null && v0Var.V()) && !k4.f304092a.B1()) {
            z17 = false;
        }
        if (zG3 && z17) {
            tXChorusRole = TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger;
        } else if (this.Q <= 2 && z17) {
            tXChorusRole = TXChorusMusicPlayer.TXChorusRole.TXChorusRoleBackSinger;
        }
        u4(tXChorusRole);
        if (sq1Var != null) {
            if (!z17) {
                if (e4().f2613n != null) {
                    R3("dispatchSongListState");
                }
            } else {
                TXChorusMusicPlayer.TXChorusRole tXChorusRole2 = this.P;
                if (tXChorusRole2 == null) {
                    m4(sq1Var, zG3);
                } else {
                    t4(this, sq1Var, tXChorusRole2, null, 4, null);
                }
            }
        }
    }

    public final boolean k4() {
        if (k4.f304092a.B1()) {
            return true;
        }
        ei0.v0 v0VarD3 = D3();
        return v0VarD3 != null && v0VarD3.V();
    }

    public void l4() throws Resources.NotFoundException {
        k72.r0 r0Var = (k72.r0) controller(k72.r0.class);
        if (r0Var != null) {
            ke2.k0 k0Var = new ke2.k0(r0Var.B3(), r0Var);
            r0Var.f286874n = k0Var;
            com.tencent.mm.plugin.finder.live.widget.d0.J(k0Var, null, false, 0, 6, null);
        }
    }

    public final void m4(sq1 sq1Var, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "normalSing", null);
        if (z16) {
            if (sq1Var != null) {
                t4(this, sq1Var, null, null, 6, null);
            }
        } else if (e4().f2613n != null) {
            R3("dispatchSongListState");
        }
    }

    public final void n4(int i16, boolean z16) {
        if (((g3) e4().f2609g).getValue() instanceof ae2.t) {
            return;
        }
        R3("notifyNoSing newActionVersion: " + i16);
        ly3 ly3Var = e4().f2615p;
        if (ly3Var != null) {
            ly3Var.f404510f = i16;
        }
        if (z16) {
            ld2.u.d(this, null, null, new n0(this, null), 3, null);
        } else {
            e4().C3(new ae2.t(), false);
        }
    }

    public void o4(int i16) {
        g72.a aVar = (g72.a) controller(g72.a.class);
        if (aVar != null) {
            aVar.O3(i16);
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new i1(null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLivePause() {
        sq1 sq1Var;
        super.onLivePause();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "onLivePause", null);
        List list = (List) ((g3) e4().A).getValue();
        if (list == null || (sq1Var = (sq1) ph5.n0.X(list)) == null || !e4().G3(sq1Var)) {
            return;
        }
        n92.a.c0(this, sq1Var, null, 2, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveResume() {
        sq1 sq1Var;
        super.onLiveResume();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "onLiveResume", null);
        List list = (List) ((g3) e4().A).getValue();
        if (list == null || (sq1Var = (sq1) ph5.n0.X(list)) == null || !e4().G3(sq1Var)) {
            return;
        }
        n92.a.D1(this, sq1Var, null, 2, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        this.f343274t = W3().f444317q.getLong(0);
        this.f343275u = W3().f444313m;
        this.f343276v = V3().f444185n;
        if (((g3) e4().f2609g).getValue() instanceof ae2.t) {
            e4().C3(new ae2.t(), true);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStartFromWindow() {
        super.onLiveStartFromWindow();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", " onLiveStartFromWindow()", null);
        ld2.u.d(this, kotlinx.coroutines.p1.f293216c, null, new k1(this, null), 2, null);
    }

    public final void p4(mz3 seiData) {
        ly3 ly3Var;
        oz3 oz3Var;
        oz3 oz3Var2;
        kotlin.jvm.internal.o.g(seiData, "seiData");
        if (W3().N3() && (ly3Var = seiData.f405277h) != null) {
            ly3Var.f404516o = kc.c();
            ly3 ly3Var2 = e4().f2615p;
            Integer numValueOf = ly3Var2 != null ? Integer.valueOf(ly3Var2.f404510f) : null;
            if ((numValueOf != null ? numValueOf.intValue() : 0) > ly3Var.f404510f) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "handleSEIKTVInfo first check version, ktv_action_version invalid, local: " + numValueOf + " cur: " + ly3Var.f404510f, null);
                return;
            }
            pz3 pz3Var = ly3Var.f404513i;
            String str = pz3Var != null ? pz3Var.f407818e : null;
            if (str == null) {
                str = "";
            }
            if (x8.D0(ly3Var2 != null ? ly3Var2.f404511g : null, ly3Var.f404511g)) {
                if (x8.D0(ly3Var2 != null ? ly3Var2.f404514m : null, ly3Var.f404514m)) {
                    if ((ly3Var2 != null ? ly3Var2.f404509e : 0L) > ly3Var.f404509e) {
                        StringBuilder sb6 = new StringBuilder("parseSingSEIInfoData seq invalid, outsideSingSEISeq: ");
                        sb6.append(ly3Var2 != null ? Long.valueOf(ly3Var2.f404509e) : null);
                        sb6.append(" seq: ");
                        sb6.append(ly3Var.f404509e);
                        sb6.append(" uniqueId: ");
                        sb6.append(str);
                        sb6.append(" act: ");
                        sb6.append(ly3Var2 != null ? ly3Var2.f404511g : null);
                        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", sb6.toString(), null);
                        return;
                    }
                }
            }
            if (ly3Var.f404516o - (ly3Var2 != null ? ly3Var2.f404516o : 0L) < 40) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveKTVSingController", "parseSingSEIInfoData invalid, receiveTime is very close", null);
                return;
            }
            if (this.B && this.C) {
                TXChorusMusicPlayer.TXChorusRole tXChorusRole = this.P;
                if (tXChorusRole == TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger) {
                    return;
                }
                if (tXChorusRole == TXChorusMusicPlayer.TXChorusRole.TXChorusRoleBackSinger) {
                    p82.a aVarX3 = X3();
                    if (aVarX3 != null) {
                        ((s82.v) aVarX3).l();
                    }
                    ae2.i iVar = e4().f2613n;
                    if (iVar != null && (oz3Var = iVar.f2630d) != null) {
                        synchronized (oz3Var) {
                            oz3Var2 = new oz3();
                            byte[] byteArray = oz3Var.toByteArray();
                            if (byteArray != null) {
                                try {
                                    oz3Var2.parseFrom(byteArray);
                                } catch (Exception e16) {
                                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                                }
                            }
                        }
                        LinkedList linkedList = ly3Var.f404508d;
                        if (linkedList != null) {
                            Iterator it = linkedList.iterator();
                            while (it.hasNext()) {
                                ((ky3) it.next()).f403599d = oz3Var2;
                            }
                        }
                    }
                }
            }
            h4(ly3Var);
        }
    }

    public final void q4() {
        ae2.i iVar = e4().f2613n;
        if (iVar != null) {
            if (!iVar.f2636j) {
                iVar.f();
                kotlinx.coroutines.l.d((kotlinx.coroutines.x0) ((oh5.n) this.f343278x).getValue(), null, null, new s1(iVar, this, null), 3, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "reportSingScore songUniqueId: " + iVar.b() + " hadReport report", null);
            }
        }
    }

    public final void r4() {
        if (k4.f304092a.B1()) {
            return;
        }
        ei0.v0 v0VarD3 = D3();
        boolean z16 = false;
        if (v0VarD3 != null && v0VarD3.V()) {
            z16 = true;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "resetAdjustSingMute", null);
            ei0.v0 v0VarD32 = D3();
            if (v0VarD32 != null) {
                v0VarD32.s0(100);
            }
            if (V3().G4 || c4().o4()) {
                ((g3) a4().f2599g).i(100);
                return;
            }
            ei0.v0 v0VarD33 = D3();
            if (v0VarD33 != null) {
                v0VarD33.r0(e4().F3() ? ((Number) ((g3) a4().f2599g).getValue()).intValue() : 100);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ab  */
    /* JADX WARN: Type inference failed for: r1v16, types: [di5.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object s4(wq4.sq1 r18, com.tencent.trtc.TXChorusMusicPlayer.TXChorusRole r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 192
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.o2.s4(wq4.sq1, com.tencent.trtc.TXChorusMusicPlayer$TXChorusRole, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void u4(TXChorusMusicPlayer.TXChorusRole tXChorusRole) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "role update from " + this.P + " to " + tXChorusRole, null);
        TXChorusMusicPlayer.TXChorusRole tXChorusRole2 = this.P;
        TXChorusMusicPlayer.TXChorusRole tXChorusRole3 = TXChorusMusicPlayer.TXChorusRole.TXChorusRoleBackSinger;
        boolean z16 = tXChorusRole2 != tXChorusRole3 && tXChorusRole == tXChorusRole3;
        boolean z17 = tXChorusRole2 == tXChorusRole3 && tXChorusRole != tXChorusRole3;
        if (j4.f304079a.E() && (z16 || z17)) {
            ah0.v.V(new n2(z16));
        }
        this.P = tXChorusRole;
        ((g3) e4().C).i(tXChorusRole != null ? Integer.valueOf(tXChorusRole.ordinal()) : null);
    }
}

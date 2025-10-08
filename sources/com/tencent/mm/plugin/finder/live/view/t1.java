package com.tencent.mm.plugin.finder.live.view;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.ul0;
import com.tencent.mm.plugin.finder.live.plugin.v40;
import com.tencent.mm.plugin.finder.live.plugin.w50;
import com.tencent.mm.plugin.finder.live.viewmodel.data.business.LiveAnchorSlice;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.dd1;
import wq4.fd1;
import wq4.jm;
import wq4.li4;
import wq4.lx1;
import wq4.mg1;
import wq4.mz3;
import wq4.o60;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public class t1 extends td2.a implements com.tencent.mm.modelbase.u0 {

    /* renamed from: h */
    public String f110285h;

    /* renamed from: i */
    public final di5.a f110286i;

    /* renamed from: m */
    public final di5.a f110287m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(MMActivity context, Fragment fragment, AttributeSet attributeSet) {
        super(context, fragment, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f110285h = "Finder.LiveAnchorPluginLayout";
        this.f110286i = new q1(this);
        this.f110287m = new r1(this);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void activate(xd2.m data, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(data, "data");
        super.activate(data, z16, z17);
        com.tencent.mm.sdk.platformtools.m2.j(this.f110285h, "liveFinish:" + ((zd2.v0) business(zd2.v0.class)).f444239w1 + ",isFromFloat:" + z16 + ", restart:" + z17 + ",liveId:" + ((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0) + ",objectId:" + ((zd2.x0) business(zd2.x0.class)).f444313m + ",nonceId:" + ((zd2.x0) business(zd2.x0.class)).f444321u + ",username:" + ((zd2.v0) business(zd2.v0.class)).f444185n, null);
        de2.l4 livePrepareUIC = getLivePrepareUIC();
        if (((zd2.x0) livePrepareUIC.c(zd2.x0.class)).f444317q.getLong(0) == 0) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            h4Var.U = false;
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            h4Var.V = false;
            td2.a aVar = livePrepareUIC.f389172c;
            if (aVar != null) {
                aj0.c.e(aVar, aj0.b.f3766i, null, 2, null);
            }
        } else if (!z16) {
            if (!qb2.nc.N) {
                ((zd2.v0) livePrepareUIC.c(zd2.v0.class)).Y5(((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).ga(((zd2.x0) livePrepareUIC.c(zd2.x0.class)).f444313m).getFinderObject());
            }
            ((zd2.c6) livePrepareUIC.c(zd2.c6.class)).f443646g = true;
            td2.a aVar2 = livePrepareUIC.f389172c;
            if (aVar2 != null) {
                aVar2.prepareToStart(false);
            }
        } else if (((zd2.v0) livePrepareUIC.c(zd2.v0.class)).f444239w1) {
            td2.a aVar3 = livePrepareUIC.f389172c;
            if (aVar3 != null) {
                aj0.c.e(aVar3, aj0.b.H, null, 2, null);
            }
        } else {
            td2.a aVar4 = livePrepareUIC.f389172c;
            if (aVar4 != null) {
                aVar4.prepareToStart(true);
            }
        }
        Intent intent = livePrepareUIC.f389171b.getIntent();
        if (intent.hasExtra("KEY_PARAMS_POST_CREATE_LIVE")) {
            mg1 mg1Var = new mg1();
            byte[] byteArrayExtra = intent.getByteArrayExtra("KEY_PARAMS_POST_CREATE_LIVE");
            if (byteArrayExtra != null) {
                try {
                    mg1Var.parseFrom(byteArrayExtra);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            jm jmVar = (jm) mg1Var.getCustom(6);
            if (jmVar != null && ah0.v.y((int) jmVar.getLong(0), 256)) {
                if (((int) jmVar.getLong(1)) == 0) {
                    ((zd2.v0) livePrepareUIC.c(zd2.v0.class)).n5(((zd2.v0) livePrepareUIC.c(zd2.v0.class)).f444195p & (-257));
                    ((zd2.v0) livePrepareUIC.c(zd2.v0.class)).z5(0);
                    td2.a aVar5 = livePrepareUIC.f389172c;
                    if (aVar5 != null) {
                        aj0.b bVar = aj0.b.T3;
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", false);
                        aVar5.statusChange(bVar, bundle);
                    }
                } else if (((int) jmVar.getLong(1)) == 256) {
                    ((zd2.v0) livePrepareUIC.c(zd2.v0.class)).n5(((zd2.v0) livePrepareUIC.c(zd2.v0.class)).f444195p | 256);
                    ((zd2.v0) livePrepareUIC.c(zd2.v0.class)).z5(1);
                    td2.a aVar6 = livePrepareUIC.f389172c;
                    if (aVar6 != null) {
                        aj0.b bVar2 = aj0.b.T3;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", true);
                        aVar6.statusChange(bVar2, bundle2);
                    }
                }
            }
        }
        qb2.sc.f334915a.a(name(), new p1(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:1050:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:1054:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:1057:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:1059:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:1064:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:1067:0x072d  */
    @Override // com.tencent.mm.plugin.finder.live.view.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void applyState(int r25, boolean r26, int r27, boolean r28, android.os.Bundle r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1844
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.t1.applyState(int, boolean, int, boolean, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void bindData(xd2.m data) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        super.bindData(data);
        String str = this.f110285h;
        StringBuilder sb6 = new StringBuilder("bindData liveData.isLiveStarted():");
        sb6.append(((zd2.v0) business(zd2.v0.class)).W4());
        sb6.append(" liveMicSetting:");
        b32.s1 s1Var = ((zd2.v0) business(zd2.v0.class)).B4;
        sb6.append(s1Var != null ? Long.valueOf(s1Var.field_liveMicSetting) : null);
        sb6.append(" liveMicSettingSwitch:");
        b32.s1 s1Var2 = ((zd2.v0) business(zd2.v0.class)).B4;
        sb6.append(s1Var2 != null ? Long.valueOf(s1Var2.field_liveMicSettingSwitch) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (th0.q.Q1 == null) {
            th0.q.Q1 = new th0.q(ci0.a.f23895a.a());
        }
        th0.q qVar = th0.q.Q1;
        kotlin.jvm.internal.o.d(qVar);
        setLiveCore(qVar);
        th0.q liveCore = getLiveCore();
        if (liveCore != null) {
            liveCore.w0(1);
        }
        getLivePrepareUIC().i(this);
        getLiveStartUIC().i(this);
        getLiveEndUIC().i(this);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void callbackSEIData(int i16, mz3 mz3Var) {
        td2.a aVar;
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        r82.o2 o2Var;
        de2.k4 liveStartUIC = getLiveStartUIC();
        if (liveStartUIC == null || i16 != 35 || mz3Var == null || (aVar = liveStartUIC.f389172c) == null || (data = aVar.getData()) == null || (liveRoomControllerStore = data.f422692f) == null || (o2Var = (r82.o2) liveRoomControllerStore.controller(r82.o2.class)) == null) {
            return;
        }
        o2Var.p4(mz3Var);
    }

    @Override // td2.a, com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    public int getLiveRole() {
        return 1;
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public int getRelativeLayoutId() {
        return R.layout.anh;
    }

    public final String getTAG() {
        return this.f110285h;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public ei0.v0 getTRTCLiveCore() {
        return getLiveCore();
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void mount() {
        super.mount();
        kotlin.jvm.internal.o.e(getLiveCore(), "null cannot be cast to non-null type com.tencent.mm.live.core.core.anchor.LiveAnchorTRTCCore");
        xi0.h hVar = xi0.h.f423953a;
        hVar.c(name(), this.f110286i);
        hVar.d(name(), this.f110287m);
        rg0.j1.n().f345592b.a(3582, this);
        rg0.j1.n().f345592b.a(3917, this);
        rg0.j1.n().f345592b.a(3861, this);
        rg0.j1.n().f345592b.a(3603, this);
        ((r62.l) business(r62.l.class)).B3();
    }

    @Override // dj0.a
    public String name() {
        return t1.class.getSimpleName();
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public boolean notifySEIMicUserChange(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, boolean z16, oh5.l lVar) {
        boolean zNotifySEIMicUserChange = super.notifySEIMicUserChange(jSONObject, jSONObject2, jSONObject3, z16, lVar);
        if (zNotifySEIMicUserChange) {
            ah0.v.V(new s1(this));
        }
        return zNotifySEIMicUserChange;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void onAcceptBattleTimeout() {
    }

    @Override // xi0.g
    public void onAcceptLiveMic(xi0.a info) throws JSONException {
        kotlin.jvm.internal.o.g(info, "info");
        getLiveStartUIC().getClass();
        if (info.f423947o) {
            yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
            yc2.h1 h1Var = yc2.h1.f433922e;
            h0Var.Rb(13, info.f423934b);
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f110285h, "onAcceptLiveMic info:" + info, null);
    }

    @Override // zb2.a
    public void onAcceptMicNewPkTimeout(String str) {
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        i72.r0 r0Var;
        com.tencent.mm.sdk.platformtools.m2.j(this.f110285h, "accept new pk mic timeout, will auto cancel. curLinkUser:" + ((zd2.d4) business(zd2.d4.class)).V3() + ", userName: " + str, null);
        de2.k4 liveStartUIC = getLiveStartUIC();
        td2.a aVar = liveStartUIC.f389172c;
        if (aVar == null || (data = aVar.getData()) == null || (liveRoomControllerStore = data.f422692f) == null || (r0Var = (i72.r0) liveRoomControllerStore.controller(i72.r0.class)) == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        i72.r0.S3(r0Var, str, false, false, new de2.a3(liveStartUIC), 6, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x005e, code lost:
    
        r1 = r4.getValue();
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    @Override // com.tencent.mm.plugin.finder.live.view.k0, zb2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAcceptMicTimeout(java.lang.String r12) {
        /*
            r11 = this;
            java.lang.String r0 = r11.f110285h
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "accept mic timeout, will auto cancel. curLinkUser:"
            r1.<init>(r2)
            java.lang.Class<zd2.d4> r2 = zd2.d4.class
            androidx.lifecycle.c1 r2 = r11.business(r2)
            zd2.d4 r2 = (zd2.d4) r2
            xd2.p r2 = r2.V3()
            r1.append(r2)
            java.lang.String r2 = " micId:"
            r1.append(r2)
            r1.append(r12)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            de2.k4 r3 = r11.getLiveStartUIC()
            java.lang.Class<zd2.d4> r0 = zd2.d4.class
            androidx.lifecycle.c1 r0 = r3.c(r0)
            zd2.d4 r0 = (zd2.d4) r0
            java.util.Map r0 = r0.f443716x
            java.lang.String r1 = "<get-audienceLinkMicUserTempMap>(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            monitor-enter(r0)
            java.util.Set r1 = r0.entrySet()     // Catch: java.lang.Throwable -> Lb1
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lb1
        L44:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Throwable -> Lb1
            if (r4 == 0) goto L64
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> Lb1
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r5 = r4.getValue()     // Catch: java.lang.Throwable -> Lb1
            xd2.p r5 = (xd2.p) r5     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r5 = r5.f422724f     // Catch: java.lang.Throwable -> Lb1
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.D0(r5, r12)     // Catch: java.lang.Throwable -> Lb1
            if (r5 == 0) goto L44
            java.lang.Object r1 = r4.getValue()     // Catch: java.lang.Throwable -> Lb1
            monitor-exit(r0)
            goto L66
        L64:
            monitor-exit(r0)
            r1 = r2
        L66:
            r4 = r1
            xd2.p r4 = (xd2.p) r4
            java.lang.String r0 = r3.f210430f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "onAcceptMicTimeout micId: "
            r1.<init>(r5)
            r1.append(r12)
            java.lang.String r12 = " micUser: "
            r1.append(r12)
            r1.append(r4)
            java.lang.String r12 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r12, r2)
            r12 = 0
            if (r4 == 0) goto L8f
            boolean r0 = r4.l()
            r1 = 1
            if (r0 != r1) goto L8f
            goto L90
        L8f:
            r1 = r12
        L90:
            if (r1 == 0) goto Lb0
            androidx.appcompat.app.AppCompatActivity r0 = r3.f389171b
            r1 = 2131764257(0x7f102421, float:1.9159642E38)
            java.lang.String r1 = r0.getString(r1)
            android.widget.Toast r12 = tw4.u7.makeText(r0, r1, r12)
            r12.show()
            r5 = 3
            r6 = 0
            r7 = 0
            de2.b3 r8 = new de2.b3
            r8.<init>(r3)
            r9 = 12
            r10 = 0
            de2.k4.H(r3, r4, r5, r6, r7, r8, r9, r10)
        Lb0:
            return
        Lb1:
            r12 = move-exception
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.t1.onAcceptMicTimeout(java.lang.String):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException, Resources.NotFoundException {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1005) {
            if (i17 == -1) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                yc2.p4 p4Var = yc2.h0.f433913i.T;
                if (intent == null) {
                    p4Var.f434261n++;
                    return;
                }
                p4Var.getClass();
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("SendMsgUsernames");
                if (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
                    p4Var.f434261n++;
                    return;
                } else {
                    p4Var.f434261n += stringArrayListExtra.size();
                    return;
                }
            }
            return;
        }
        if (i16 == 1006) {
            if (i17 == -1) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                yc2.h0.f433913i.T.f434260m++;
                return;
            }
            return;
        }
        if (i16 != 1012) {
            if (i16 == 1013 && i17 == 1000) {
                String stringExtra = intent != null ? intent.getStringExtra("ACTIVITY_RESULT_REMOVE_NOTICE_KEY") : null;
                aj0.b bVar = aj0.b.B2;
                Bundle bundle = new Bundle();
                bundle.putString("KEY_FINDER_NOTICE_DELED_ID", stringExtra);
                statusChange(bVar, bundle);
                return;
            }
            return;
        }
        if (i17 == -1) {
            aj0.b bVar2 = aj0.b.B2;
            Bundle bundle2 = new Bundle();
            byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("KEY_FINDER_LIVE_NOTICE_INFO") : null;
            lx1 lx1Var = new lx1();
            lx1Var.set(0, 1);
            lx1Var.set(1, 1);
            lx1Var.set(2, new com.tencent.mm.protobuf.g(byteArrayExtra));
            bundle2.putByteArray("KEY_FINDER_NOTICE_ITEM", lx1Var.toByteArray());
            statusChange(bVar2, bundle2);
            aj0.c.e(this, aj0.b.A2, null, 2, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, zb2.a
    public void onApplyBattleTimeout() throws JSONException {
        de2.k4 liveStartUIC = getLiveStartUIC();
        td2.a aVar = liveStartUIC.f389172c;
        if (aVar != null) {
            aj0.c.e(aVar, aj0.b.f3775k4, null, 2, null);
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.i4 i4Var = yc2.i4.G;
        JSONObject jSONObject = new JSONObject();
        yc2.h1 h1Var = yc2.h1.f433922e;
        jSONObject.putOpt("type", 6);
        qb2.h4 h4Var = ((zd2.d4) liveStartUIC.c(zd2.d4.class)).Y;
        jSONObject.putOpt("result", h4Var != null ? h4Var.f334434a : null);
        pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
    }

    @Override // zb2.a
    public void onApplyMicNewPkTimeout(String str) {
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        i72.r0 r0Var;
        com.tencent.mm.sdk.platformtools.m2.j(this.f110285h, "apply new pk mic timeout, will auto cancel. curLinkUser:" + ((zd2.d4) business(zd2.d4.class)).V3() + ", userName: " + str, null);
        td2.a aVar = getLiveStartUIC().f389172c;
        if (aVar == null || (data = aVar.getData()) == null || (liveRoomControllerStore = data.f422692f) == null || (r0Var = (i72.r0) liveRoomControllerStore.controller(i72.r0.class)) == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        i72.r0.S3(r0Var, str, false, false, null, 14, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public boolean onBackPress() throws JSONException {
        JSONObject jSONObject;
        boolean zOnBackPress = super.onBackPress();
        if (!zOnBackPress) {
            int i16 = ((LiveAnchorSlice) business(LiveAnchorSlice.class)).f110594h;
            long j16 = ((LiveAnchorSlice) business(LiveAnchorSlice.class)).f110595i;
            if (i16 == 0 || j16 == 0) {
                jSONObject = null;
            } else {
                jSONObject = new JSONObject();
                jSONObject.put("entrance_type", i16);
                jSONObject.put("entrance_id", j16);
                zd2.z0 z0Var = (zd2.z0) business(zd2.z0.class);
                Integer num = z0Var.f444376w;
                Long l16 = z0Var.f444377x;
                String str = z0Var.f444378y;
                if (num != null && l16 != null && str != null) {
                    long jLongValue = l16.longValue();
                    jSONObject.put("strategy_id", num.intValue());
                    jSONObject.put("guide_live_id", jLongValue);
                    jSONObject.put("guide_finderusername", str);
                }
            }
            if (jSONObject != null) {
                jSONObject.put("display_mode", ((o60) ((kotlinx.coroutines.flow.g3) ((zd2.x0) business(zd2.x0.class)).D).getValue()).f406326d);
            }
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf(qaVar, 13L, jSONObject != null ? jSONObject.toString() : null, null, 4, null);
            yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            h0Var.Sa(yc2.h0.f433913i.f433938J);
        }
        return zOnBackPress;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0027  */
    @Override // xi0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBattleApply() {
        /*
            r5 = this;
            de2.k4 r0 = r5.getLiveStartUIC()
            td2.a r1 = r0.f389172c
            if (r1 == 0) goto Lf
            aj0.b r2 = aj0.b.f3753e4
            r3 = 2
            r4 = 0
            aj0.c.e(r1, r2, r4, r3, r4)
        Lf:
            com.tencent.mm.plugin.finder.live.plugin.q7 r0 = r0.M
            if (r0 == 0) goto L33
            java.lang.Class<zd2.d4> r1 = zd2.d4.class
            androidx.lifecycle.c1 r1 = r0.P0(r1)
            zd2.d4 r1 = (zd2.d4) r1
            qb2.h4 r1 = r1.Y
            if (r1 == 0) goto L27
            boolean r1 = r1.g()
            r2 = 1
            if (r1 != r2) goto L27
            goto L28
        L27:
            r2 = 0
        L28:
            if (r2 == 0) goto L33
            int r1 = r0.u0()
            if (r1 != 0) goto L33
            r0.C1()
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.t1.onBattleApply():void");
    }

    @Override // xi0.g
    public void onBattleClose() {
        td2.a aVar = getLiveStartUIC().f389172c;
        if (aVar != null) {
            aj0.c.e(aVar, aj0.b.f3765h4, null, 2, null);
        }
    }

    @Override // xi0.g
    public void onBattleDismiss() {
        com.tencent.mm.plugin.finder.live.plugin.sa saVar = getLiveStartUIC().W;
        if (saVar != null) {
            saVar.A1();
        }
    }

    @Override // xi0.g
    public void onBattleEnd() throws JSONException {
        de2.k4 liveStartUIC = getLiveStartUIC();
        td2.a aVar = liveStartUIC.f389172c;
        if (aVar != null) {
            aj0.c.e(aVar, aj0.b.f3761g4, null, 2, null);
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.i4 i4Var = yc2.i4.G;
        JSONObject jSONObject = new JSONObject();
        yc2.h1 h1Var = yc2.h1.f433922e;
        jSONObject.putOpt("type", 7);
        qb2.h4 h4Var = ((zd2.d4) liveStartUIC.c(zd2.d4.class)).Y;
        jSONObject.putOpt("result", h4Var != null ? h4Var.f334434a : null);
        pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
    }

    @Override // xi0.g
    public void onBattleStart() {
        de2.k4 liveStartUIC = getLiveStartUIC();
        liveStartUIC.getClass();
        zb2.h hVar = zb2.h.f443354a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LinkMicTimeoutTimer", "stopApplyBattleTimer", null);
        com.tencent.mm.sdk.platformtools.x3.l(zb2.h.f443359f);
        td2.a aVar = liveStartUIC.f389172c;
        if (aVar != null) {
            aj0.c.e(aVar, aj0.b.f3757f4, null, 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x00b1  */
    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCallStateChanged(int r23, java.lang.String r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 652
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.t1.onCallStateChanged(int, java.lang.String):void");
    }

    @Override // xi0.g
    public void onCloseLiveMic(xi0.f info) throws JSONException {
        com.tencent.mm.plugin.finder.live.plugin.z7 z7Var;
        kotlin.jvm.internal.o.g(info, "info");
        de2.k4 liveStartUIC = getLiveStartUIC();
        liveStartUIC.getClass();
        xd2.p pVarV3 = ((zd2.d4) liveStartUIC.c(zd2.d4.class)).V3();
        String str = liveStartUIC.f210430f;
        if (pVarV3 == null || !com.tencent.mm.sdk.platformtools.x8.D0(pVarV3.f422724f, info.f423950c)) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "close mic. info:" + info + " linkState:" + ((zd2.d4) liveStartUIC.c(zd2.d4.class)).C + " liveData.business(LiveCommonSlice::class.java).audienceLinkMicUserList:" + ((zd2.d4) liveStartUIC.c(zd2.d4.class)).f443714w, null);
            List list = ((zd2.d4) liveStartUIC.c(zd2.d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            ah0.v.F(list, new de2.e3(info));
            List list2 = ((zd2.d4) liveStartUIC.c(zd2.d4.class)).A;
            kotlin.jvm.internal.o.f(list2, "<get-linkMicUserInfoList>(...)");
            ah0.v.F(list2, new de2.f3(info));
            td2.a aVar = liveStartUIC.f389172c;
            if (aVar != null) {
                th0.q qVar = liveStartUIC.f389174e;
                lf0.g gVar = qVar != null ? qVar.I1 : null;
                JSONObject jSONObjectH = qVar != null ? qVar.H() : null;
                th0.q qVar2 = liveStartUIC.f389174e;
                k0.notifySEIMicUserChange$default(aVar, gVar, jSONObjectH, qVar2 != null ? qVar2.S0() : null, false, null, 24, null);
            }
            com.tencent.mm.plugin.finder.live.plugin.s3 s3Var = liveStartUIC.N;
            if (s3Var != null) {
                s3Var.C1();
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, "close mic pk. curLinkUser:" + pVarV3 + " linkState:" + ((zd2.d4) liveStartUIC.c(zd2.d4.class)).C, null);
            if (pVarV3.f422726h) {
                List list3 = ((zd2.d4) liveStartUIC.c(zd2.d4.class)).f443706s;
                kotlin.jvm.internal.o.d(list3);
                ph5.h0.B(list3);
                ki0.v.f289678a.i(null);
                ((zd2.d4) liveStartUIC.c(zd2.d4.class)).J3();
                if (((zd2.d4) liveStartUIC.c(zd2.d4.class)).p4() && (z7Var = liveStartUIC.K) != null) {
                    ah0.v.V(new com.tencent.mm.plugin.finder.live.plugin.w7(z7Var));
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "notifyUIAfterCloseLinkPk audienceLinkMicUserList=" + ((zd2.d4) liveStartUIC.c(zd2.d4.class)).f443714w, null);
                kotlin.jvm.internal.o.f(((zd2.d4) liveStartUIC.c(zd2.d4.class)).f443714w, "<get-audienceLinkMicUserList>(...)");
                if (!r1.isEmpty()) {
                    td2.a aVar2 = liveStartUIC.f389172c;
                    if (aVar2 != null) {
                        aVar2.setLastPkMicUser(null);
                    }
                    td2.a aVar3 = liveStartUIC.f389172c;
                    if (aVar3 != null) {
                        th0.q qVar3 = liveStartUIC.f389174e;
                        lf0.g gVar2 = qVar3 != null ? qVar3.I1 : null;
                        JSONObject jSONObjectH2 = qVar3 != null ? qVar3.H() : null;
                        th0.q qVar4 = liveStartUIC.f389174e;
                        k0.notifySEIMicUserChange$default(aVar3, gVar2, jSONObjectH2, qVar4 != null ? qVar4.S0() : null, false, null, 24, null);
                    }
                }
                com.tencent.mm.plugin.finder.live.plugin.s3 s3Var2 = liveStartUIC.N;
                if (s3Var2 != null) {
                    s3Var2.C1();
                }
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(yc2.m2.f434117s, "", -1, -1);
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa qaVar = (pp2.qa) mVarC;
                yc2.i4 i4Var = yc2.i4.G;
                JSONObject jSONObject = new JSONObject();
                yc2.h1 h1Var = yc2.h1.f433922e;
                jSONObject.putOpt("type", 8);
                jSONObject.putOpt("result", 0);
                pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f110285h, "onCloseLiveMic info:" + info, null);
    }

    @Override // xi0.g
    public void onCloseLiveMicNotify() {
        com.tencent.mm.plugin.finder.live.plugin.sa saVar = getLiveStartUIC().W;
        if (saVar != null) {
            saVar.u1();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void onLiveEventCallback(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f110285h, "sdk callback errorCode:" + i16, null);
        getLiveStartUIC().F(i16, bundle);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, zb2.a
    public void onRandomMatchTimeout() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f110285h, "random match mic timeout, will auto cancel. curLinkState:" + ((zd2.d4) business(zd2.d4.class)).C, null);
        de2.k4 liveStartUIC = getLiveStartUIC();
        if (((zd2.d4) liveStartUIC.c(zd2.d4.class)).C == 5) {
            liveStartUIC.p(new de2.v3(liveStartUIC));
        }
    }

    @Override // xi0.g
    public void onRandomMicAccept(xa1 appMsg, dd1 info) {
        th1 th1Var;
        kotlin.jvm.internal.o.g(appMsg, "appMsg");
        kotlin.jvm.internal.o.g(info, "info");
        com.tencent.mm.sdk.platformtools.m2.j(this.f110285h, "onRandomNewMicAccept info:" + info, null);
        de2.k4 liveStartUIC = getLiveStartUIC();
        liveStartUIC.getClass();
        li4 li4Var = (li4) info.getCustom(0);
        if (li4Var == null || (th1Var = (th1) li4Var.getCustom(0)) == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("onRandomMicAccept: new accept anchor link mic pk. nickName: ");
        FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
        sb6.append(finderContact != null ? finderContact.getNickname() : null);
        com.tencent.mm.sdk.platformtools.m2.j(liveStartUIC.f210430f, sb6.toString(), null);
        ((zd2.d4) liveStartUIC.c(zd2.d4.class)).C = 2;
        w50 w50Var = liveStartUIC.L;
        if (w50Var != null) {
            FinderContact finderContact2 = (FinderContact) th1Var.getCustom(0);
            w50Var.w1(finderContact2 != null ? finderContact2.getHeadUrl() : null);
        }
        zb2.h.f443354a.f();
        ah0.v.T(4000L, new de2.w3(liveStartUIC, th1Var));
    }

    @Override // xi0.g
    public void onRandomMicApply(fd1 info) {
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        i72.r0 r0Var;
        FinderContact finderContact;
        FinderContact finderContact2;
        kotlin.jvm.internal.o.g(info, "info");
        de2.k4 liveStartUIC = getLiveStartUIC();
        liveStartUIC.getClass();
        th1 th1Var = (th1) info.getCustom(0);
        StringBuilder sb6 = new StringBuilder("onRandomMicApply: apply anchor link mic pk. toContact.username:");
        sb6.append((th1Var == null || (finderContact2 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact2.getUsername());
        sb6.append(", toContact.nickname:");
        sb6.append((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getNickname());
        com.tencent.mm.sdk.platformtools.m2.j(liveStartUIC.f210430f, sb6.toString(), null);
        if (th1Var != null) {
            ((zd2.d4) liveStartUIC.c(zd2.d4.class)).C = 2;
            w50 w50Var = liveStartUIC.L;
            if (w50Var != null) {
                FinderContact finderContact3 = (FinderContact) th1Var.getCustom(0);
                w50Var.w1(finderContact3 != null ? finderContact3.getHeadUrl() : null);
            }
            zb2.h.f443354a.f();
            td2.a aVar = liveStartUIC.f389172c;
            if (aVar == null || (data = aVar.getData()) == null || (liveRoomControllerStore = data.f422692f) == null || (r0Var = (i72.r0) liveRoomControllerStore.controller(i72.r0.class)) == null) {
                return;
            }
            i72.r0.Q3(r0Var, th1Var, info, 1, null, null, 24, null);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f110285h, "onSceneEnd errType:" + i16 + ", errCode:" + i17 + ", scene:" + n1Var, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x00e4  */
    @Override // com.tencent.mm.plugin.finder.live.view.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void release() {
        /*
            Method dump skipped, instructions count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.t1.release():void");
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void resume() throws JSONException {
        ul0 ul0Var;
        super.resume();
        de2.k4 liveStartUIC = getLiveStartUIC();
        ((r62.p) liveStartUIC.c(r62.p.class)).A3();
        com.tencent.mm.plugin.finder.live.plugin.v5 v5Var = liveStartUIC.f210429e0;
        if (v5Var != null) {
            v5Var.onResume();
        }
        v40 v40Var = liveStartUIC.f210455u;
        if (v40Var == null || (ul0Var = v40Var.f108632u) == null) {
            return;
        }
        ul0Var.onResume();
    }

    public final void setTAG(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f110285h = str;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void start() {
        super.start();
        de2.k4 liveStartUIC = getLiveStartUIC();
        liveStartUIC.f210443l0 = ((zd2.v0) liveStartUIC.c(zd2.v0.class)).f444198p2;
        liveStartUIC.N(false);
        if (((zd2.v0) liveStartUIC.c(zd2.v0.class)).W4()) {
            com.tencent.mm.sdk.platformtools.e4 e4Var = liveStartUIC.f210441k0;
            e4Var.d();
            e4Var.c(1000L, 1000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0038  */
    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void statusChange(aj0.b r21, android.os.Bundle r22) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 477
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.t1.statusChange(aj0.b, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void stop() {
        super.stop();
        getLiveStartUIC().t();
    }
}

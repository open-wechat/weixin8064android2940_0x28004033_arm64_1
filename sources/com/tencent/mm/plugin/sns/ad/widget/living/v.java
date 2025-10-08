package com.tencent.mm.plugin.sns.ad.widget.living;

import android.content.Context;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.storage.w6;
import java.lang.ref.WeakReference;
import pw3.l0;
import pw3.x0;
import wq4.a21;
import wq4.jp1;
import wq4.q84;
import wq4.v61;
import wq4.xy3;
import zb5.k0;

/* loaded from: classes4.dex */
public final class v {

    /* renamed from: e */
    public static final u f153980e = new u(null);

    /* renamed from: f */
    public static final u2 f153981f = new u2(3);

    /* renamed from: a */
    public final AdLivingStreamContainer f153982a;

    /* renamed from: b */
    public SnsInfo f153983b;

    /* renamed from: c */
    public boolean f153984c;

    /* renamed from: d */
    public t f153985d;

    public v(AdLivingStreamContainer adLivingStreamContainer) {
        this.f153982a = adLivingStreamContainer;
    }

    public static final boolean a(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("checkShowAdLivingStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
        boolean zA = f153980e.a(snsInfo);
        SnsMethodCalculate.markEndTimeMs("checkShowAdLivingStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
        return zA;
    }

    public final void b() {
        jp1 jp1Var;
        xy3 xy3Var;
        xy3 xy3Var2;
        SnsMethodCalculate.markStartTimeMs("doExitAdLiveRoom", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
        AdLivingStreamContainer adLivingStreamContainer = this.f153982a;
        if (adLivingStreamContainer != null) {
            SnsMethodCalculate.markStartTimeMs("doExitAdLiveRoom", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            try {
                StringBuilder sb6 = new StringBuilder("doExitAdLiveRoom, enable is ");
                a21 a21Var = adLivingStreamContainer.mGetLiveInfoResp;
                sb6.append((a21Var == null || (xy3Var2 = (xy3) a21Var.getCustom(17)) == null) ? null : Boolean.valueOf(xy3Var2.getBoolean(0)));
                sb6.append(", mIsEnterAdRoom is ");
                sb6.append(adLivingStreamContainer.mIsEnterAdRoom);
                sb6.append(", mNeedExitAdRoomReq is ");
                sb6.append(adLivingStreamContainer.mNeedExitAdRoomReq);
                sb6.append(", mIsPlayerPaused is ");
                sb6.append(adLivingStreamContainer.D);
                m2.j("MicroMsg.AdLivingStreamContainer", sb6.toString(), null);
                if (!adLivingStreamContainer.D) {
                    adLivingStreamContainer.f();
                }
                adLivingStreamContainer.A = adLivingStreamContainer.F;
                a21 a21Var2 = adLivingStreamContainer.mGetLiveInfoResp;
                if (((a21Var2 == null || (xy3Var = (xy3) a21Var2.getCustom(17)) == null || !xy3Var.getBoolean(0)) ? false : true) && adLivingStreamContainer.mNeedExitAdRoomReq && adLivingStreamContainer.mIsEnterAdRoom) {
                    adLivingStreamContainer.mIsEnterAdRoom = false;
                    a21 a21Var3 = adLivingStreamContainer.mGetLiveInfoResp;
                    Long lValueOf = a21Var3 != null ? Long.valueOf(a21Var3.getLong(18)) : null;
                    a21 a21Var4 = adLivingStreamContainer.mGetLiveInfoResp;
                    Long lValueOf2 = (a21Var4 == null || (jp1Var = (jp1) a21Var4.getCustom(1)) == null) ? null : Long.valueOf(jp1Var.getLong(0));
                    a21 a21Var5 = adLivingStreamContainer.mGetLiveInfoResp;
                    String string = a21Var5 != null ? a21Var5.getString(19) : null;
                    a21 a21Var6 = adLivingStreamContainer.mGetLiveInfoResp;
                    String string2 = a21Var6 != null ? a21Var6.getString(20) : null;
                    v61 v61Var = adLivingStreamContainer.mFinderJoinLiveResp;
                    com.tencent.mm.protobuf.g byteString = v61Var != null ? v61Var.getByteString(1) : null;
                    adLivingStreamContainer.C = System.currentTimeMillis() / 1000;
                    StringBuilder sb7 = new StringBuilder("doExitAdLiveRoom, liveId is ");
                    sb7.append(lValueOf2);
                    sb7.append(", objectId is ");
                    sb7.append(lValueOf);
                    sb7.append(", nonceId is ");
                    sb7.append(string);
                    sb7.append(", mFinderUsername is ");
                    sb7.append(adLivingStreamContainer.mFinderUsername);
                    sb7.append(", sessionBuffer is ");
                    sb7.append(string2);
                    sb7.append(", mJoinLiveEndTimestamp is ");
                    String str = string;
                    sb7.append(adLivingStreamContainer.C);
                    sb7.append(", liveCookies is ");
                    sb7.append(byteString);
                    m2.j("MicroMsg.AdLivingStreamContainer", sb7.toString(), null);
                    if (!(lValueOf2 == null)) {
                        if (!(lValueOf == null)) {
                            if (!(str == null)) {
                                m2.j("MicroMsg.AdLivingStreamContainer", "do getLiveMsg", null);
                                adLivingStreamContainer.f153838J = new c(new WeakReference(adLivingStreamContainer));
                                k0 k0Var = (k0) n0.c(k0.class);
                                String str2 = adLivingStreamContainer.mFinderUsername;
                                byte[] bArrG = byteString != null ? byteString.g() : null;
                                c cVar = adLivingStreamContainer.f153838J;
                                kotlin.jvm.internal.o.d(cVar);
                                kotlin.jvm.internal.o.d(k0Var);
                                k0.y3(k0Var, null, str2, bArrG, lValueOf2.longValue(), lValueOf.longValue(), str, 11, true, 0, null, 0, null, null, cVar, null, null, null, false, null, null, 0L, null, 3088128, null).j();
                            }
                        }
                    }
                }
                adLivingStreamContainer.g();
                adLivingStreamContainer.m();
            } catch (Throwable th6) {
                pw3.p.c("doExitAdLiveRoom error", th6);
                m2.e("MicroMsg.AdLivingStreamContainer", "doExitAdLiveRoom, exp is" + th6, null);
            }
            SnsMethodCalculate.markEndTimeMs("doExitAdLiveRoom", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        }
        SnsMethodCalculate.markEndTimeMs("doExitAdLiveRoom", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(int r23, int r24) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.living.v.c(int, int):void");
    }

    public final void d(SnsInfo snsInfo, int i16, q84 q84Var, Integer num, Integer num2) {
        SnsMethodCalculate.markStartTimeMs("fillAdLivingStreamViewInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
        try {
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLivingStreamHelper", "fillAdLivingStreamViewInfo, exp is " + th6, null);
        }
        if (snsInfo == null || q84Var == null) {
            m2.e("MicroMsg.AdLivingStreamHelper", "fillAdLivingStreamViewInfo, but snsInfo or media is null", null);
            SnsMethodCalculate.markEndTimeMs("fillAdLivingStreamViewInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
            return;
        }
        AdLivingStreamContainer adLivingStreamContainer = this.f153982a;
        if (adLivingStreamContainer == null) {
            m2.e("MicroMsg.AdLivingStreamHelper", "fillAdLivingStreamViewInfo, but adLivingViewContainer is null", null);
            SnsMethodCalculate.markEndTimeMs("fillAdLivingStreamViewInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
            return;
        }
        if (!l0.O(this.f153983b, snsInfo)) {
            h();
        }
        boolean z16 = true;
        if (!l0.O(adLivingStreamContainer.getMSnsInfo(), snsInfo)) {
            this.f153984c = false;
            adLivingStreamContainer.getClass();
            SnsMethodCalculate.markStartTimeMs("resetParams", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            adLivingStreamContainer.startEnterAdLiveRoomTime = 0L;
            adLivingStreamContainer.F = 0L;
            adLivingStreamContainer.C = 0L;
            adLivingStreamContainer.B = 0L;
            adLivingStreamContainer.E = false;
            adLivingStreamContainer.D = true;
            adLivingStreamContainer.mIsEnterAdRoom = false;
            adLivingStreamContainer.mFinderJoinLiveResp = null;
            adLivingStreamContainer.setEventListenerEnabled(true);
            SnsMethodCalculate.markEndTimeMs("resetParams", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        }
        adLivingStreamContainer.setVisibility(0);
        if (i0.c(x0.V(snsInfo), 2) != 771) {
            z16 = false;
        }
        adLivingStreamContainer.setMIsPlayCompleted(z16);
        if (adLivingStreamContainer.getMSnsInfo() == null || this.f153983b == null) {
            this.f153983b = snsInfo;
            adLivingStreamContainer.setMSnsInfo(snsInfo);
            this.f153984c = false;
            c(i16, 3);
            ImageView mStatusIcon = adLivingStreamContainer.getMStatusIcon();
            if (mStatusIcon != null) {
                mStatusIcon.setVisibility(0);
            }
            adLivingStreamContainer.n(q84Var, num, num2);
        }
        ImageView mThumbView = adLivingStreamContainer.getMThumbView();
        if (mThumbView != null) {
            Context context = adLivingStreamContainer.getContext();
            i1 i1VarNa = l4.Na();
            int iHashCode = context.hashCode();
            w6 w6VarD = w6.d();
            w6VarD.f183871b = snsInfo.getTimeLine().CreateTime;
            i1VarNa.n0(q84Var, mThumbView, -1, iHashCode, w6VarD);
        }
        SnsMethodCalculate.markEndTimeMs("fillAdLivingStreamViewInfo", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
    }

    public final AdLivingStreamContainer e() {
        SnsMethodCalculate.markStartTimeMs("getAdLivingViewContainer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
        SnsMethodCalculate.markEndTimeMs("getAdLivingViewContainer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
        return this.f153982a;
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
        try {
            m2.j("MicroMsg.AdLivingStreamHelper", "onUIDestroy", null);
            f153981f.c(-1);
            AdLivingStreamContainer adLivingStreamContainer = this.f153982a;
            if (adLivingStreamContainer != null) {
                adLivingStreamContainer.l();
            }
            h();
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLivingStreamHelper", "onUIDestroy, exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
    }

    public final void g() {
        SnsMethodCalculate.markStartTimeMs("pausePlayerStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
        boolean zC = f153980e.c();
        AdLivingStreamContainer adLivingStreamContainer = this.f153982a;
        if (!zC) {
            m2.j("MicroMsg.AdLivingStreamHelper", "isNotAdLivingFrequencyLimit, pausePlayerStream", null);
            this.f153984c = false;
            if (adLivingStreamContainer != null) {
                adLivingStreamContainer.k();
            }
            SnsMethodCalculate.markEndTimeMs("pausePlayerStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
            return;
        }
        if (adLivingStreamContainer != null ? kotlin.jvm.internal.o.b(adLivingStreamContainer.j(), Boolean.TRUE) : false) {
            m2.j("MicroMsg.AdLivingStreamHelper", "pausePlayerStream", null);
            this.f153984c = false;
            adLivingStreamContainer.k();
        } else {
            m2.s("MicroMsg.AdLivingStreamHelper", "pausePlayerStream, but player is not playing", null);
        }
        SnsMethodCalculate.markEndTimeMs("pausePlayerStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
    }

    public final void h() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
        this.f153984c = false;
        this.f153983b = null;
        AdLivingStreamContainer adLivingStreamContainer = this.f153982a;
        if (adLivingStreamContainer != null) {
            adLivingStreamContainer.m();
        }
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
    }

    public final void i() {
        SnsMethodCalculate.markStartTimeMs("startAdStreamPlayer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
        boolean zC = f153980e.c();
        AdLivingStreamContainer adLivingStreamContainer = this.f153982a;
        if (zC) {
            if (adLivingStreamContainer != null ? kotlin.jvm.internal.o.b(adLivingStreamContainer.j(), Boolean.TRUE) : false) {
                m2.s("MicroMsg.AdLivingStreamHelper", "startAdStreamPlayer, but player is playing", null);
                SnsMethodCalculate.markEndTimeMs("startAdStreamPlayer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
                return;
            }
        }
        m2.j("MicroMsg.AdLivingStreamHelper", "startAdStreamPlayer", null);
        this.f153984c = true;
        Integer numValueOf = adLivingStreamContainer != null ? Integer.valueOf(adLivingStreamContainer.getMPlayerStatus()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            if (adLivingStreamContainer != null) {
                adLivingStreamContainer.p();
            }
        } else if (adLivingStreamContainer != null) {
            SnsMethodCalculate.markStartTimeMs("resumePlayerStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            try {
                m2.j("MicroMsg.AdLivingStreamContainer", "resumePlayerStream, mIsPlayCompleted is " + adLivingStreamContainer.mIsPlayCompleted + ", mIsPlayerPaused is " + adLivingStreamContainer.D, null);
            } catch (Throwable th6) {
                m2.e("MicroMsg.AdLivingStreamContainer", "resumePlayerStream, exp is" + th6, null);
            }
            if (adLivingStreamContainer.mIsPlayCompleted) {
                SnsMethodCalculate.markEndTimeMs("resumePlayerStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            } else {
                if (adLivingStreamContainer.D) {
                    adLivingStreamContainer.h();
                }
                adLivingStreamContainer.D = false;
                adLivingStreamContainer.mPlayerStatus = 1;
                ImageView imageView = adLivingStreamContainer.mStatusIcon;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                y00.i0 i0Var = adLivingStreamContainer.mPlayer;
                if (i0Var != null) {
                    ((fg2.i0) i0Var).G();
                }
                SnsMethodCalculate.markEndTimeMs("resumePlayerStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            }
        }
        SnsMethodCalculate.markEndTimeMs("startAdStreamPlayer", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
    }
}

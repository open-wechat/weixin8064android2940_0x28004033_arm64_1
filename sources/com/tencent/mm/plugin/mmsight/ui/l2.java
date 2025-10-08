package com.tencent.mm.plugin.mmsight.ui;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.v2helper;
import org.chromium.net.NetError;

/* loaded from: classes13.dex */
public class l2 {

    /* renamed from: a */
    public final /* synthetic */ int f140565a;

    /* renamed from: b */
    public final /* synthetic */ SightCaptureUI f140566b;

    public l2(SightCaptureUI sightCaptureUI, int i16) {
        this.f140566b = sightCaptureUI;
        this.f140565a = i16;
    }

    public void a(byte[] bArr, int i16, int i17, int i18, int i19) throws Resources.NotFoundException {
        int i26;
        if (bArr == null || i16 < 0 || i17 < 0 || i18 < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCaptureUI", "onPictureYuvTaken, data is null!! current state: %d", Integer.valueOf(this.f140566b.f140428h));
            SightCaptureUI sightCaptureUI = this.f140566b;
            sightCaptureUI.f140436p1 = false;
            if (sightCaptureUI.f140428h == 7) {
                sightCaptureUI.Z6(this.f140565a);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "data frameWidth %s frameHeight %s rotate %s deviceDegree %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        SightCaptureUI.L6(this.f140566b);
        this.f140566b.Q6();
        SightCaptureUI sightCaptureUI2 = this.f140566b;
        sightCaptureUI2.Q = i16;
        sightCaptureUI2.R = i17;
        sightCaptureUI2.S = i18;
        sightCaptureUI2.T = i19;
        byte[] bArr2 = sightCaptureUI2.P;
        if (bArr2 != null) {
            w63.x.f389385d.o(bArr2);
            this.f140566b.P = null;
        }
        this.f140566b.P = w63.x.f389385d.m(Integer.valueOf(bArr.length));
        System.arraycopy(bArr, 0, this.f140566b.P, 0, bArr.length);
        SightCaptureUI sightCaptureUI3 = this.f140566b;
        rd5.u0 u0Var = rd5.t0.f344539d;
        j2 j2Var = new j2(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        sightCaptureUI3.f140440r1 = t0Var.j(j2Var, 0L);
        v63.x.b(true, s63.d.n("TIME_RECODER_2_PLAY"));
        SightCaptureUI sightCaptureUI4 = this.f140566b;
        if (sightCaptureUI4.f140452x0) {
            i26 = Math.abs(i18 - i19) != 0 ? 0 : 180;
            bArr = s63.d.w(bArr, i16, i17, i26 % v2helper.VOIP_ENC_HEIGHT_LV1);
            this.f140566b.E.a(bArr, true, 0);
        } else {
            if (i19 == 180) {
                i18 += i19;
            }
            if (i18 > 360) {
                i18 += NetError.ERR_HTTP2_INADEQUATE_TRANSPORT_SECURITY;
            }
            i26 = i18;
            sightCaptureUI4.E.a(bArr, false, i26);
        }
        SightCaptureUI sightCaptureUI5 = this.f140566b;
        sightCaptureUI5.U = bArr;
        sightCaptureUI5.V = i26;
        sightCaptureUI5.Z6(3);
        this.f140566b.f140437q.post(new k2(this));
        int i27 = this.f140566b.W.f140022o;
        if (i27 == 1 || i27 == 2 || i27 == 7) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13819, 1, Integer.valueOf(this.f140566b.W.f140022o), this.f140566b.W.f140024q, Long.valueOf(x8.i1()));
        }
    }
}

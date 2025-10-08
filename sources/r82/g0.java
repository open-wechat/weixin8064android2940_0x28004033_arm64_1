package r82;

import com.tencent.trtc.TRTCCloudDef;

/* loaded from: classes14.dex */
public final class g0 extends ei0.l1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o2 f343201a;

    public g0(o2 o2Var) {
        this.f343201a = o2Var;
    }

    @Override // com.tencent.trtc.TRTCCloudListener.TRTCAudioFrameListener
    public void onCapturedAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        p82.a aVarX3;
        o2 o2Var = this.f343201a;
        try {
            if (!o2Var.W3().N3() || tRTCAudioFrame == null || (aVarX3 = o2Var.X3()) == null) {
                return;
            }
            ((s82.v) aVarX3).m(tRTCAudioFrame);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveKTVSingController", "onCapturedAudioFrame: " + th6.getMessage(), null);
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener.TRTCAudioFrameListener
    public void onLocalProcessedAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        p82.a aVarX3;
        o2 o2Var = this.f343201a;
        try {
            if (!o2Var.W3().N3() || tRTCAudioFrame == null || (aVarX3 = o2Var.X3()) == null) {
                return;
            }
            ((s82.v) aVarX3).n(tRTCAudioFrame);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveKTVSingController", "onLocalProcessedAudioFrame: " + th6.getMessage(), null);
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener.TRTCAudioFrameListener
    public void onRemoteUserAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame, String str) {
        p82.a aVarX3;
        o2 o2Var = this.f343201a;
        try {
            if (!o2Var.W3().N3() || tRTCAudioFrame == null || (aVarX3 = o2Var.X3()) == null) {
                return;
            }
            ((s82.v) aVarX3).o(tRTCAudioFrame, str);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveKTVSingController", "onRemoteUserAudioFrame: " + th6.getMessage(), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    @Override // com.tencent.trtc.TRTCCloudListener.TRTCAudioFrameListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onVoiceEarMonitorAudioFrame(com.tencent.trtc.TRTCCloudDef.TRTCAudioFrame r4) {
        /*
            r3 = this;
            r82.o2 r0 = r3.f343201a
            zd2.x0 r1 = r0.W3()
            boolean r1 = r1.N3()
            if (r1 == 0) goto L55
            if (r4 == 0) goto L55
            p82.a r0 = r0.X3()
            if (r0 == 0) goto L55
            s82.v r0 = (s82.v) r0
            boolean r1 = r0.k()
            if (r1 != 0) goto L1d
            goto L55
        L1d:
            p82.b r1 = r0.f353805i
            if (r1 == 0) goto L2b
            s82.z r1 = (s82.z) r1
            boolean r1 = r1.b()
            r2 = 1
            if (r1 != r2) goto L2b
            goto L2c
        L2b:
            r2 = 0
        L2c:
            if (r2 == 0) goto L55
            tb2.e r1 = r0.f353801e
            java.lang.Class<ae2.e> r2 = ae2.e.class
            androidx.lifecycle.c1 r1 = r1.a(r2)
            ae2.e r1 = (ae2.e) r1
            kotlinx.coroutines.flow.i2 r1 = r1.f2603n
            kotlinx.coroutines.flow.g3 r1 = (kotlinx.coroutines.flow.g3) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L55
            s82.u r1 = r0.f353806m
            boolean r1 = r1.c()
            if (r1 != 0) goto L55
            w82.a r0 = r0.f353812s
            r0.c(r4)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.g0.onVoiceEarMonitorAudioFrame(com.tencent.trtc.TRTCCloudDef$TRTCAudioFrame):void");
    }
}

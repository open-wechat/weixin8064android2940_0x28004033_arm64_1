package p41;

import com.tencent.mm.plugin.mmsight.api.MMSightRecordView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class x implements t63.h {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f324201a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsruntime.h0 f324202b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f324203c;

    /* renamed from: d, reason: collision with root package name */
    public int f324204d = Integer.MIN_VALUE;

    public x(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f324201a = lVar;
        this.f324202b = (com.tencent.mm.plugin.appbrand.jsruntime.h0) lVar.getJsRuntime().r0(com.tencent.mm.plugin.appbrand.jsruntime.h0.class);
    }

    public void a(MMSightRecordView mMSightRecordView) {
        m2.j("MicroMsg.FrameDataCallbackHelper", "onUIResume mNeedCallback:%b", Boolean.valueOf(this.f324203c));
        if (this.f324203c) {
            if (mMSightRecordView == null) {
                m2.s("MicroMsg.FrameDataCallbackHelper", "onUIResume recordView null", null);
                return;
            }
            int i16 = this.f324204d;
            if (i16 == Integer.MIN_VALUE) {
                m2.s("MicroMsg.FrameDataCallbackHelper", "onUIResume invalid mCurrentSharedBufferId", null);
                return;
            }
            com.tencent.mm.plugin.appbrand.jsruntime.h0 h0Var = this.f324202b;
            if (h0Var == null) {
                m2.s("MicroMsg.FrameDataCallbackHelper", "onUIResume mSharedBufferAddon null", null);
            } else {
                mMSightRecordView.c(((com.tencent.mm.plugin.appbrand.jsruntime.n) h0Var).w0(i16), this);
            }
        }
    }
}

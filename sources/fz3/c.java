package fz3;

import android.view.Display;
import android.view.WindowManager;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w8;
import iw1.c0;
import iw1.e0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ph5.z;
import y00.v0;

/* loaded from: classes9.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c f234377d = new c();

    public c() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig$supportHdr$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig$supportHdr$2");
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_support_hdr_video, true)) {
            ((w8) ((v0) n0.c(v0.class))).getClass();
            zi2.e eVar = zi2.e.f445008a;
            boolean zB = eVar.b();
            ((w8) ((v0) n0.c(v0.class))).getClass();
            boolean zC = eVar.c();
            m2.j("MicroMsg.Improve.SnsConfig", "codecHdr10Support:" + zB + " codecHdrHlgSupport:" + zC, null);
            Object systemService = a3.f181960a.getSystemService("window");
            o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Display.HdrCapabilities hdrCapabilities = ((WindowManager) systemService).getDefaultDisplay().getHdrCapabilities();
            if (hdrCapabilities == null) {
                boolValueOf = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig$supportHdr$2");
            } else {
                int[] supportedHdrTypes = hdrCapabilities.getSupportedHdrTypes();
                o.f(supportedHdrTypes, "getSupportedHdrTypes(...)");
                boolean zD = z.D(supportedHdrTypes, 2);
                int[] supportedHdrTypes2 = hdrCapabilities.getSupportedHdrTypes();
                o.f(supportedHdrTypes2, "getSupportedHdrTypes(...)");
                boolean zD2 = z.D(supportedHdrTypes2, 3);
                m2.j("MicroMsg.Improve.SnsConfig", "screenHdr10Support:" + zD + " screenHdrHlgSupport:" + zD2, null);
                boolValueOf = Boolean.valueOf(zB && zC && zD && zD2);
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig$supportHdr$2");
            }
        } else {
            m2.j("MicroMsg.Improve.SnsConfig", "supportHdr config false", null);
            boolValueOf = Boolean.FALSE;
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig$supportHdr$2");
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig$supportHdr$2");
        return boolValueOf;
    }
}

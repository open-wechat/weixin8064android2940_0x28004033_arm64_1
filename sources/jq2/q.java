package jq2;

import android.hardware.Camera;
import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.jsapi.audio.b3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import wk5.n0;

/* loaded from: classes13.dex */
public final class q {

    /* renamed from: a */
    public boolean f282170a;

    /* renamed from: b */
    public di5.l f282171b;

    /* renamed from: c */
    public long f282172c;

    /* renamed from: d */
    public Camera.Parameters f282173d;

    /* renamed from: e */
    public int f282174e;

    /* renamed from: f */
    public String f282175f = "";

    /* renamed from: g */
    public String f282176g = "";

    /* renamed from: h */
    public long f282177h = 8388608;

    public static final /* synthetic */ String a(q qVar) {
        qVar.getClass();
        return "MicroMsg.FaceFlashRecordManagerForPay";
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(jq2.q r13, java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jq2.q.b(jq2.q, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c(String str, String str2) {
        new qz1.e(Integer.valueOf(this.f282174e), this.f282175f, this.f282176g, "", str, str2).j().K(new m(this));
    }

    public final void d(Camera.Parameters parameters) {
        if (this.f282170a) {
            try {
                this.f282173d = parameters;
                Integer numValueOf = parameters != null ? Integer.valueOf(parameters.getInt("rotation")) : null;
                String str = parameters != null ? parameters.get("preview-size") : null;
                List listB0 = str != null ? n0.b0(str, new String[]{"x"}, false, 0, 6, null) : null;
                if (listB0 != null) {
                    oz1.s.e().g(numValueOf != null ? numValueOf.intValue() : 0, Integer.parseInt((String) listB0.get(0)), Integer.parseInt((String) listB0.get(1)), false, 0, Integer.parseInt((String) listB0.get(0)), Integer.parseInt((String) listB0.get(1)), false, false);
                }
            } catch (Exception unused) {
                m2.j("MicroMsg.FaceFlashRecordManagerForPay", "initRecord exception", null);
            }
        }
    }

    public final void e() {
        if (!this.f282170a || oz1.s.e().h()) {
            return;
        }
        m2.j("MicroMsg.FaceFlashRecordManagerForPay", b3.NAME, null);
        oz1.s.e().k();
        boolean z16 = x8.f182599a;
        this.f282172c = SystemClock.elapsedRealtime();
    }
}

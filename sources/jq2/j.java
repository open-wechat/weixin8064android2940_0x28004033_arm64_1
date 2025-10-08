package jq2;

import android.content.Intent;
import android.hardware.Camera;
import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.jsapi.audio.b3;
import com.tencent.mm.plugin.appbrand.jsapi.audio.j3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class j {

    /* renamed from: d, reason: collision with root package name */
    public String f282140d;

    /* renamed from: g, reason: collision with root package name */
    public Intent f282143g;

    /* renamed from: j, reason: collision with root package name */
    public Camera.Parameters f282146j;

    /* renamed from: k, reason: collision with root package name */
    public q3 f282147k;

    /* renamed from: a, reason: collision with root package name */
    public boolean f282137a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f282138b = false;

    /* renamed from: c, reason: collision with root package name */
    public long f282139c = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f282141e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f282142f = "";

    /* renamed from: h, reason: collision with root package name */
    public boolean f282144h = false;

    /* renamed from: i, reason: collision with root package name */
    public Runnable f282145i = null;

    /* renamed from: l, reason: collision with root package name */
    public int f282148l = -1;

    /* renamed from: m, reason: collision with root package name */
    public int f282149m = 0;

    public void a(Intent intent, int i16) {
        this.f282137a = intent.getBooleanExtra("needVideo", false);
        oz1.s.e().f323253h = this.f282137a;
        this.f282140d = intent.getStringExtra("appId");
        this.f282141e = intent.getStringExtra("k_ticket");
        this.f282142f = intent.getStringExtra("request_verify_pre_info");
        this.f282149m = intent.getIntExtra("key_video_upload_type", 0);
        this.f282148l = i16;
        this.f282147k = new q3("face_video_upload_req_handler");
        if (i16 == 0) {
            this.f282144h = true;
        }
        m2.j("MicroMsg.FaceFlashManagerRecorder", "needVideo %s,mAppId %s acceptVoiceFromOutSide:%s", Boolean.valueOf(this.f282137a), this.f282140d, Boolean.valueOf(this.f282144h));
    }

    public void b(Camera.Parameters parameters) {
        if (this.f282137a) {
            try {
                boolean z16 = this.f282149m == 1;
                this.f282146j = parameters;
                int i16 = parameters.getInt("rotation");
                String[] strArrSplit = parameters.get("preview-size").split("x");
                oz1.s.e().g(i16, Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), false, 0, Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), this.f282144h, z16);
            } catch (Exception unused) {
            }
        }
    }

    public void c() {
        if (!this.f282137a || this.f282146j == null) {
            return;
        }
        m2.j("MicroMsg.FaceFlashManagerRecorder", "resetRecord", null);
        if (this.f282137a && oz1.s.e().h()) {
            m2.j("MicroMsg.FaceFlashManagerRecorder", "releaseRecord", null);
            oz1.s.e().d();
        }
        b(this.f282146j);
    }

    public void d() {
        if (this.f282143g != null) {
            m2.j("MicroMsg.FaceFlashManagerRecorder", "sendRequestUploadVideo", null);
            oq4.l.A(this.f282143g);
            this.f282143g = null;
        }
    }

    public void e() {
        if (!this.f282137a || oz1.s.e().h()) {
            return;
        }
        m2.j("MicroMsg.FaceFlashManagerRecorder", b3.NAME, null);
        oz1.s.e().k();
        boolean z16 = x8.f182599a;
        this.f282139c = SystemClock.elapsedRealtime();
    }

    public void f(long j16) {
        if (this.f282137a && oz1.s.e().h()) {
            m2.j("MicroMsg.FaceFlashManagerRecorder", j3.NAME, null);
            synchronized (this) {
                this.f282138b = true;
            }
            oz1.s.e().l(new k(this, j16));
        }
    }
}

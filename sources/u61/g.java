package u61;

import android.content.Intent;
import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import org.json.JSONObject;
import p31.j0;
import p31.q0;
import p31.t0;

/* loaded from: classes6.dex */
public class g implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f370234a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f370235b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f370236c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f370237d;

    public g(h hVar, int i16, t0 t0Var, c0 c0Var) {
        this.f370237d = hVar;
        this.f370234a = i16;
        this.f370235b = t0Var;
        this.f370236c = c0Var;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        if (i16 != this.f370234a) {
            return false;
        }
        m2.j("MicroMsg.GameRecord.JsApiOpenVideoEditor", "hy: on result callback, result code: %d", Integer.valueOf(i17));
        t0 t0Var = this.f370235b;
        if (i17 == 0 || i17 == 3001) {
            m2.j("MicroMsg.GameRecord.JsApiOpenVideoEditor", "hy: user cancelled share!", null);
            t0Var.a(3, 803, "user cancelled", new JSONObject());
        } else if (i17 == -1 && intent != null && intent.hasExtra("key_req_result")) {
            SightCaptureResult sightCaptureResult = (SightCaptureResult) intent.getParcelableExtra("key_req_result");
            int intExtra = intent.getIntExtra("key_selected_item", 0);
            Boolean boolValueOf = Boolean.valueOf(sightCaptureResult.f140003d);
            Integer numValueOf = Integer.valueOf(intExtra);
            String str = sightCaptureResult.f140006g;
            String str2 = sightCaptureResult.f140007h;
            String str3 = sightCaptureResult.f140009m;
            m2.j("MicroMsg.GameRecord.JsApiOpenVideoEditor", "hy: is video: %b, video path %s, thumb path: %s, md5: %s, selectedItem: %d", boolValueOf, str, str2, str3, numValueOf);
            if (!sightCaptureResult.f140003d) {
                t0Var.a(3, 804, "not a video", new JSONObject());
            } else if (x8.K0(sightCaptureResult.f140008i) || x8.K0(str3)) {
                t0Var.a(1, 804, "edit failed", new JSONObject());
            } else {
                ((e50.i) ((f50.l) n0.c(f50.l.class))).getClass();
                Bitmap bitmapP = s63.d.p(str);
                if (bitmapP != null) {
                    try {
                        x.z0(bitmapP, 100, Bitmap.CompressFormat.JPEG, str2, true);
                    } catch (IOException e16) {
                        m2.n("MicroMsg.GameRecord.JsApiOpenVideoEditor", e16, "hy: exception when convert bitmap", new Object[0]);
                    }
                } else {
                    m2.j("MicroMsg.GameRecord.JsApiOpenVideoEditor", "hy: generated thumb path is null!", null);
                }
                q0 q0VarE = this.f370237d.E(this.f370236c);
                q0VarE.f324046a.postToWorker(new j0(q0VarE, str, new f(this, str, str2, intExtra)));
            }
        } else {
            t0Var.a(1, 804, "edit file failed", new JSONObject());
        }
        return true;
    }
}

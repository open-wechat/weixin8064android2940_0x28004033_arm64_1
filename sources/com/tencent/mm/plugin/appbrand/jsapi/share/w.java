package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class w implements o {

    /* renamed from: a */
    public String f78414a;

    /* renamed from: b */
    public String f78415b;

    /* renamed from: c */
    public String f78416c;

    /* renamed from: d */
    public String f78417d;

    /* renamed from: e */
    public String f78418e;

    /* renamed from: f */
    public String f78419f;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void a(q qVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject) {
        this.f78414a = jSONObject.optString("videoPath");
        String strOptString = jSONObject.optString("videoThumbPath");
        this.f78415b = jSONObject.optString("videoMD5");
        this.f78416c = jSONObject.optString("videoButtonText");
        this.f78417d = jSONObject.optString("playDesc");
        this.f78418e = j2.e(qVar.f78320b, this.f78414a, qVar.D);
        this.f78419f = j2.e(qVar.f78320b, strOptString, qVar.D);
        if (x8.K0(this.f78418e) || x8.K0(this.f78419f) || x8.K0(this.f78415b)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiShareAppMessageBase", "hy: try share video but video path or video thumbpath or md5 is null nil", null);
            throw new p("try share video but video path or video thumbpath is null nil");
        }
        qVar.I.put("is_video", Boolean.TRUE);
        qVar.I.put("footer_icon", qVar.f78321c.f258268f);
        qVar.I.put("footer_text", qVar.f78321c.f258266d);
        qVar.I.put("video_path", this.f78418e);
        qVar.I.put("video_thumb_path", this.f78419f);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void b(q qVar, SendAppMessageTask sendAppMessageTask, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        sendAppMessageTask.B = 4;
        sendAppMessageTask.U = true;
        sendAppMessageTask.f78168p1 = j2.b(this.f78418e);
        sendAppMessageTask.f78172r1 = j2.b(this.f78419f);
        sendAppMessageTask.f78170q1 = this.f78415b;
        sendAppMessageTask.f78174s1 = this.f78416c;
        sendAppMessageTask.f78176t1 = this.f78417d;
        sendAppMessageTask.f78171r = j2.b(this.f78419f);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void c(q qVar, boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void d(q qVar, Intent intent) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public boolean e(q qVar) {
        String str = qVar.C;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (!str.startsWith("delayLoadFile://")) {
            String str2 = this.f78418e;
            if (str2 == null) {
                str2 = "";
            }
            if (!str2.startsWith("delayLoadFile://")) {
                String str3 = this.f78419f;
                if (!(str3 != null ? str3 : "").startsWith("delayLoadFile://")) {
                    return false;
                }
            }
        }
        return true;
    }

    public String toString() {
        return "ShareTypeVideo{videoPath='" + this.f78414a + "', videoMD5='" + this.f78415b + "', videoButtonText='" + this.f78416c + "', videoPlayDesc='" + this.f78417d + "', videoPathInFileSystem='" + this.f78418e + "', videoThumbPathInFileSystem='" + this.f78419f + "'}";
    }
}

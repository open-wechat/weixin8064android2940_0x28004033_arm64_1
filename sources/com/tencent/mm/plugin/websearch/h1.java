package com.tencent.mm.plugin.websearch;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class h1 implements gw0.b {

    /* renamed from: a */
    public final /* synthetic */ m1 f171545a;

    public h1(m1 m1Var) {
        this.f171545a = m1Var;
    }

    @Override // gw0.b
    public void a(String[] strArr, List list) throws JSONException {
        kotlin.jvm.internal.o.f(Arrays.toString(strArr), "toString(...)");
        Objects.toString(list);
        boolean z16 = true;
        if (strArr != null) {
            if (!(strArr.length == 0)) {
                z16 = false;
            }
        }
        if (z16) {
            return;
        }
        String str = strArr[0];
        m1 m1Var = this.f171545a;
        if (str != null) {
            m1Var.getClass();
            try {
                if (!m1Var.f171570h.equals(str)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(MimeTypes.BASE_TYPE_TEXT, str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", "ondata");
                    jSONObject2.put("extinfo", jSONObject);
                    m1Var.ga(jSONObject2);
                    m1Var.f171570h = str;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.WebSearch.VoiceSearchService", "notifyStreamVoiceInputData, error: " + e16, null);
            }
        }
        m1Var.f171571i.removeMessages(101);
        m1Var.f171571i.sendEmptyMessageDelayed(101, 3000L);
    }

    @Override // gw0.b
    public void b(List list) {
        Objects.toString(list);
    }

    @Override // gw0.b
    public void d() {
    }

    @Override // gw0.b
    public void e(int i16) throws JSONException {
        m2.j("MicroMsg.WebSearch.VoiceSearchService", "onRecognizeFinish", null);
        m1 m1Var = this.f171545a;
        m1Var.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", "onend");
            m1Var.ga(jSONObject);
        } catch (Exception e16) {
            m2.e("MicroMsg.WebSearch.VoiceSearchService", "notifyStreamVoiceInputEnd, error: " + e16, null);
        }
        m1Var.aa();
    }

    @Override // gw0.b
    public void f(int i16, int i17, int i18, long j16) {
        m2.e("MicroMsg.WebSearch.VoiceSearchService", "onError, errType: " + i17 + ", errCode: " + i18 + ", localCode: " + i16 + ", voiceid: " + j16, null);
        this.f171545a.fa(f1.f171524h, "voice input errno: " + i17 + ", " + i18 + ", " + i16 + ", " + j16);
    }

    @Override // gw0.b
    public void g() {
        m2.j("MicroMsg.WebSearch.VoiceSearchService", "onRecordFin", null);
    }
}

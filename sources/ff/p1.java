package ff;

import android.os.Bundle;
import com.tencent.live2.jsplugin.pusher.V2TXLivePusherJSAdapter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class p1 {

    /* renamed from: f */
    public static w f228579f;

    /* renamed from: a */
    public final p f228580a;

    /* renamed from: b */
    public boolean f228581b;

    /* renamed from: c */
    public final x f228582c;

    /* renamed from: d */
    public boolean f228583d;

    /* renamed from: e */
    public boolean f228584e;

    static {
        int i16 = w.f228613a;
        f228579f = v.f228611b;
    }

    public p1(V2TXLivePusherJSAdapter livePusherJsAdapter) {
        kotlin.jvm.internal.o.g(livePusherJsAdapter, "livePusherJsAdapter");
        q1 q1Var = new q1(livePusherJsAdapter);
        this.f228581b = false;
        this.f228582c = f228579f.create();
        this.f228583d = false;
        this.f228584e = false;
        this.f228580a = q1Var;
    }

    public final void a(Bundle bundle, String str, q qVar) {
        if (bundle.containsKey(str)) {
            float f16 = 0.0f;
            float f17 = bundle.getFloat(str, 0.0f);
            if (f17 < 0.0f) {
                m2.j("TXLivePusherWeEffectJSAdapter", "applyFaceBeautyIfNeed, rate(%f) of %s is illegal", Float.valueOf(f17), str);
            } else {
                f16 = f17;
            }
            if (f16 > 1.0f) {
                m2.j("TXLivePusherWeEffectJSAdapter", "applyFaceBeautyIfNeed, rate(%f) of %s is illegal", Float.valueOf(f16), str);
                f16 = 1.0f;
            }
            b();
            this.f228582c.h(qVar, f16);
        }
    }

    public final void b() {
        if (this.f228583d) {
            return;
        }
        q1 q1Var = (q1) this.f228580a;
        q1Var.getClass();
        x videoProcessListener = this.f228582c;
        kotlin.jvm.internal.o.g(videoProcessListener, "videoProcessListener");
        q1Var.f228592a.setVideoProcessListener(videoProcessListener);
        this.f228583d = true;
    }

    public final void c(Bundle bundle, boolean z16) {
        if (z16 || bundle.keySet().size() != 0) {
            this.f228584e = bundle.getBoolean("customEffect", this.f228584e);
            if (f()) {
                m2.j("TXLivePusherWeEffectJSAdapter", "parseAndApplyParams, useCustomEffect", null);
                a(bundle, "skinWhiteness", q.SKIN_BRIGHT);
                a(bundle, "skinSmoothness", q.SKIN_SMOOTH);
                a(bundle, "faceThinness", q.FACE_THIN);
                a(bundle, "eyeBigness", q.EYE_BIGGER);
            }
        }
    }

    public final float d(JSONObject jSONObject, String str, float f16) {
        float fOptDouble = (float) jSONObject.optDouble(str, 1.0d);
        if (fOptDouble < 0.0f) {
            m2.j("TXLivePusherWeEffectJSAdapter", "parseRate, rate(%f) is illegal", Float.valueOf(fOptDouble));
            fOptDouble = 0.0f;
        }
        if (fOptDouble <= 1.0f) {
            return fOptDouble;
        }
        m2.j("TXLivePusherWeEffectJSAdapter", "parseRate, rate(%f)  is illegal", Float.valueOf(fOptDouble));
        return 1.0f;
    }

    public final s e(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("stickerType", null);
        if (x8.K0(strOptString)) {
            m2.s("TXLivePusherWeEffectJSAdapter", "parseStickerType, stickerTypeStr is empty", null);
            return null;
        }
        if (strOptString.equalsIgnoreCase("back")) {
            return s.STICKER_BACK;
        }
        if (strOptString.equalsIgnoreCase("front")) {
            return s.STICKER_FRONT;
        }
        if (strOptString.equalsIgnoreCase("2d")) {
            return s.STICKER_2D;
        }
        m2.s("TXLivePusherWeEffectJSAdapter", "parseStickerType, stickerTypeStr: ".concat(strOptString), null);
        return null;
    }

    public final boolean f() {
        return this.f228584e && this.f228582c.isEnabled();
    }
}

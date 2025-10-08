package jk4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f280681a;

    /* renamed from: b, reason: collision with root package name */
    public final String f280682b;

    /* renamed from: c, reason: collision with root package name */
    public final String f280683c;

    /* renamed from: d, reason: collision with root package name */
    public final int f280684d;

    /* renamed from: e, reason: collision with root package name */
    public final int f280685e;

    public c(JSONObject raw) {
        kotlin.jvm.internal.o.g(raw, "raw");
        this.f280681a = raw;
        this.f280682b = "";
        this.f280683c = "";
        String strOptString = raw.optString("hotword", "");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        this.f280682b = strOptString;
        String strOptString2 = raw.optString("mixerCommonContext", "");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        this.f280683c = strOptString2;
        this.f280684d = raw.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        this.f280685e = raw.optInt("businesstype", 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && kotlin.jvm.internal.o.b(this.f280681a, ((c) obj).f280681a);
    }

    public int hashCode() {
        return this.f280681a.hashCode();
    }

    public String toString() {
        return "FTSHistoryItem(raw=" + this.f280681a + ')';
    }
}

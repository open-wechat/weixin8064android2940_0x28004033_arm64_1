package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class r1 {

    /* renamed from: a */
    public final FinderObject f127586a;

    /* renamed from: b */
    public final int f127587b;

    /* renamed from: c */
    public final int f127588c;

    /* renamed from: d */
    public final boolean f127589d;

    /* renamed from: e */
    public final String f127590e;

    /* renamed from: f */
    public int f127591f;

    /* renamed from: g */
    public final long f127592g;

    /* renamed from: h */
    public long f127593h;

    /* renamed from: i */
    public long f127594i;

    /* renamed from: j */
    public long f127595j;

    /* renamed from: k */
    public int f127596k;

    public r1(FinderObject feed, int i16, int i17, boolean z16, String sessionId, int i18, long j16, long j17, long j18, long j19, int i19, kotlin.jvm.internal.i iVar) {
        long j26 = (i19 & 64) != 0 ? 0L : j16;
        long j27 = (i19 & 128) != 0 ? 0L : j17;
        long j28 = (i19 & 256) != 0 ? 0L : j18;
        long j29 = (i19 & 512) == 0 ? j19 : 0L;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        this.f127586a = feed;
        this.f127587b = i16;
        this.f127588c = i17;
        this.f127589d = z16;
        this.f127590e = sessionId;
        this.f127591f = i18;
        this.f127592g = j26;
        this.f127593h = j27;
        this.f127594i = j28;
        this.f127595j = j29;
    }

    public final JSONObject a() throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedId", ah0.v.t(this.f127586a.getId()));
        jSONObject.put("commentScene", String.valueOf(this.f127587b));
        jSONObject.put("tabType", String.valueOf(this.f127588c));
        jSONObject.put("fromPreload", String.valueOf(this.f127589d));
        jSONObject.put("sessionId", String.valueOf(this.f127590e));
        int i16 = this.f127591f;
        if (i16 == 0) {
            str = "None";
        } else if (i16 == 1) {
            str = "Dispatched";
        } else if (i16 == 2) {
            str = "Consumed";
        } else if (i16 == 3) {
            str = "Focused";
        } else if (i16 != 4) {
            str = "Unknown#" + i16;
        } else {
            str = "UnFocused";
        }
        jSONObject.put("status", str);
        jSONObject.put("dispatchTime", String.valueOf(this.f127592g));
        jSONObject.put("consumeTime", String.valueOf(this.f127593h));
        jSONObject.put("focusTime", String.valueOf(this.f127594i));
        jSONObject.put("unFocusTime", String.valueOf(this.f127595j));
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        return r1Var.f127586a.getId() == this.f127586a.getId() && r1Var.f127587b == this.f127587b && r1Var.f127588c == this.f127588c && kotlin.jvm.internal.o.b(r1Var.f127590e, this.f127590e) && r1Var.f127589d == this.f127589d;
    }

    public int hashCode() {
        return (((((((int) this.f127586a.getId()) * 31) + this.f127587b) * 31) + this.f127588c) * 31) + Boolean.hashCode(this.f127589d);
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder("[FeedDispatchInfo](feedId=");
        sb6.append(ah0.v.t(this.f127586a.getId()));
        sb6.append(", commentScene=");
        sb6.append(this.f127587b);
        sb6.append(", tabType=");
        sb6.append(this.f127588c);
        sb6.append(", fromPreload=");
        sb6.append(this.f127589d);
        sb6.append(", sessionId=");
        sb6.append(this.f127590e);
        sb6.append(", status=");
        int i16 = this.f127591f;
        if (i16 == 0) {
            str = "None";
        } else if (i16 == 1) {
            str = "Dispatched";
        } else if (i16 == 2) {
            str = "Consumed";
        } else if (i16 == 3) {
            str = "Focused";
        } else if (i16 != 4) {
            str = "Unknown#" + i16;
        } else {
            str = "UnFocused";
        }
        sb6.append(str);
        sb6.append(", dispatchTime=");
        sb6.append(this.f127592g);
        sb6.append(", consumeTime=");
        sb6.append(this.f127593h);
        sb6.append(", focusTime=");
        sb6.append(this.f127594i);
        sb6.append(", unfocusTime=");
        sb6.append(this.f127595j);
        return sb6.toString();
    }
}

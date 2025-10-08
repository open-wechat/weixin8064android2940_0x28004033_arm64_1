package com.tencent.mapsdk.internal;

import android.util.Log;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes11.dex */
public final class fx {

    /* renamed from: a, reason: collision with root package name */
    public static final int f30932a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static final int f30933b = 1;

    /* renamed from: c, reason: collision with root package name */
    public int f30934c;

    /* renamed from: d, reason: collision with root package name */
    public int f30935d;

    /* renamed from: e, reason: collision with root package name */
    public JSONArray f30936e;

    /* renamed from: f, reason: collision with root package name */
    public String[] f30937f;

    public fx() {
        this.f30937f = new String[0];
    }

    private int c() {
        return this.f30934c;
    }

    private int d() {
        return this.f30935d;
    }

    private JSONArray e() {
        return this.f30936e;
    }

    private String[] f() {
        return this.f30937f;
    }

    public final boolean a() {
        return this.f30934c == 1;
    }

    public final boolean b() {
        return this.f30935d == 1;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("IndoorAuth{mEnabled=");
        stringBuffer.append(this.f30934c);
        stringBuffer.append(", mType=");
        stringBuffer.append(this.f30935d);
        stringBuffer.append(", mBuildingJsonArray=");
        stringBuffer.append(this.f30936e);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    public fx(int i16, int i17, JSONArray jSONArray) {
        this.f30937f = new String[0];
        this.f30934c = i16;
        this.f30935d = i17;
        this.f30936e = jSONArray;
        if (jSONArray == null) {
            this.f30937f = null;
            return;
        }
        int length = jSONArray.length();
        this.f30937f = new String[length];
        for (int i18 = 0; i18 < length; i18++) {
            try {
                this.f30937f[i18] = this.f30936e.getString(i18);
            } catch (JSONException e16) {
                this.f30937f = null;
                LogUtil.d(Log.getStackTraceString(e16));
                return;
            }
        }
    }
}

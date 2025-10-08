package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import java.util.Arrays;

/* loaded from: classes11.dex */
public final class ej extends JsonComposer {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "layerid")
    public String f30719a;

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "type")
    public int f30720b;

    /* renamed from: c, reason: collision with root package name */
    @Json(name = "local_data_ver")
    public int f30721c;

    /* renamed from: d, reason: collision with root package name */
    @Json(name = "local_cfg_ver")
    public int f30722d;

    /* renamed from: e, reason: collision with root package name */
    @Json(ignore = true)
    public String f30723e;

    /* renamed from: f, reason: collision with root package name */
    @Json(name = "data_ver")
    private String f30724f;

    /* renamed from: g, reason: collision with root package name */
    @Json(name = "cfg_ver")
    private String f30725g;

    /* renamed from: h, reason: collision with root package name */
    @Json(name = "params")
    private String[] f30726h;

    /* renamed from: i, reason: collision with root package name */
    @Json(name = "url")
    private String f30727i;

    private void a(int i16) {
        if (i16 != this.f30721c) {
            this.f30723e = null;
        }
        this.f30721c = i16;
    }

    private String b() {
        return this.f30719a;
    }

    private String c() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f30721c);
        return sb6.toString();
    }

    private String d() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f30722d);
        return sb6.toString();
    }

    private boolean e() {
        String str = this.f30724f;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f30721c);
        if (!str.equals(sb6.toString())) {
            return true;
        }
        String str2 = this.f30725g;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(this.f30722d);
        return !str2.equals(sb7.toString());
    }

    private ef f() {
        return ef.a(this.f30720b);
    }

    public final String toString() {
        return "DataLayer{layerId='" + this.f30719a + "', layerType='" + this.f30720b + "', remoteDataVersion='" + this.f30724f + "', dataVersion=" + this.f30721c + ", remoteStyleVersion='" + this.f30725g + "', styleVersion=" + this.f30722d + ", params=" + Arrays.toString(this.f30726h) + ", dataUrl='" + this.f30727i + "', decodeDataUrl='" + this.f30723e + "'}";
    }

    private void b(int i16) {
        if (i16 != this.f30722d) {
            this.f30723e = null;
        }
        this.f30722d = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String a() {
        /*
            r8 = this;
            java.lang.String r0 = r8.f30724f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = r8.f30721c
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            boolean r0 = r0.equals(r1)
            r1 = 0
            if (r0 == 0) goto L30
            java.lang.String r0 = r8.f30725g
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r3 = r8.f30722d
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L2e
            goto L30
        L2e:
            r0 = r1
            goto L31
        L30:
            r0 = 1
        L31:
            if (r0 == 0) goto L56
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r2 = r8.f30722d
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r8.f30725g = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r2 = r8.f30721c
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r8.f30724f = r0
            r0 = 0
            r8.f30723e = r0
        L56:
            java.lang.String[] r0 = r8.f30726h
            if (r0 == 0) goto L99
            java.lang.String r0 = r8.f30723e
            if (r0 != 0) goto L99
            java.lang.String r0 = r8.f30727i
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L99
            java.lang.String r0 = r8.f30727i
            r8.f30723e = r0
            java.lang.String[] r0 = r8.f30726h
            int r2 = r0.length
        L6d:
            if (r1 >= r2) goto L99
            r3 = r0[r1]
            java.lang.Object r4 = r8.getFieldValueByJsonName(r3)     // Catch: java.lang.IllegalAccessException -> L96
            boolean r5 = r4 instanceof java.lang.String     // Catch: java.lang.IllegalAccessException -> L96
            if (r5 == 0) goto L96
            java.lang.String r5 = r8.f30723e     // Catch: java.lang.IllegalAccessException -> L96
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.IllegalAccessException -> L96
            java.lang.String r7 = "\\{"
            r6.<init>(r7)     // Catch: java.lang.IllegalAccessException -> L96
            r6.append(r3)     // Catch: java.lang.IllegalAccessException -> L96
            java.lang.String r3 = "\\}"
            r6.append(r3)     // Catch: java.lang.IllegalAccessException -> L96
            java.lang.String r3 = r6.toString()     // Catch: java.lang.IllegalAccessException -> L96
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.IllegalAccessException -> L96
            java.lang.String r3 = r5.replaceAll(r3, r4)     // Catch: java.lang.IllegalAccessException -> L96
            r8.f30723e = r3     // Catch: java.lang.IllegalAccessException -> L96
        L96:
            int r1 = r1 + 1
            goto L6d
        L99:
            java.lang.String r0 = r8.f30723e
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.ej.a():java.lang.String");
    }
}

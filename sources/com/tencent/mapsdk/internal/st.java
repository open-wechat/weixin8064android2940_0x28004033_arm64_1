package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;

/* loaded from: classes11.dex */
public final class st extends JsonComposer {

    /* renamed from: i */
    private static final String f32953i = "default";

    /* renamed from: k */
    private static final int f32954k = 0;

    /* renamed from: l */
    private static final int f32955l = 1;

    /* renamed from: e */
    @Json(name = "logo_night")
    public String f32960e;

    /* renamed from: f */
    @Json(ignore = true)
    public Bitmap f32961f;

    /* renamed from: g */
    @Json(ignore = true)
    public Bitmap f32962g;

    /* renamed from: h */
    public boolean f32963h;

    /* renamed from: a */
    @Json(name = "rule")
    public int f32956a = 0;

    /* renamed from: j */
    @Json(name = DownloadInfo.PRIORITY)
    private int f32964j = 0;

    /* renamed from: b */
    @Json(name = "frontier")
    public String f32957b = "default";

    /* renamed from: c */
    @Json(name = "logo_name")
    public String f32958c = "";

    /* renamed from: d */
    @Json(name = "logo")
    public String f32959d = "";

    private boolean b() {
        return this.f32963h;
    }

    private void c() {
        this.f32963h = true;
    }

    private void d() {
        this.f32956a = 1;
    }

    private String e() {
        return this.f32958c;
    }

    private String f() {
        return this.f32959d;
    }

    private String g() {
        return this.f32960e;
    }

    public final int a() {
        return (this.f32956a * 10) + this.f32964j;
    }

    private void b(String str) {
        this.f32958c = str;
    }

    private void c(String str) {
        this.f32959d = str;
    }

    private void d(String str) {
        this.f32960e = str;
    }

    public final boolean a(gb gbVar) {
        int i16 = this.f32956a;
        boolean zC = i16 != 0 ? i16 != 1 ? false : c(gbVar) : b(gbVar);
        return this.f32963h ? !zC : zC;
    }

    private void b(Bitmap bitmap) {
        this.f32962g = bitmap;
    }

    private boolean c(gb gbVar) {
        if ("default".equals(this.f32957b)) {
            return true;
        }
        if (gbVar == null) {
            return false;
        }
        sm.a();
        gc[] gcVarArrC = sm.c(this.f32957b);
        gc[] gcVarArr = gbVar.f30999b;
        if (gcVarArr == null || gcVarArrC == null) {
            return true;
        }
        return sm.a(gcVarArr, gcVarArrC);
    }

    private boolean b(gb gbVar) {
        if ("default".equals(this.f32957b)) {
            return true;
        }
        if (gbVar == null) {
            return false;
        }
        gc gcVar = gbVar.f30998a;
        sm.a();
        return sm.a(gcVar, sm.c(this.f32957b));
    }

    private void a(int i16) {
        this.f32964j = i16;
    }

    private void a(String str) {
        this.f32957b = str;
    }

    public final Bitmap a(boolean z16) {
        return z16 ? this.f32962g : this.f32961f;
    }

    private void a(Bitmap bitmap) {
        this.f32961f = bitmap;
    }
}

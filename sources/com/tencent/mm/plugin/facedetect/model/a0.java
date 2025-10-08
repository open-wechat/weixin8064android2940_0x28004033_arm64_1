package com.tencent.mm.plugin.facedetect.model;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    public int f94449a;

    /* renamed from: b, reason: collision with root package name */
    public long f94450b;

    /* renamed from: c, reason: collision with root package name */
    public long f94451c;

    /* renamed from: d, reason: collision with root package name */
    public String f94452d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f94453e;

    /* renamed from: f, reason: collision with root package name */
    public long f94454f;

    /* renamed from: g, reason: collision with root package name */
    public final String f94455g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f94456h;

    public a0(int i16, String str) {
        this.f94449a = i16;
        this.f94455g = str;
        if (i16 == 0) {
            this.f94450b = 30L;
            this.f94451c = 7000L;
            this.f94452d = a3.f181960a.getString(R.string.jin);
            this.f94453e = true;
            this.f94454f = 2500L;
            this.f94456h = false;
            return;
        }
        if (i16 == 1) {
            this.f94450b = 30L;
            this.f94451c = 7000L;
            this.f94452d = a3.f181960a.getString(R.string.c6v);
            this.f94453e = false;
            this.f94454f = -1L;
            this.f94456h = true;
            return;
        }
        if (i16 == 2) {
            this.f94450b = 30L;
            this.f94451c = 7000L;
            this.f94452d = a3.f181960a.getString(R.string.c6w);
            this.f94453e = false;
            this.f94454f = -1L;
            this.f94456h = true;
            return;
        }
        if (i16 == 3) {
            this.f94450b = 30L;
            this.f94451c = 7000L;
            this.f94452d = a3.f181960a.getString(R.string.c6u);
            this.f94453e = true;
            this.f94454f = -1L;
            this.f94456h = true;
            return;
        }
        if (i16 != 4) {
            m2.e("MicroMsg.FaceDetectProcessModel", "hy: unknown type", null);
            this.f94449a = 100;
            return;
        }
        this.f94450b = 30L;
        this.f94451c = 7000L;
        this.f94452d = a3.f181960a.getString(R.string.c6x);
        this.f94453e = true;
        this.f94454f = 1000L;
        this.f94456h = true;
    }

    public String toString() {
        return "FaceProcessItem{type=" + this.f94449a + ", frameTween=" + this.f94450b + ", hintTween=" + this.f94451c + ", hintStr='" + this.f94452d + "', isCheckFace=" + this.f94453e + ", minSuccTime=" + this.f94454f + ", actionData='" + this.f94455g + "'}";
    }
}

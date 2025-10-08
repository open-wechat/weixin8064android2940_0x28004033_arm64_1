package com.tencent.maas.camstudio;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class MJAIGCQueryResponse {

    /* renamed from: a, reason: collision with root package name */
    public final String f29347a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f29348b;

    /* renamed from: c, reason: collision with root package name */
    public final e f29349c;

    /* renamed from: d, reason: collision with root package name */
    public final ByteBuffer f29350d;

    /* renamed from: e, reason: collision with root package name */
    public final int f29351e;

    /* renamed from: f, reason: collision with root package name */
    public final List f29352f;

    public MJAIGCQueryResponse(String str) {
        this.f29347a = str;
        this.f29348b = false;
        this.f29349c = e.nMJAIGCResultCodeFailed;
        this.f29350d = null;
        this.f29351e = 0;
        this.f29352f = new ArrayList();
    }

    public List<MJAIGCResponseAsset> getAssets() {
        return this.f29352f;
    }

    public ByteBuffer getContextBuffer() {
        return this.f29350d;
    }

    public int getQueryIntervalMS() {
        return this.f29351e;
    }

    public int getResultCodeValue() {
        return this.f29349c.f29441d;
    }

    public String getTaskID() {
        return this.f29347a;
    }

    public boolean isFinished() {
        return this.f29348b;
    }

    public String toString() {
        return "MJAIGCQueryResponse{taskID='" + this.f29347a + "', isFinished=" + this.f29348b + ", resultCode=" + this.f29349c + ", contextBuffer=" + this.f29350d + ", queryIntervalMS=" + this.f29351e + ", assets=" + this.f29352f + '}';
    }

    public MJAIGCQueryResponse(String str, boolean z16, e eVar, ByteBuffer byteBuffer, int i16, List list) {
        this.f29347a = str;
        this.f29348b = z16;
        this.f29349c = eVar;
        this.f29350d = byteBuffer;
        this.f29351e = i16;
        this.f29352f = list;
    }
}

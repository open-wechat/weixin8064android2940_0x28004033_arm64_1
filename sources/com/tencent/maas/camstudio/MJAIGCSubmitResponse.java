package com.tencent.maas.camstudio;

import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public class MJAIGCSubmitResponse {

    /* renamed from: a, reason: collision with root package name */
    public final String f29367a;

    /* renamed from: b, reason: collision with root package name */
    public final e f29368b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29369c;

    /* renamed from: d, reason: collision with root package name */
    public final ByteBuffer f29370d;

    /* renamed from: e, reason: collision with root package name */
    public final int f29371e;

    public MJAIGCSubmitResponse(String str, e eVar, String str2, ByteBuffer byteBuffer, int i16) {
        this.f29367a = str;
        this.f29368b = eVar;
        this.f29369c = str2;
        this.f29370d = byteBuffer;
        this.f29371e = i16;
    }

    public ByteBuffer getContextBuffer() {
        return this.f29370d;
    }

    public int getQueryIntervalMS() {
        return this.f29371e;
    }

    public String getRequestID() {
        return this.f29367a;
    }

    public int getResultCodeValue() {
        return this.f29368b.f29441d;
    }

    public String getTaskID() {
        return this.f29369c;
    }
}

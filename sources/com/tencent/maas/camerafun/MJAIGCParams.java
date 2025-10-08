package com.tencent.maas.camerafun;

import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public class MJAIGCParams {

    /* renamed from: a, reason: collision with root package name */
    public final int f29314a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29315b;

    /* renamed from: c, reason: collision with root package name */
    public final ByteBuffer f29316c;

    public MJAIGCParams(int i16, String str) {
        this.f29314a = i16;
        this.f29315b = str;
        this.f29316c = null;
    }

    public ByteBuffer getAigcBuffer() {
        return this.f29316c;
    }

    public String getImageFilePath() {
        return this.f29315b;
    }

    public int getRequestID() {
        return this.f29314a;
    }

    public String toString() {
        return "MJAIGCParams{requestID='" + this.f29314a + "', imageFilePath=" + this.f29315b + '}';
    }

    public MJAIGCParams(int i16, String str, ByteBuffer byteBuffer) {
        this.f29314a = i16;
        this.f29315b = str;
        this.f29316c = byteBuffer;
    }
}

package com.tencent.mapsdk.internal;

import android.graphics.Rect;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes6.dex */
public final class lj {

    /* renamed from: a, reason: collision with root package name */
    public static final int f31743a = 1;

    /* renamed from: b, reason: collision with root package name */
    public static final int f31744b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f31745c = new Rect();

    /* renamed from: d, reason: collision with root package name */
    public int[] f31746d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f31747e;

    /* renamed from: f, reason: collision with root package name */
    public int[] f31748f;

    private static void a(int[] iArr, ByteBuffer byteBuffer) {
        int length = iArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            iArr[i16] = byteBuffer.getInt();
        }
    }

    private static void a(int i16) {
        if (i16 == 0 || (i16 & 1) != 0) {
            throw new RuntimeException("invalid nine-patch: ".concat(String.valueOf(i16)));
        }
    }

    private static lj a(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        if (byteBufferOrder.get() == 0) {
            return null;
        }
        lj ljVar = new lj();
        ljVar.f31746d = new int[byteBufferOrder.get()];
        ljVar.f31747e = new int[byteBufferOrder.get()];
        ljVar.f31748f = new int[byteBufferOrder.get()];
        a(ljVar.f31746d.length);
        a(ljVar.f31747e.length);
        byteBufferOrder.getInt();
        byteBufferOrder.getInt();
        ljVar.f31745c.left = byteBufferOrder.getInt();
        ljVar.f31745c.right = byteBufferOrder.getInt();
        ljVar.f31745c.top = byteBufferOrder.getInt();
        ljVar.f31745c.bottom = byteBufferOrder.getInt();
        byteBufferOrder.getInt();
        a(ljVar.f31746d, byteBufferOrder);
        a(ljVar.f31747e, byteBufferOrder);
        a(ljVar.f31748f, byteBufferOrder);
        return ljVar;
    }
}

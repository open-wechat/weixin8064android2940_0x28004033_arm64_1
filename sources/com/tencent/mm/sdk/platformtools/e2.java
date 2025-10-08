package com.tencent.mm.sdk.platformtools;

import com.tencent.mapsdk.internal.rv;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public class e2 {

    /* renamed from: a, reason: collision with root package name */
    public ByteBuffer f182040a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f182041b;

    public byte[] a() throws Exception {
        if (!this.f182041b) {
            throw new Exception("Buffer For Parse");
        }
        b(1);
        this.f182040a.put((byte) 125);
        int iPosition = this.f182040a.position();
        byte[] bArr = new byte[iPosition];
        System.arraycopy(this.f182040a.array(), 0, bArr, 0, iPosition);
        return bArr;
    }

    public final int b(int i16) {
        if (this.f182040a.limit() - this.f182040a.position() > i16) {
            return 0;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f182040a.limit() + 4096);
        byteBufferAllocate.put(this.f182040a.array(), 0, this.f182040a.position());
        this.f182040a = byteBufferAllocate;
        return 0;
    }

    public boolean c() {
        return this.f182040a.limit() - this.f182040a.position() <= 1;
    }

    public byte[] d() throws Exception {
        if (this.f182041b) {
            throw new Exception("Buffer For Build");
        }
        int i16 = this.f182040a.getShort();
        if (i16 > 1048576) {
            this.f182040a = null;
            throw new Exception("Buffer String Length Error");
        }
        if (i16 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i16];
        this.f182040a.get(bArr, 0, i16);
        return bArr;
    }

    public int e() throws Exception {
        if (this.f182041b) {
            throw new Exception("Buffer For Build");
        }
        return this.f182040a.getInt();
    }

    public long f() throws Exception {
        if (this.f182041b) {
            throw new Exception("Buffer For Build");
        }
        return this.f182040a.getLong();
    }

    public String g() throws Exception {
        if (this.f182041b) {
            throw new Exception("Buffer For Build");
        }
        int i16 = this.f182040a.getShort();
        if (i16 > 1048576) {
            this.f182040a = null;
            throw new Exception("Buffer String Length Error");
        }
        if (i16 == 0) {
            return "";
        }
        byte[] bArr = new byte[i16];
        this.f182040a.get(bArr, 0, i16);
        return new String(bArr, rv.f32703b);
    }

    public int h() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4096);
        this.f182040a = byteBufferAllocate;
        byteBufferAllocate.put((byte) 123);
        this.f182041b = true;
        return 0;
    }

    public int i(byte[] bArr) {
        if (((bArr == null || bArr.length == 0) ? '\uffff' : bArr[0] != 123 ? '\ufffe' : bArr[bArr.length + (-1)] != 125 ? '\ufffd' : (char) 0) != 0) {
            this.f182040a = null;
            return -1;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.f182040a = byteBufferWrap;
        byteBufferWrap.position(1);
        this.f182041b = false;
        return 0;
    }

    public int j(byte[] bArr) throws Exception {
        if (!this.f182041b) {
            throw new Exception("Buffer For Parse");
        }
        if (bArr == null) {
            bArr = null;
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        if (bArr.length > 1048576) {
            throw new Exception("Buffer String Length Error");
        }
        b(bArr.length + 2);
        this.f182040a.putShort((short) bArr.length);
        if (bArr.length > 0) {
            this.f182040a.put(bArr);
        }
        return 0;
    }

    public int k(int i16) throws Exception {
        if (!this.f182041b) {
            throw new Exception("Buffer For Parse");
        }
        b(4);
        this.f182040a.putInt(i16);
        return 0;
    }

    public int l(long j16) throws Exception {
        if (!this.f182041b) {
            throw new Exception("Buffer For Parse");
        }
        b(8);
        this.f182040a.putLong(j16);
        return 0;
    }

    public int m(String str) throws Exception {
        if (!this.f182041b) {
            throw new Exception("Buffer For Parse");
        }
        byte[] bytes = str != null ? str.getBytes() : null;
        if (bytes == null) {
            bytes = new byte[0];
        }
        if (bytes.length > 1048576) {
            throw new Exception("Buffer String Length Error");
        }
        b(bytes.length + 2);
        this.f182040a.putShort((short) bytes.length);
        if (bytes.length > 0) {
            this.f182040a.put(bytes);
        }
        return 0;
    }

    public void n(int i16) {
        ByteBuffer byteBuffer = this.f182040a;
        byteBuffer.position(i16 + byteBuffer.position());
    }

    public void o() throws Exception {
        if (this.f182041b) {
            throw new Exception("Buffer For Build");
        }
        short s16 = this.f182040a.getShort();
        if (s16 > 1048576) {
            this.f182040a = null;
            throw new Exception("Buffer String Length Error");
        }
        if (s16 == 0) {
            return;
        }
        ByteBuffer byteBuffer = this.f182040a;
        byteBuffer.position(byteBuffer.position() + s16);
    }
}

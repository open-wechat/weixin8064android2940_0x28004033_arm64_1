package com.tencent.mapsdk.internal;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class f extends e {

    /* renamed from: h, reason: collision with root package name */
    public static final int f30863h = 4;

    /* renamed from: i, reason: collision with root package name */
    static HashMap<String, byte[]> f30864i;

    /* renamed from: j, reason: collision with root package name */
    static HashMap<String, HashMap<String, byte[]>> f30865j;

    /* renamed from: g, reason: collision with root package name */
    protected h f30866g;

    /* renamed from: k, reason: collision with root package name */
    private int f30867k;

    /* renamed from: l, reason: collision with root package name */
    private int f30868l;

    public f() {
        h hVar = new h();
        this.f30866g = hVar;
        this.f30867k = 0;
        this.f30868l = 0;
        hVar.f31135a = (short) 2;
    }

    private int h() {
        return this.f30866g.f31135a;
    }

    private int i() {
        return this.f30867k;
    }

    private void j() {
        m mVar = new m(this.f30866g.f31141g);
        mVar.a(this.f30520c);
        if (f30864i == null) {
            HashMap<String, byte[]> map = new HashMap<>();
            f30864i = map;
            map.put("", new byte[0]);
        }
        ((e) this).f30662e = mVar.a((Map) f30864i, 0, false);
    }

    private void k() {
        m mVar = new m(this.f30866g.f31141g);
        mVar.a(this.f30520c);
        if (f30865j == null) {
            f30865j = new HashMap<>();
            HashMap<String, byte[]> map = new HashMap<>();
            map.put("", new byte[0]);
            f30865j.put("", map);
        }
        this.f30518a = mVar.a((Map) f30865j, 0, false);
        this.f30519b = new HashMap<>();
    }

    private String l() {
        return this.f30866g.f31139e;
    }

    private String m() {
        return this.f30866g.f31140f;
    }

    private int n() {
        return this.f30866g.f31138d;
    }

    private f o() {
        f fVar = new f();
        h hVar = this.f30866g;
        fVar.f30866g.f31138d = hVar.f31138d;
        fVar.c(hVar.f31139e);
        fVar.d(this.f30866g.f31140f);
        fVar.a(this.f30520c);
        fVar.f30866g.f31135a = this.f30866g.f31135a;
        return fVar;
    }

    private byte[] p() throws UnsupportedEncodingException {
        n nVar = new n(0);
        nVar.a(this.f30520c);
        nVar.a((Map) this.f30518a, 0);
        byte[] bArrA = q.a(nVar.f31922a);
        n nVar2 = new n(0);
        nVar2.a(this.f30520c);
        nVar2.a(this.f30866g.f31135a, 1);
        nVar2.a(this.f30866g.f31136b, 2);
        nVar2.a(this.f30866g.f31138d, 3);
        nVar2.a(this.f30866g.f31137c, 4);
        nVar2.a(this.f30868l, 5);
        nVar2.a(bArrA, 6);
        nVar2.a((Map) this.f30866g.f31144j, 7);
        return q.a(nVar2.f31922a);
    }

    private int q() {
        return this.f30868l;
    }

    @Override // com.tencent.mapsdk.internal.e, com.tencent.mapsdk.internal.c
    public final <T> void a(String str, T t16) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, UnsupportedEncodingException {
        if (str.startsWith(".")) {
            throw new IllegalArgumentException("put name can not startwith . , now is ".concat(str));
        }
        super.a(str, (String) t16);
    }

    @Override // com.tencent.mapsdk.internal.e
    public final void b(byte[] bArr) {
        if (bArr.length < 4) {
            throw new IllegalArgumentException("decode package must include size head");
        }
        try {
            m mVar = new m(bArr, (byte) 0);
            mVar.a(this.f30520c);
            this.f30866g.readFrom(mVar);
            j();
        } catch (Exception e16) {
            throw new RuntimeException(e16);
        }
    }

    @Override // com.tencent.mapsdk.internal.e
    public final void c(byte[] bArr) {
        if (bArr.length < 4) {
            throw new IllegalArgumentException("decode package must include size head");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 0, 4);
        byteBufferAllocate.put(bArr2).flip();
        this.f30867k = byteBufferAllocate.getInt();
        try {
            m mVar = new m(bArr, (byte) 0);
            mVar.a(this.f30520c);
            this.f30866g.readFrom(mVar);
            k();
        } catch (Exception e16) {
            throw new RuntimeException(e16);
        }
    }

    public final void d(String str) {
        this.f30866g.f31140f = str;
    }

    @Override // com.tencent.mapsdk.internal.e, com.tencent.mapsdk.internal.c
    public final byte[] f() throws UnsupportedEncodingException {
        h hVar = this.f30866g;
        if (hVar.f31135a == 2) {
            String str = hVar.f31139e;
            if (str == null || str.equals("")) {
                throw new IllegalArgumentException("servantName can not is null");
            }
            String str2 = this.f30866g.f31140f;
            if (str2 == null || str2.equals("")) {
                throw new IllegalArgumentException("funcName can not is null");
            }
        } else {
            if (hVar.f31139e == null) {
                hVar.f31139e = "";
            }
            if (hVar.f31140f == null) {
                hVar.f31140f = "";
            }
        }
        n nVar = new n(0);
        nVar.a(this.f30520c);
        short s16 = this.f30866g.f31135a;
        if (s16 == 2 || s16 == 1) {
            nVar.a((Map) this.f30518a, 0);
        } else {
            nVar.a((Map) ((e) this).f30662e, 0);
        }
        this.f30866g.f31141g = q.a(nVar.f31922a);
        n nVar2 = new n(0);
        nVar2.a(this.f30520c);
        this.f30866g.writeTo(nVar2);
        byte[] bArrA = q.a(nVar2.f31922a);
        int length = bArrA.length + 4;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length).put(bArrA).flip();
        return byteBufferAllocate.array();
    }

    @Override // com.tencent.mapsdk.internal.e
    public final void g() {
        super.g();
        this.f30866g.f31135a = (short) 3;
    }

    @Override // com.tencent.mapsdk.internal.e, com.tencent.mapsdk.internal.c
    public final void a(byte[] bArr) {
        if (bArr.length >= 4) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, 0, bArr2, 0, 4);
            byteBufferAllocate.put(bArr2).flip();
            this.f30867k = byteBufferAllocate.getInt();
            try {
                m mVar = new m(bArr, (byte) 0);
                mVar.a(this.f30520c);
                this.f30866g.readFrom(mVar);
                if (this.f30866g.f31135a == 3) {
                    j();
                    return;
                } else {
                    ((e) this).f30662e = null;
                    k();
                    return;
                }
            } catch (Exception e16) {
                throw new RuntimeException(e16);
            }
        }
        throw new IllegalArgumentException("decode package must include size head");
    }

    private f(boolean z16) {
        h hVar = new h();
        this.f30866g = hVar;
        this.f30867k = 0;
        this.f30868l = 0;
        if (z16) {
            g();
        } else {
            hVar.f31135a = (short) 2;
        }
    }

    private void b(int i16) {
        this.f30868l = i16;
    }

    public final void c(String str) {
        this.f30866g.f31139e = str;
    }

    private void a(int i16) {
        this.f30866g.f31138d = i16;
    }

    private void a(n nVar) throws UnsupportedEncodingException {
        this.f30866g.writeTo(nVar);
    }

    private void a(m mVar) {
        this.f30866g.readFrom(mVar);
    }

    private void a(StringBuilder sb6, int i16) {
        this.f30866g.display(sb6, i16);
    }
}

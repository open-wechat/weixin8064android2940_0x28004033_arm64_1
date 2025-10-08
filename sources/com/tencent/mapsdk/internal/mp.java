package com.tencent.mapsdk.internal;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.Hashtable;
import java.util.Iterator;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes8.dex */
public final class mp {

    /* renamed from: a, reason: collision with root package name */
    public static final int f31874a = 0;

    /* renamed from: b, reason: collision with root package name */
    private int f31875b = 100;

    /* renamed from: c, reason: collision with root package name */
    private a<String> f31876c = new a<>();

    /* renamed from: d, reason: collision with root package name */
    private Hashtable<String, Integer> f31877d = new Hashtable<>();

    /* renamed from: e, reason: collision with root package name */
    private IntBuffer f31878e;

    public mp() {
        b();
    }

    private synchronized void a(String str, int i16) {
        if (this.f31877d.size() == this.f31875b) {
            b();
            if (this.f31878e == null) {
                return;
            }
            a<String> aVar = this.f31876c;
            int i17 = aVar.f31882d;
            int i18 = aVar.f31881c;
            Object obj = null;
            if (!(i17 == i18)) {
                int i19 = i18 % aVar.f31879a;
                Object[] objArr = aVar.f31880b;
                Object obj2 = objArr[i19];
                objArr[i19] = null;
                aVar.f31881c = i19 + 1;
                obj = obj2;
            }
            Integer numRemove = this.f31877d.remove((String) obj);
            if (this.f31878e.position() < this.f31875b) {
                this.f31878e.put(numRemove.intValue());
            }
        }
        a<String> aVar2 = this.f31876c;
        int i26 = aVar2.f31882d;
        int i27 = aVar2.f31879a;
        if (!((i26 + 1) % i27 == aVar2.f31881c)) {
            int i28 = i26 % i27;
            Object[] objArr2 = aVar2.f31880b;
            aVar2.f31882d = i28 + 1;
            objArr2[i28] = str;
        }
        this.f31877d.put(str, Integer.valueOf(i16));
    }

    private synchronized void b() {
        if (this.f31878e == null) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f31875b * 4);
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
            this.f31878e = byteBufferAllocateDirect.asIntBuffer();
        }
    }

    public static class a<E> {

        /* renamed from: a, reason: collision with root package name */
        int f31879a = 100;

        /* renamed from: b, reason: collision with root package name */
        Object[] f31880b = new Object[100];

        /* renamed from: d, reason: collision with root package name */
        int f31882d = 0;

        /* renamed from: c, reason: collision with root package name */
        int f31881c = 0;

        private void b() {
            this.f31882d = 0;
            this.f31881c = 0;
        }

        private E c() {
            int i16 = this.f31882d;
            int i17 = this.f31881c;
            if (i16 == i17) {
                return null;
            }
            int i18 = i17 % this.f31879a;
            Object[] objArr = this.f31880b;
            E e16 = (E) objArr[i18];
            objArr[i18] = null;
            this.f31881c = i18 + 1;
            return e16;
        }

        private boolean d() {
            return (this.f31882d + 1) % this.f31879a == this.f31881c;
        }

        private boolean e() {
            return this.f31882d == this.f31881c;
        }

        public final void a() {
            b();
            int i16 = 0;
            while (true) {
                Object[] objArr = this.f31880b;
                if (i16 >= objArr.length) {
                    return;
                }
                objArr[i16] = null;
                i16++;
            }
        }

        private boolean a(E e16) {
            int i16 = this.f31882d;
            int i17 = this.f31879a;
            if ((i16 + 1) % i17 == this.f31881c) {
                return false;
            }
            int i18 = i16 % i17;
            Object[] objArr = this.f31880b;
            this.f31882d = i18 + 1;
            objArr[i18] = e16;
            return true;
        }
    }

    private synchronized void b(GL10 gl10) {
        IntBuffer intBuffer = this.f31878e;
        if (intBuffer == null) {
            return;
        }
        int iPosition = intBuffer.position();
        if (iPosition > 0) {
            this.f31878e.rewind();
            gl10.glDeleteTextures(iPosition, this.f31878e);
            this.f31878e.clear();
        }
    }

    private synchronized int a(String str) {
        Integer num = this.f31877d.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public final synchronized void a() {
        this.f31877d.clear();
        this.f31876c.a();
        IntBuffer intBuffer = this.f31878e;
        if (intBuffer != null) {
            intBuffer.clear();
        }
    }

    public final synchronized void a(GL10 gl10) {
        if (this.f31878e != null) {
            Iterator<String> it = this.f31877d.keySet().iterator();
            while (it.hasNext()) {
                this.f31878e.put(this.f31877d.get(it.next()).intValue());
            }
            b(gl10);
        }
        this.f31877d.clear();
        this.f31876c.a();
    }
}

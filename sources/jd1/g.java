package jd1;

import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes8.dex */
public class g implements e {

    /* renamed from: s */
    public static final /* synthetic */ int f279332s = 0;

    /* renamed from: d */
    public final BlockingQueue f279333d;

    /* renamed from: g */
    public final h f279336g;

    /* renamed from: h */
    public ld1.b f279337h;

    /* renamed from: i */
    public final d f279338i;

    /* renamed from: e */
    public volatile boolean f279334e = false;

    /* renamed from: f */
    public c f279335f = c.NOT_YET_CONNECTED;

    /* renamed from: m */
    public nd1.d f279339m = null;

    /* renamed from: n */
    public ByteBuffer f279340n = ByteBuffer.allocate(0);

    /* renamed from: o */
    public od1.a f279341o = null;

    /* renamed from: p */
    public String f279342p = null;

    /* renamed from: q */
    public Integer f279343q = null;

    /* renamed from: r */
    public Boolean f279344r = null;

    static {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new ld1.e());
        arrayList.add(new ld1.d());
        arrayList.add(new ld1.f());
    }

    public g(h hVar, ld1.b bVar) {
        this.f279337h = null;
        if (hVar == null || (bVar == null && this.f279338i == d.SERVER)) {
            throw new IllegalArgumentException("parameters must not be null");
        }
        this.f279333d = new LinkedBlockingQueue();
        new LinkedBlockingQueue();
        this.f279336g = hVar;
        this.f279338i = d.CLIENT;
        if (bVar != null) {
            this.f279337h = bVar.c();
        }
    }

    public final void a(int i16, String str, boolean z16) {
        c cVar = this.f279335f;
        c cVar2 = c.CLOSING;
        if (cVar == cVar2 || cVar == c.CLOSED) {
            return;
        }
        if (cVar == c.OPEN) {
            if (i16 == 1006) {
                this.f279335f = cVar2;
                f(i16, str, false);
                return;
            }
            this.f279337h.getClass();
            h hVar = this.f279336g;
            try {
                if (!z16) {
                    try {
                        hVar.getClass();
                    } catch (RuntimeException e16) {
                        m2.e("MicroMsg.AppBrandNetWork.WebSocketImpl", "close: " + e16.toString(), null);
                        ((kd1.c) hVar).l(e16);
                    }
                }
                h(new nd1.b(i16, str));
            } catch (md1.b e17) {
                m2.e("MicroMsg.AppBrandNetWork.WebSocketImpl", "close: " + e17.toString(), null);
                ((kd1.c) hVar).l(e17);
                f(1006, "generated frame is invalid", false);
            }
            f(i16, str, z16);
        } else if (i16 == -3) {
            f(-3, str, true);
        } else {
            f(-1, str, false);
        }
        if (i16 == 1002) {
            f(i16, str, z16);
        }
        this.f279335f = cVar2;
        this.f279340n = null;
    }

    public synchronized void b(int i16, String str, boolean z16) {
        if (this.f279335f == c.CLOSED) {
            return;
        }
        try {
            ((kd1.c) this.f279336g).q(this, i16, str, z16);
        } catch (RuntimeException e16) {
            ((kd1.c) this.f279336g).l(e16);
        }
        ld1.b bVar = this.f279337h;
        if (bVar != null) {
            ((ld1.d) bVar).f297543b = null;
        }
        this.f279341o = null;
        this.f279335f = c.CLOSED;
        ((LinkedBlockingQueue) this.f279333d).clear();
    }

    public void c(ByteBuffer byteBuffer) throws md1.b {
        ByteBuffer byteBuffer2;
        boolean z16;
        d dVar;
        d dVar2;
        ld1.a aVar;
        h hVar;
        c cVar = this.f279335f;
        c cVar2 = c.NOT_YET_CONNECTED;
        c cVar3 = c.OPEN;
        if (cVar != cVar2) {
            if (cVar == cVar3) {
                d(byteBuffer);
                return;
            }
            return;
        }
        if (this.f279340n.capacity() == 0) {
            byteBuffer2 = byteBuffer;
        } else {
            if (this.f279340n.remaining() < byteBuffer.remaining()) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f279340n.capacity() + byteBuffer.remaining());
                this.f279340n.flip();
                byteBufferAllocate.put(this.f279340n);
                this.f279340n = byteBufferAllocate;
            }
            this.f279340n.put(byteBuffer);
            this.f279340n.flip();
            byteBuffer2 = this.f279340n;
        }
        byteBuffer2.mark();
        try {
            try {
                dVar = this.f279338i;
                dVar2 = d.SERVER;
                aVar = ld1.a.MATCHED;
                hVar = this.f279336g;
            } catch (md1.d e16) {
                m2.e("MicroMsg.AppBrandNetWork.WebSocketImpl", "decodeHandshake: " + e16.toString(), null);
                a(e16.f303932d, e16.getMessage(), false);
            }
        } catch (md1.a e17) {
            m2.e("MicroMsg.AppBrandNetWork.WebSocketImpl", "decodeHandshake: " + e17.toString(), null);
            if (this.f279340n.capacity() == 0) {
                byteBuffer2.reset();
                int iCapacity = e17.f303931d;
                if (iCapacity == 0) {
                    iCapacity = byteBuffer2.capacity() + 16;
                }
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(iCapacity);
                this.f279340n = byteBufferAllocate2;
                byteBufferAllocate2.put(byteBuffer);
            } else {
                ByteBuffer byteBuffer3 = this.f279340n;
                byteBuffer3.position(byteBuffer3.limit());
                ByteBuffer byteBuffer4 = this.f279340n;
                byteBuffer4.limit(byteBuffer4.capacity());
            }
        }
        if (dVar == dVar2) {
            ld1.b bVar = this.f279337h;
            bVar.getClass();
            od1.e eVarG = bVar.g(byteBuffer2);
            if (eVarG instanceof od1.a) {
                od1.a aVar2 = (od1.a) eVarG;
                if (this.f279337h.b(aVar2) == aVar) {
                    this.f279335f = cVar3;
                    try {
                        kd1.c cVar4 = (kd1.c) hVar;
                        cVar4.f288433p.countDown();
                        cVar4.p((od1.g) aVar2);
                    } catch (RuntimeException e18) {
                        ((kd1.c) hVar).l(e18);
                    }
                    z16 = true;
                } else {
                    a(1002, "the handshake did finaly not match", false);
                }
            } else {
                f(1002, "wrong http function", false);
            }
            z16 = false;
        } else {
            if (dVar == d.CLIENT) {
                ld1.b bVar2 = this.f279337h;
                bVar2.f297541a = dVar;
                od1.e eVarG2 = bVar2.g(byteBuffer2);
                if (eVarG2 instanceof od1.g) {
                    od1.g gVar = (od1.g) eVarG2;
                    if (this.f279337h.a(this.f279341o, gVar) == aVar) {
                        try {
                            hVar.getClass();
                            this.f279335f = cVar3;
                            try {
                                kd1.c cVar5 = (kd1.c) hVar;
                                cVar5.f288433p.countDown();
                                cVar5.p(gVar);
                            } catch (RuntimeException e19) {
                                ((kd1.c) hVar).l(e19);
                            }
                            z16 = true;
                        } catch (RuntimeException e26) {
                            m2.e("MicroMsg.AppBrandNetWork.WebSocketImpl", "decodeHandshake: " + e26.toString(), null);
                            ((kd1.c) hVar).l(e26);
                            f(-1, e26.getMessage(), false);
                        } catch (md1.b e27) {
                            m2.e("MicroMsg.AppBrandNetWork.WebSocketImpl", "decodeHandshake: " + e27.toString(), null);
                            f(e27.f303932d, e27.getMessage(), false);
                        }
                    } else {
                        a(1002, "draft refuses handshake " + ((int) ((od1.d) gVar).f317963b) + " " + ((od1.d) gVar).f317964c, false);
                    }
                } else {
                    f(1002, "wrong http function", false);
                }
            }
            z16 = false;
        }
        if (z16) {
            c cVar6 = this.f279335f;
            if (cVar6 == c.CLOSING) {
                return;
            }
            if (cVar6 == c.CLOSED) {
                return;
            }
            if (byteBuffer.hasRemaining()) {
                d(byteBuffer);
            } else if (this.f279340n.hasRemaining()) {
                d(this.f279340n);
            }
        }
    }

    public final void d(ByteBuffer byteBuffer) throws md1.b {
        int i16;
        String str;
        h hVar = this.f279336g;
        try {
            for (nd1.e eVar : this.f279337h.f(byteBuffer)) {
                nd1.d dVar = ((nd1.f) eVar).f310106b;
                boolean z16 = ((nd1.f) eVar).f310105a;
                if (dVar == nd1.d.CLOSING) {
                    if (eVar instanceof nd1.a) {
                        nd1.a aVar = (nd1.a) eVar;
                        i16 = ((nd1.b) aVar).f310095e;
                        str = ((nd1.b) aVar).f310096f;
                    } else {
                        i16 = 1005;
                        str = "";
                    }
                    if (this.f279335f == c.CLOSING) {
                        b(i16, str, true);
                    } else {
                        this.f279337h.getClass();
                        a(i16, str, true);
                    }
                } else {
                    nd1.d dVar2 = nd1.d.PING;
                    nd1.d dVar3 = nd1.d.PONG;
                    if (dVar == dVar2) {
                        ((f) hVar).getClass();
                        nd1.f fVar = new nd1.f(eVar);
                        fVar.f310106b = dVar3;
                        h(fVar);
                    } else if (dVar == dVar3) {
                        hVar.getClass();
                    } else {
                        nd1.d dVar4 = nd1.d.CONTINUOUS;
                        if (!z16 || dVar == dVar4) {
                            if (dVar != dVar4) {
                                if (this.f279339m != null) {
                                    throw new md1.b(1002, "Previous continuous frame sequence not completed.");
                                }
                                this.f279339m = dVar;
                            } else if (z16) {
                                if (this.f279339m == null) {
                                    throw new md1.b(1002, "Continuous frame sequence was not started.");
                                }
                                this.f279339m = null;
                            } else if (this.f279339m == null) {
                                throw new md1.b(1002, "Continuous frame sequence was not started.");
                            }
                            try {
                                ((kd1.c) hVar).m(eVar);
                            } catch (RuntimeException e16) {
                                ((kd1.c) hVar).l(e16);
                            }
                        } else {
                            if (this.f279339m != null) {
                                throw new md1.b(1002, "Continuous frame sequence not completed.");
                            }
                            if (dVar == nd1.d.TEXT) {
                                try {
                                    ((kd1.c) hVar).n(pd1.c.a(eVar.a()));
                                } catch (RuntimeException e17) {
                                    ((kd1.c) hVar).l(e17);
                                }
                            } else {
                                if (dVar != nd1.d.BINARY) {
                                    throw new md1.b(1002, "non control or continious frame expected");
                                }
                                try {
                                    ((kd1.c) hVar).o(eVar.a());
                                } catch (RuntimeException e18) {
                                    ((kd1.c) hVar).l(e18);
                                }
                            }
                        }
                    }
                }
            }
        } catch (md1.b e19) {
            m2.e("MicroMsg.AppBrandNetWork.WebSocketImpl", "decodeFrames: " + e19.toString(), null);
            ((kd1.c) hVar).l(e19);
            a(e19.f303932d, e19.getMessage(), false);
        }
    }

    public void e() {
        if (this.f279335f == c.NOT_YET_CONNECTED) {
            b(-1, "", true);
        } else {
            if (this.f279334e) {
                b(this.f279343q.intValue(), this.f279342p, this.f279344r.booleanValue());
                return;
            }
            this.f279337h.getClass();
            this.f279337h.getClass();
            b(1006, "", true);
        }
    }

    public synchronized void f(int i16, String str, boolean z16) {
        if (this.f279334e) {
            return;
        }
        this.f279343q = Integer.valueOf(i16);
        this.f279342p = str;
        this.f279344r = Boolean.valueOf(z16);
        this.f279334e = true;
        this.f279336g.getClass();
        try {
            this.f279336g.getClass();
        } catch (RuntimeException e16) {
            ((kd1.c) this.f279336g).l(e16);
        }
        ld1.b bVar = this.f279337h;
        if (bVar != null) {
            ((ld1.d) bVar).f297543b = null;
        }
        this.f279341o = null;
    }

    public final void g(Collection collection) {
        if (!(this.f279335f == c.OPEN)) {
            throw new md1.e();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            h((nd1.e) it.next());
        }
    }

    public void h(nd1.e eVar) {
        byte b16;
        ByteBuffer byteBuffer;
        ld1.d dVar = (ld1.d) this.f279337h;
        dVar.getClass();
        ByteBuffer byteBufferA = eVar.a();
        int i16 = 0;
        boolean z16 = dVar.f297541a == d.CLIENT;
        int i17 = byteBufferA.remaining() <= 125 ? 1 : byteBufferA.remaining() <= 65535 ? 2 : 8;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((i17 > 1 ? i17 + 1 : i17) + 1 + (z16 ? 4 : 0) + byteBufferA.remaining());
        nd1.f fVar = (nd1.f) eVar;
        nd1.d dVar2 = fVar.f310106b;
        if (dVar2 == nd1.d.CONTINUOUS) {
            b16 = 0;
        } else if (dVar2 == nd1.d.TEXT) {
            b16 = 1;
        } else if (dVar2 == nd1.d.BINARY) {
            b16 = 2;
        } else if (dVar2 == nd1.d.CLOSING) {
            b16 = 8;
        } else if (dVar2 == nd1.d.PING) {
            b16 = 9;
        } else if (dVar2 == nd1.d.PONG) {
            b16 = 10;
        } else {
            m2.e("MicroMsg.AppBrandNetWork.Draft_10", "Don't know how to handle force close" + dVar2.toString(), null);
            b16 = 8;
        }
        byteBufferAllocate.put((byte) (((byte) (fVar.f310105a ? -128 : 0)) | b16));
        long jRemaining = byteBufferA.remaining();
        byte[] bArr = new byte[i17];
        int i18 = (i17 * 8) - 8;
        int i19 = 0;
        while (i19 < i17) {
            bArr[i19] = (byte) (jRemaining >>> (i18 - (i19 * 8)));
            i19++;
            byteBufferAllocate = byteBufferAllocate;
        }
        ByteBuffer byteBuffer2 = byteBufferAllocate;
        if (i17 == 1) {
            byteBuffer = byteBuffer2;
            byteBuffer.put((byte) (bArr[0] | (z16 ? (byte) -128 : (byte) 0)));
        } else {
            byteBuffer = byteBuffer2;
            if (i17 == 2) {
                byteBuffer.put((byte) ((z16 ? -128 : 0) | 126));
                byteBuffer.put(bArr);
            } else if (i17 == 8) {
                byteBuffer.put((byte) ((z16 ? -128 : 0) | 127));
                byteBuffer.put(bArr);
            } else {
                m2.e("MicroMsg.AppBrandNetWork.Draft_10", "Size representation not supported/specified", null);
            }
        }
        if (z16) {
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
            byteBufferAllocate2.putInt(dVar.f297544c.nextInt());
            byteBuffer.put(byteBufferAllocate2.array());
            while (byteBufferA.hasRemaining()) {
                byteBuffer.put((byte) (byteBufferA.get() ^ byteBufferAllocate2.get(i16 % 4)));
                i16++;
            }
        } else {
            byteBuffer.put(byteBufferA);
        }
        byteBuffer.flip();
        this.f279333d.add(byteBuffer);
        this.f279336g.getClass();
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        return super.toString();
    }
}

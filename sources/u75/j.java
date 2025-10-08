package u75;

import android.util.SparseArray;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public final class j implements Closeable {

    /* renamed from: d */
    public final t0 f371005d;

    /* renamed from: e */
    public final y75.c f371006e;

    /* renamed from: f */
    public final kotlinx.coroutines.x0 f371007f;

    /* renamed from: g */
    public final e85.h f371008g;

    /* renamed from: h */
    public final di5.q f371009h;

    /* renamed from: i */
    public final kotlinx.coroutines.x0 f371010i;

    /* renamed from: m */
    public final SparseArray f371011m;

    /* renamed from: n */
    public final SparseArray f371012n;

    /* renamed from: o */
    public final ConcurrentHashMap f371013o;

    public j(t0 hwCodecManager, y75.c engineOp, kotlinx.coroutines.x0 glScope, e85.h handlerDispatcher, di5.q decodeTextureInfoGetter) {
        kotlin.jvm.internal.o.g(hwCodecManager, "hwCodecManager");
        kotlin.jvm.internal.o.g(engineOp, "engineOp");
        kotlin.jvm.internal.o.g(glScope, "glScope");
        kotlin.jvm.internal.o.g(handlerDispatcher, "handlerDispatcher");
        kotlin.jvm.internal.o.g(decodeTextureInfoGetter, "decodeTextureInfoGetter");
        this.f371005d = hwCodecManager;
        this.f371006e = engineOp;
        this.f371007f = glScope;
        this.f371008g = handlerDispatcher;
        this.f371009h = decodeTextureInfoGetter;
        this.f371010i = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(handlerDispatcher));
        this.f371011m = new SparseArray();
        this.f371012n = new SparseArray();
        this.f371013o = new ConcurrentHashMap();
    }

    public final void a(short s16, int i16) {
        n85.c.f309425a.w("MicroMsg.ILinkVoIP.DecoderManager", "closeCodec() called with: targetCodec = " + ((int) s16) + ", codecFlag = " + i16, new Object[0]);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(6);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN).clear();
        byteBufferAllocateDirect.putShort((short) i16).putShort(s16).putShort((short) 0);
        int iCapacity = byteBufferAllocateDirect.capacity();
        y75.c cVar = this.f371006e;
        cVar.getClass();
        cVar.f432804c.C(39, byteBufferAllocateDirect, iCapacity);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(y75.a r18, a85.k r19) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.j.b(y75.a, a85.k):void");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        SparseArray sparseArray = this.f371011m;
        int size = sparseArray.size();
        if (size > 0) {
            int i16 = 0;
            while (true) {
                int i17 = i16 + 1;
                sparseArray.keyAt(i16);
                ((c) sparseArray.valueAt(i16)).a();
                if (i17 >= size) {
                    break;
                } else {
                    i16 = i17;
                }
            }
        }
        sparseArray.clear();
    }
}

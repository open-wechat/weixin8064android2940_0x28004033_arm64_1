package vl5;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes14.dex */
public final class a0 implements bm5.h0 {

    /* renamed from: d, reason: collision with root package name */
    public final bm5.m f384414d;

    /* renamed from: e, reason: collision with root package name */
    public int f384415e;

    /* renamed from: f, reason: collision with root package name */
    public byte f384416f;

    /* renamed from: g, reason: collision with root package name */
    public int f384417g;

    /* renamed from: h, reason: collision with root package name */
    public int f384418h;

    /* renamed from: i, reason: collision with root package name */
    public short f384419i;

    public a0(bm5.m mVar) {
        this.f384414d = mVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // bm5.h0
    public long f0(bm5.k kVar, long j16) throws IOException {
        int i16;
        int i17;
        do {
            int i18 = this.f384418h;
            bm5.m mVar = this.f384414d;
            if (i18 != 0) {
                long jF0 = mVar.f0(kVar, Math.min(j16, i18));
                if (jF0 == -1) {
                    return -1L;
                }
                this.f384418h = (int) (this.f384418h - jF0);
                return jF0;
            }
            mVar.skip(this.f384419i);
            this.f384419i = (short) 0;
            if ((this.f384416f & 4) != 0) {
                return -1L;
            }
            i16 = this.f384417g;
            int i19 = ((mVar.readByte() & 255) << 16) | ((mVar.readByte() & 255) << 8) | (mVar.readByte() & 255);
            this.f384418h = i19;
            this.f384415e = i19;
            byte b16 = (byte) (mVar.readByte() & 255);
            this.f384416f = (byte) (mVar.readByte() & 255);
            Logger logger = c0.f384437h;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(g.a(true, this.f384417g, this.f384415e, b16, this.f384416f));
            }
            i17 = mVar.readInt() & Integer.MAX_VALUE;
            this.f384417g = i17;
            if (b16 != 9) {
                g.b("%s != TYPE_CONTINUATION", Byte.valueOf(b16));
                throw null;
            }
        } while (i17 == i16);
        g.b("TYPE_CONTINUATION streamId changed", new Object[0]);
        throw null;
    }

    @Override // bm5.h0
    public bm5.j0 h() {
        return this.f384414d.h();
    }
}

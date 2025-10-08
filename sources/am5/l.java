package am5;

import bm5.f0;
import bm5.j0;
import java.io.IOException;

/* loaded from: classes14.dex */
public final class l implements f0 {

    /* renamed from: d */
    public int f4575d;

    /* renamed from: e */
    public long f4576e;

    /* renamed from: f */
    public boolean f4577f;

    /* renamed from: g */
    public boolean f4578g;

    /* renamed from: h */
    public final /* synthetic */ m f4579h;

    public l(m mVar) {
        this.f4579h = mVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0025  */
    @Override // bm5.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C1(bm5.k r8, long r9) throws java.io.IOException {
        /*
            r7 = this;
            boolean r0 = r7.f4578g
            if (r0 != 0) goto L41
            am5.m r0 = r7.f4579h
            bm5.k r1 = r0.f4585f
            r1.C1(r8, r9)
            boolean r8 = r7.f4577f
            r9 = 0
            if (r8 == 0) goto L25
            long r1 = r7.f4576e
            r3 = -1
            int r8 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r8 == 0) goto L25
            bm5.k r8 = r0.f4585f
            long r3 = r8.f17066e
            r5 = 8192(0x2000, double:4.0474E-320)
            long r1 = r1 - r5
            int r8 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r8 <= 0) goto L25
            r8 = 1
            goto L26
        L25:
            r8 = r9
        L26:
            bm5.k r10 = r0.f4585f
            long r2 = r10.a()
            r0 = 0
            int r10 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r10 <= 0) goto L40
            if (r8 != 0) goto L40
            am5.m r0 = r7.f4579h
            int r1 = r7.f4575d
            boolean r4 = r7.f4577f
            r5 = 0
            r0.b(r1, r2, r4, r5)
            r7.f4577f = r9
        L40:
            return
        L41:
            java.io.IOException r8 = new java.io.IOException
            java.lang.String r9 = "closed"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: am5.l.C1(bm5.k, long):void");
    }

    @Override // bm5.f0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f4578g) {
            throw new IOException("closed");
        }
        m mVar = this.f4579h;
        mVar.b(this.f4575d, mVar.f4585f.f17066e, this.f4577f, true);
        this.f4578g = true;
        this.f4579h.f4587h = false;
    }

    @Override // bm5.f0, java.io.Flushable
    public void flush() throws IOException {
        if (this.f4578g) {
            throw new IOException("closed");
        }
        m mVar = this.f4579h;
        mVar.b(this.f4575d, mVar.f4585f.f17066e, this.f4577f, false);
        this.f4577f = false;
    }

    @Override // bm5.f0
    public j0 h() {
        return this.f4579h.f4582c.h();
    }
}

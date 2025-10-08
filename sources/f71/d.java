package f71;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes8.dex */
public class d implements g71.f {

    /* renamed from: a */
    public final b f226164a;

    /* renamed from: b */
    public final long f226165b;

    /* renamed from: c */
    public r6 f226166c;

    /* renamed from: d */
    public g71.i f226167d;

    /* renamed from: e */
    public BufferedOutputStream f226168e;

    /* renamed from: f */
    public OutputStream f226169f;

    /* renamed from: g */
    public long f226170g;

    /* renamed from: h */
    public long f226171h;

    /* renamed from: i */
    public long f226172i = -1;

    /* renamed from: j */
    public h71.b f226173j = h71.b.f259553c;

    /* renamed from: k */
    public String f226174k = "";

    public d(b bVar, long j16) {
        this.f226164a = bVar;
        this.f226165b = j16;
    }

    public void a() throws c {
        try {
            b();
            j71.g.p(4, c(), "close outputStream, " + String.format("total cached %d bytes", Long.valueOf(this.f226171h)), null);
        } catch (IOException e16) {
            throw new c(e16);
        }
    }

    public final void b() throws IOException {
        BufferedOutputStream bufferedOutputStream = this.f226168e;
        if (bufferedOutputStream == null) {
            j71.g.p(4, c(), "finish cache, outputStream is null", null);
            return;
        }
        try {
            bufferedOutputStream.flush();
            try {
                this.f226168e.close();
            } catch (IOException unused) {
            }
            b bVar = this.f226164a;
            r6 r6Var = this.f226166c;
            m mVar = (m) bVar;
            synchronized (mVar) {
                i iVarB = i.b(r6Var);
                j71.a.a(iVarB != null);
                j71.a.a(mVar.f226214d.containsKey(iVarB.f226198d));
                if (r6Var.m()) {
                    if (r6Var.z() == 0) {
                        r6Var.l();
                    } else {
                        mVar.b(iVarB);
                        mVar.notifyAll();
                    }
                }
            }
            j71.g.p(4, c(), "finish cache " + this.f226166c.o() + "  fileSize=" + this.f226166c.z(), null);
            this.f226169f = null;
            this.f226168e = null;
            this.f226166c = null;
        } catch (Throwable th6) {
            try {
                this.f226168e.close();
            } catch (IOException unused2) {
            }
            this.f226166c.l();
            j71.g.p(6, c(), "close outputStream failed: " + this.f226166c.o(), null);
            this.f226169f = null;
            this.f226168e = null;
            this.f226166c = null;
            throw th6;
        }
    }

    public String c() {
        return this.f226174k + "CacheDataSink";
    }

    public void d() {
        r6 r6VarC;
        b bVar = this.f226164a;
        g71.i iVar = this.f226167d;
        String str = iVar.f236485e;
        long j16 = iVar.f236482b;
        long j17 = this.f226171h;
        long j18 = j16 + j17;
        long j19 = this.f226172i;
        h71.b bVar2 = this.f226173j;
        long jMin = Math.min(iVar.f236484d - j17, this.f226165b);
        m mVar = (m) bVar;
        synchronized (mVar) {
            j71.a.a(mVar.f226214d.containsKey(str));
            if (!mVar.f226212b.m()) {
                mVar.g();
                mVar.f226212b.H();
            }
            ((k) mVar.f226213c).a(mVar, jMin);
            r6VarC = i.c(mVar.f226212b, str, j18, j19, bVar2, System.currentTimeMillis());
        }
        this.f226166c = r6VarC;
        j71.g.p(4, c(), "start cache " + this.f226166c.o(), null);
        this.f226169f = w6.I(this.f226166c);
        this.f226168e = new BufferedOutputStream(this.f226169f);
        this.f226170g = 0L;
    }

    public void e(byte[] bArr, int i16, int i17) throws IOException {
        int i18 = 0;
        while (i18 < i17) {
            try {
                long j16 = this.f226170g;
                long j17 = this.f226165b;
                if (j16 == j17) {
                    b();
                    d();
                }
                int iMin = (int) Math.min(i17 - i18, j17 - this.f226170g);
                this.f226168e.write(bArr, i16 + i18, iMin);
                i18 += iMin;
                long j18 = iMin;
                this.f226170g += j18;
                this.f226171h += j18;
            } catch (IOException e16) {
                throw new c(e16);
            }
        }
    }
}

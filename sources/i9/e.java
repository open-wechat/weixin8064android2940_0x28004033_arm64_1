package i9;

import j9.d0;
import j9.t;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes8.dex */
public final class e implements h9.i {

    /* renamed from: a, reason: collision with root package name */
    public final c f268401a;

    /* renamed from: b, reason: collision with root package name */
    public final long f268402b;

    /* renamed from: c, reason: collision with root package name */
    public final int f268403c;

    /* renamed from: d, reason: collision with root package name */
    public h9.n f268404d;

    /* renamed from: e, reason: collision with root package name */
    public File f268405e;

    /* renamed from: f, reason: collision with root package name */
    public OutputStream f268406f;

    /* renamed from: g, reason: collision with root package name */
    public FileOutputStream f268407g;

    /* renamed from: h, reason: collision with root package name */
    public long f268408h;

    /* renamed from: i, reason: collision with root package name */
    public long f268409i;

    /* renamed from: j, reason: collision with root package name */
    public t f268410j;

    public e(c cVar, long j16, int i16) {
        cVar.getClass();
        this.f268401a = cVar;
        this.f268402b = j16;
        this.f268403c = i16;
    }

    public final void a() throws IOException {
        OutputStream outputStream = this.f268406f;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            this.f268407g.getFD().sync();
            d0.e(this.f268406f);
            this.f268406f = null;
            File file = this.f268405e;
            this.f268405e = null;
            this.f268401a.j(file);
        } catch (Throwable th6) {
            d0.e(this.f268406f);
            this.f268406f = null;
            File file2 = this.f268405e;
            this.f268405e = null;
            file2.delete();
            throw th6;
        }
    }

    public final void b() {
        long j16 = this.f268404d.f259994e;
        long jMin = this.f268402b;
        if (j16 != -1) {
            jMin = Math.min(j16 - this.f268409i, jMin);
        }
        c cVar = this.f268401a;
        h9.n nVar = this.f268404d;
        this.f268405e = cVar.e(nVar.f259995f, nVar.f259992c + this.f268409i, jMin);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f268405e);
        this.f268407g = fileOutputStream;
        int i16 = this.f268403c;
        if (i16 > 0) {
            t tVar = this.f268410j;
            if (tVar == null) {
                this.f268410j = new t(this.f268407g, i16);
            } else {
                tVar.a(fileOutputStream);
            }
            this.f268406f = this.f268410j;
        } else {
            this.f268406f = fileOutputStream;
        }
        this.f268408h = 0L;
    }
}

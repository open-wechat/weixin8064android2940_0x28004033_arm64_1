package fi;

import com.tencent.mapsdk.internal.rv;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* loaded from: classes14.dex */
public class l extends j {

    /* renamed from: b, reason: collision with root package name */
    public final OutputStream f229432b;

    /* renamed from: c, reason: collision with root package name */
    public int f229433c;

    /* renamed from: d, reason: collision with root package name */
    public final ByteArrayOutputStream f229434d;

    public l(OutputStream outputStream) {
        super(null);
        this.f229433c = 0;
        this.f229434d = new ByteArrayOutputStream();
        this.f229432b = outputStream;
    }

    @Override // fi.j
    public void a() {
        try {
            this.f229432b.flush();
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.j
    public void b(String str, int i16, long j16) {
        OutputStream outputStream = this.f229432b;
        try {
            if (i16 <= 0 || i16 >= 1073741823) {
                throw new IOException("bad idSize: " + i16);
            }
            this.f229433c = i16;
            outputStream.write(str.getBytes(Charset.forName(rv.f32703b)));
            outputStream.write(0);
            hi.a.i(outputStream, i16);
            hi.a.j(outputStream, j16);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.j
    public h c(int i16, int i17, long j16) {
        try {
            return new k(this, i16, i17, j16);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.j
    public void d(int i16, gi.b bVar, int i17, gi.b bVar2, int i18, long j16) {
        OutputStream outputStream = this.f229432b;
        try {
            outputStream.write(2);
            hi.a.i(outputStream, i18);
            hi.a.i(outputStream, (int) j16);
            hi.a.i(outputStream, i16);
            outputStream.write(bVar.f247231a);
            hi.a.i(outputStream, i17);
            outputStream.write(bVar2.f247231a);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.j
    public void e(gi.b bVar, gi.b bVar2, gi.b bVar3, gi.b bVar4, int i16, int i17, int i18, long j16) {
        OutputStream outputStream = this.f229432b;
        try {
            outputStream.write(4);
            hi.a.i(outputStream, i18);
            hi.a.i(outputStream, (int) j16);
            outputStream.write(bVar.f247231a);
            outputStream.write(bVar2.f247231a);
            outputStream.write(bVar3.f247231a);
            outputStream.write(bVar4.f247231a);
            hi.a.i(outputStream, i16);
            hi.a.i(outputStream, i17);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.j
    public void f(int i16, int i17, gi.b[] bVarArr, int i18, long j16) {
        OutputStream outputStream = this.f229432b;
        try {
            outputStream.write(5);
            hi.a.i(outputStream, i18);
            hi.a.i(outputStream, (int) j16);
            hi.a.i(outputStream, i16);
            hi.a.i(outputStream, i17);
            hi.a.i(outputStream, bVarArr.length);
            for (gi.b bVar : bVarArr) {
                outputStream.write(bVar.f247231a);
            }
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.j
    public void g(gi.b bVar, String str, int i16, long j16) {
        OutputStream outputStream = this.f229432b;
        try {
            outputStream.write(1);
            hi.a.i(outputStream, i16);
            hi.a.i(outputStream, (int) j16);
            outputStream.write(bVar.f247231a);
            outputStream.write(str.getBytes(Charset.forName(rv.f32703b)), 0, str.length());
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.j
    public void h(int i16, int i17, long j16, byte[] bArr) {
        OutputStream outputStream = this.f229432b;
        try {
            outputStream.write(i16);
            hi.a.i(outputStream, i17);
            int i18 = (int) j16;
            hi.a.i(outputStream, i18);
            outputStream.write(bArr, 0, i18);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }
}

package tj0;

import java.io.Closeable;
import java.io.InputStream;

/* loaded from: classes10.dex */
public final class f implements Closeable {

    /* renamed from: d */
    public InputStream f364949d = null;

    /* renamed from: e */
    public byte[] f364950e = null;

    /* renamed from: f */
    public i f364951f;

    /* renamed from: g */
    public final h f364952g;

    /* renamed from: h */
    public final Object f364953h;

    public f(i iVar, h hVar, Object obj) {
        this.f364951f = iVar;
        this.f364952g = hVar;
        this.f364953h = obj;
    }

    public static f c(String str, Object obj) {
        a aVar = new a(str);
        return new f(aVar, aVar, obj);
    }

    public byte[] a() {
        byte[] bArr = this.f364950e;
        if (bArr != null) {
            return bArr;
        }
        h hVar = this.f364952g;
        if (hVar == null) {
            return null;
        }
        byte[] bArrA = hVar.a();
        this.f364950e = bArrA;
        return bArrA;
    }

    public InputStream b() {
        InputStream inputStream = this.f364949d;
        if (inputStream != null) {
            return inputStream;
        }
        i iVar = this.f364951f;
        if (iVar == null) {
            return null;
        }
        InputStream inputStreamB = iVar.b();
        this.f364949d = inputStreamB;
        return inputStreamB;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        i iVar = this.f364951f;
        if (iVar != null) {
            iVar.close();
            this.f364951f = null;
        }
        h hVar = this.f364952g;
        if (hVar != null) {
            hVar.close();
        }
    }
}

package mh1;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes11.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Uri f304947d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Uri f304948e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kh1.d f304949f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Uri uri, Uri uri2, kh1.d dVar) {
        super(0);
        this.f304947d = uri;
        this.f304948e = uri2;
        this.f304949f = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        kh1.f fVar;
        Object[] objArr;
        InputStream inputStream;
        InputStream inputStream2;
        Uri uri = this.f304948e;
        Uri uri2 = this.f304947d;
        try {
            i iVar = i.f304950a;
            InputStream inputStreamC = iVar.c(uri2);
            if (inputStreamC != null) {
                kh1.d dVar = this.f304949f;
                try {
                    OutputStream outputStreamD = iVar.d(uri);
                    if (outputStreamD != null) {
                        inputStream2 = inputStreamC;
                        try {
                            try {
                                i.a(iVar, inputStreamC, outputStreamD, dVar, 0, 8, null);
                                kh1.f fVar2 = kh1.f.f289465e;
                                ai5.b.a(outputStreamD, null);
                                ai5.b.a(inputStream2, null);
                                return fVar2;
                            } finally {
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            Throwable th7 = th;
                            try {
                                throw th7;
                            } catch (Throwable th8) {
                                ai5.b.a(inputStream2, th7);
                                throw th8;
                            }
                        }
                    } else {
                        objArr = null;
                        inputStream = inputStreamC;
                        ai5.b.a(inputStream, null);
                    }
                } catch (Throwable th9) {
                    th = th9;
                    inputStream2 = inputStreamC;
                }
            } else {
                objArr = null;
                inputStream = inputStreamC;
            }
            m2.e("SAFUtils", "inputStream = " + inputStream + ", outputStream = null", objArr);
            fVar = kh1.f.f289469i;
        } catch (FileNotFoundException e16) {
            m2.n("SAFUtils", e16, "Fail to copy(e.msg=" + e16.getMessage() + "). srcUri=" + uri2 + ", destUri=" + uri, new Object[0]);
            fVar = kh1.f.f289467g;
        } catch (Exception e17) {
            m2.n("SAFUtils", e17, "Fail to copy(e.msg=" + e17.getMessage() + "). srcUri=" + uri2 + ", destUri=" + uri, new Object[0]);
            fVar = kh1.f.f289466f;
        }
        return fVar;
    }
}

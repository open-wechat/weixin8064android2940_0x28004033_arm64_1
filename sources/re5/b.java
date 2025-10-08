package re5;

import java.io.ByteArrayOutputStream;

/* loaded from: classes15.dex */
public class b implements je5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ByteArrayOutputStream f344674a;

    public b(f fVar, ByteArrayOutputStream byteArrayOutputStream) {
        this.f344674a = byteArrayOutputStream;
    }

    @Override // je5.b
    public void e(int i16) {
        this.f344674a.write(i16);
    }
}

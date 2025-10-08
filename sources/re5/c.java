package re5;

import java.io.ByteArrayOutputStream;

/* loaded from: classes15.dex */
public class c implements je5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ByteArrayOutputStream f344675a;

    public c(f fVar, ByteArrayOutputStream byteArrayOutputStream) {
        this.f344675a = byteArrayOutputStream;
    }

    @Override // je5.b
    public void e(int i16) {
        this.f344675a.write(i16);
    }
}

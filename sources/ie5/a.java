package ie5;

import java.io.ByteArrayOutputStream;

/* loaded from: classes15.dex */
public class a implements je5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ByteArrayOutputStream f269615a;

    public a(b bVar, ByteArrayOutputStream byteArrayOutputStream) {
        this.f269615a = byteArrayOutputStream;
    }

    @Override // je5.b
    public void e(int i16) {
        this.f269615a.write(i16);
    }
}

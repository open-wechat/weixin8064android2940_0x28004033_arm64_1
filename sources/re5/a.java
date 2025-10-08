package re5;

import java.io.ByteArrayInputStream;

/* loaded from: classes15.dex */
public class a implements je5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ByteArrayInputStream f344673a;

    public a(f fVar, ByteArrayInputStream byteArrayInputStream) {
        this.f344673a = byteArrayInputStream;
    }

    @Override // je5.a
    public byte readByte() {
        return (byte) (this.f344673a.read() & 255);
    }
}

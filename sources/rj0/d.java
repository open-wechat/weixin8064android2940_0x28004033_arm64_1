package rj0;

import android.system.ErrnoException;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public class d extends i {

    /* renamed from: b, reason: collision with root package name */
    public final h f346455b;

    public d(byte[] bArr, String str, h hVar) {
        super(bArr);
        this.f346455b = hVar;
    }

    @Override // rj0.i
    public tj0.f a() {
        return this.f346455b.a(this.f346460a);
    }

    @Override // rj0.i
    public void b(OutputStream stream) throws IOException {
        byte[] data = (byte[]) this.f346460a;
        o.g(data, "data");
        o.g(stream, "stream");
        try {
            stream.write(data);
        } catch (ErrnoException e16) {
            m2.n("MicroMsg.Loader.DiskFunction", e16, "", new Object[0]);
        }
    }
}

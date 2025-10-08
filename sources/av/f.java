package av;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.OutputStream;

/* loaded from: classes4.dex */
public final class f implements com.tencent.mm.sdk.platformtools.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f9411a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f9412b;

    public f(kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2) {
        this.f9411a = h0Var;
        this.f9412b = h0Var2;
    }

    @Override // com.tencent.mm.sdk.platformtools.w
    public final void a(OutputStream outputStream) {
        try {
            try {
                byte[] bArr = new byte[8192];
                Closeable closeable = (Closeable) this.f9412b.f292782d;
                try {
                    ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) closeable;
                    while (true) {
                        int i16 = byteArrayInputStream.read(bArr);
                        if (i16 == -1) {
                            ai5.b.a(closeable, null);
                            outputStream.flush();
                            ai5.b.a(outputStream, null);
                            return;
                        }
                        outputStream.write(bArr, 0, i16);
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.BizPicWaterMarkService", "Error while writing to output stream: " + e16.getMessage(), null);
            kotlin.jvm.internal.h0 h0Var = this.f9411a;
            if (w6.k((String) h0Var.f292782d)) {
                w6.h((String) h0Var.f292782d);
            }
        }
    }
}

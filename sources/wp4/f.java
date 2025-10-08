package wp4;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes4.dex */
public class f implements w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f394263a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap.CompressFormat f394264b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f394265c;

    public f(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i16) {
        this.f394263a = bitmap;
        this.f394264b = compressFormat;
        this.f394265c = i16;
    }

    @Override // com.tencent.mm.sdk.platformtools.w
    public void a(OutputStream outputStream) throws IOException {
        try {
            try {
                this.f394263a.compress(this.f394264b, this.f394265c, outputStream);
                outputStream.flush();
                try {
                    outputStream.close();
                } catch (IOException e16) {
                    m2.n("MicroMsg.VideoUtil", e16, "", new Object[0]);
                }
            } catch (Throwable th6) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (IOException e17) {
                        m2.n("MicroMsg.VideoUtil", e17, "", new Object[0]);
                    }
                }
                throw th6;
            }
        } catch (Exception e18) {
            m2.n("MicroMsg.VideoUtil", e18, "", new Object[0]);
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e19) {
                    m2.n("MicroMsg.VideoUtil", e19, "", new Object[0]);
                }
            }
        }
    }
}

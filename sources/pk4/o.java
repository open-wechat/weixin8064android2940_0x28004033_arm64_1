package pk4;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public final class o implements com.tencent.mm.sdk.platformtools.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f328050a;

    public o(Bitmap bitmap) {
        this.f328050a = bitmap;
    }

    @Override // com.tencent.mm.sdk.platformtools.w
    public final void a(OutputStream outputStream) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f328050a.compress(Bitmap.CompressFormat.JPEG, 100, outputStream);
            ai5.b.a(outputStream, null);
        } finally {
        }
    }
}

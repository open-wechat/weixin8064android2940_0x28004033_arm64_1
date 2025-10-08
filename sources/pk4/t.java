package pk4;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public final class t implements com.tencent.mm.sdk.platformtools.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f328066a;

    public t(Bitmap bitmap) {
        this.f328066a = bitmap;
    }

    @Override // com.tencent.mm.sdk.platformtools.w
    public void a(OutputStream os5) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(os5, "os");
        try {
            this.f328066a.compress(Bitmap.CompressFormat.PNG, 100, os5);
            ai5.b.a(os5, null);
        } finally {
        }
    }
}

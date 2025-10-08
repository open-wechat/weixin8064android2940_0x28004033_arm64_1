package k83;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.R;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class h3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f287421d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f287422e;

    public h3(Bitmap bitmap, Context context) {
        this.f287421d = bitmap;
        this.f287422e = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        String strA = mt4.c.a("jpg");
        boolean zZ0 = com.tencent.mm.sdk.platformtools.x.z0(this.f287421d, 100, Bitmap.CompressFormat.JPEG, strA, true);
        Context context = this.f287422e;
        if (!zZ0) {
            co.a.makeText(context, context.getString(R.string.i87), 1).show();
        } else if (zZ0) {
            mt4.c.g(strA, context);
            co.a.makeText(context, context.getString(R.string.i8b, mt4.c.d()), 1).show();
        }
    }
}

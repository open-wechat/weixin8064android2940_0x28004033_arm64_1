package k83;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.R;
import java.io.IOException;

/* loaded from: classes13.dex */
public final class l3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f287495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f287496e;

    public l3(Bitmap bitmap, Context context) {
        this.f287495d = bitmap;
        this.f287496e = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        String strA = mt4.c.a("jpg");
        boolean zZ0 = com.tencent.mm.sdk.platformtools.x.z0(this.f287495d, 100, Bitmap.CompressFormat.JPEG, strA, true);
        Context context = this.f287496e;
        if (!zZ0) {
            co.a.makeText(context, context.getString(R.string.i87), 1).show();
            return;
        }
        if (zZ0) {
            mt4.c.g(strA, context);
            com.tencent.mm.plugin.multitalk.model.z zVar = com.tencent.mm.plugin.multitalk.model.e3.sa().C;
            if (zVar != null) {
                zVar.B5(strA);
            }
        }
    }
}

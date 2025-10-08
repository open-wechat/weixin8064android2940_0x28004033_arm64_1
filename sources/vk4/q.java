package vk4;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.Locale;
import xb0.f4;
import yb0.l3;

/* loaded from: classes6.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Bitmap f384082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f384083e;

    public q(s sVar, Bitmap bitmap) {
        this.f384083e = sVar;
        this.f384082d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        Locale locale = Locale.US;
        Object[] objArr = new Object[3];
        s sVar = this.f384083e;
        sVar.getClass();
        if (s.f384086f == null) {
            StringBuilder sb6 = new StringBuilder();
            ((f4) ((l3) bv4.n0.c(l3.class))).getClass();
            sb6.append(q7.b("webview_temp") + "/");
            sb6.append("common/");
            String string = sb6.toString();
            s.f384086f = string;
            w6.v(string);
        }
        objArr[0] = s.f384086f;
        objArr[1] = Long.valueOf(System.currentTimeMillis());
        Bitmap bitmap = this.f384082d;
        objArr[2] = Integer.valueOf(bitmap.hashCode());
        sVar.f384089c = String.format(locale, "%s%s_%08x", objArr);
        try {
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, sVar.f384089c, true);
        } catch (IOException e16) {
            m2.e("MicroMsg.ViewCaptureHelper", "saveBitmapToImage failed, " + e16.getMessage(), null);
            sVar.f384089c = null;
        }
        m2.j("MicroMsg.ViewCaptureHelper", "bitmap recycle %s", bitmap.toString());
        bitmap.recycle();
        sVar.f384087a.sendEmptyMessage(2);
    }
}

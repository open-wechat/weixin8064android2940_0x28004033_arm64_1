package vr0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import java.io.IOException;
import wr0.p;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f385620a = new j();

    public final String a(String str, Bitmap bitmap, p pVar) throws IOException {
        String strC = kk3.h.f290933a.c(pVar.toString(), String.valueOf(System.currentTimeMillis()));
        boolean zZ0 = x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, strC, true);
        m2.j("MicroMsg.AITemplateSizeUtils", "path:" + str + " makeImageValid result:" + zZ0 + " tempPath:" + strC, null);
        return zZ0 ? strC : str;
    }
}

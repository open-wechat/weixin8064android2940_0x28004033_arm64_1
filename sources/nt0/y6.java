package nt0;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes13.dex */
public class y6 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ d7 f314550a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(d7 d7Var, Looper looper) {
        super(looper);
        this.f314550a = d7Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        d7 d7Var = this.f314550a;
        try {
            if (d7Var.f314171e != null) {
                c7 c7Var = (c7) message.obj;
                int i16 = message.arg2;
                boolean z16 = c7Var.f314150c;
                String str = c7Var.f314149b;
                if (z16 && com.tencent.mm.modelimage.o2.g()) {
                    String str2 = c7Var.f314148a;
                    String lowerCase = null;
                    try {
                        if (com.tencent.mm.modelimage.o2.f(str2)) {
                            String lowerCase2 = Uri.parse(str2).getQueryParameter("wxtype").toLowerCase();
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(lowerCase2)) {
                                lowerCase = lowerCase2.toLowerCase();
                            }
                        }
                    } catch (Exception unused) {
                    }
                    Bitmap bitmapD0 = com.tencent.mm.sdk.platformtools.x.d0(str);
                    if (bitmapD0 == null) {
                        d7.a(d7Var, 14L, 1L);
                    } else if (!com.tencent.mm.sdk.platformtools.x8.K0(lowerCase)) {
                        if (lowerCase.toLowerCase().contains("png")) {
                            com.tencent.mm.sdk.platformtools.x.z0(bitmapD0, 100, Bitmap.CompressFormat.PNG, str, true);
                        } else {
                            com.tencent.mm.sdk.platformtools.x.z0(bitmapD0, 100, Bitmap.CompressFormat.JPEG, str, true);
                        }
                    }
                }
                int iL = (int) com.tencent.mm.vfs.w6.l(str);
                if (iL > 0 && rg0.j1.a()) {
                    ((com.tencent.mm.modelstat.v0) x7.f314543a).a(iL, 0, 0);
                }
                com.tencent.mm.sdk.platformtools.x3.h(new x6(this, c7Var, i16));
            }
        } catch (Exception e16) {
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GetPicService", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
        }
    }
}

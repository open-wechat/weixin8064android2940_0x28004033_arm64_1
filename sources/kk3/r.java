package kk3;

import android.content.Context;
import com.tencent.mm.platformtools.ExportFileUtil;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes3.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f290984d;

    public r(String str) {
        this.f290984d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zO = j1.u().d().o(y2.USERINFO_WEIXIN_CAMERASAVEIMAGE_STATE_BOOLEAN, true);
        m2.j("MicroMsg.MediaFileUtil", "handleMultiVideoResult videoState : " + zO + ' ', null);
        if (zO) {
            String strA = mt4.c.a("jpg");
            n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
            Context context = a3.f181960a;
            String str = this.f290984d;
            kotlin.jvm.internal.o.d(str);
            ((m70.g) b0Var).getClass();
            ExportFileUtil.b(context, str, strA);
            mt4.c.f(strA, a3.f181960a);
        }
    }
}

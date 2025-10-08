package kk3;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import d80.t1;
import rg0.j1;

/* loaded from: classes4.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f290991d;

    public s(String str) {
        this.f290991d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zO = j1.u().d().o(y2.USERINFO_WEIXIN_CAMERASAVEVIDEO_STATE_BOOLEAN, true);
        StringBuilder sb6 = new StringBuilder("remuxComposition videoState : ");
        sb6.append(zO);
        sb6.append(" videoPath:");
        String str = this.f290991d;
        sb6.append(str);
        m2.j("MicroMsg.MediaFileUtil", sb6.toString(), null);
        if (zO) {
            String strB = mt4.c.b("mp4");
            n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.d(str);
            ((m70.g) b0Var).fa(context, str, strB);
            mt4.c.f(strB, a3.f181960a);
        }
        ((t1) ((e80.t0) bv4.n0.c(e80.t0.class))).fa(str);
    }
}

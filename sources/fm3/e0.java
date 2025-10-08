package fm3;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import c8.h0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import rd5.t0;

/* loaded from: classes15.dex */
public final class e0 {

    /* renamed from: a */
    public h0 f231812a;

    public final void a(Context context, String path, int i16, y yVar) {
        kotlin.jvm.internal.o.g(path, "path");
        if (context == null) {
            m2.e("MicroMsg.TTSFilePlayer", "play Err context:%s listener:%s", context, yVar);
            if (yVar != null) {
                yVar.onCompletion();
                return;
            }
            return;
        }
        if (yVar != null) {
            yVar.b();
        }
        h0 h0Var = new h0(new c8.d(context, null, 0), new g9.h(new g9.a(new h9.p())), new c8.c(new h9.o(true, 65536), 15000, 30000, 2500L, 5000L));
        this.f231812a = h0Var;
        h0Var.i(i16);
        Object[] objArr = new Object[4];
        h0 h0Var2 = this.f231812a;
        objArr[0] = Integer.valueOf(h0Var2 != null ? h0Var2.hashCode() : 0);
        objArr[1] = path;
        objArr[2] = context;
        objArr[3] = yVar;
        m2.j("MicroMsg.TTSFilePlayer", "play start mp:%d path:%s context:%s listener:%s ", objArr);
        try {
            m2.j("MicroMsg.TTSFilePlayer", "play prepare path:".concat(path), null);
            t8.w wVar = new t8.w(Uri.parse(w6.i(path, false)), new h9.w(), new g8.c(), null, null);
            h0 h0Var3 = this.f231812a;
            if (h0Var3 != null) {
                h0Var3.h(new c0(this, yVar));
            }
            h0 h0Var4 = this.f231812a;
            if (h0Var4 != null) {
                h0Var4.e(true);
            }
            h0 h0Var5 = this.f231812a;
            if (h0Var5 != null) {
                h0Var5.j(0);
            }
            h0 h0Var6 = this.f231812a;
            if (h0Var6 != null) {
                ((c8.k) h0Var6.f20504b).j(wVar);
            }
            Object[] objArr2 = new Object[3];
            h0 h0Var7 = this.f231812a;
            objArr2[0] = Integer.valueOf(h0Var7 != null ? h0Var7.hashCode() : 0);
            objArr2[1] = Boolean.valueOf(Looper.myLooper() != null);
            objArr2[2] = Boolean.valueOf(Looper.getMainLooper() != null);
            m2.j("MicroMsg.TTSFilePlayer", "play start mp finish [%d], myLooper[%b] mainLooper[%b]", objArr2);
        } catch (Exception e16) {
            m2.e("MicroMsg.TTSFilePlayer", "play failed pathId:%s e:%s", path, e16.getMessage());
            m2.n("MicroMsg.TTSFilePlayer", e16, "", new Object[0]);
            ((t0) t0.f344539d).g(new d0(this, yVar));
        }
    }
}

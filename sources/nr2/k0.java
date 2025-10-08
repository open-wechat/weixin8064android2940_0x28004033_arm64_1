package nr2;

import android.view.Surface;
import com.tencent.mm.vfs.r6;
import com.tencent.thumbplayer.api.ITPPlayer;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes14.dex */
public class k0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q0 f313466d;

    public k0(q0 q0Var) {
        this.f313466d = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException {
        byte[] bytes;
        q0 q0Var = this.f313466d;
        q0Var.f313490f = new v(q0Var.f313485a, new r6(q0Var.f313485a.getCacheDir() + "/flutter/MMVideo-" + q0Var.f313486b.hashCode() + ".mp4").o());
        s0 s0Var = q0Var.f313490f;
        String str = q0Var.f313487c;
        v vVar = (v) s0Var;
        vVar.f313512d = str;
        if (str != null) {
            bytes = str.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        } else {
            bytes = null;
        }
        vVar.f313517i = rj.k.g(bytes);
        s0 s0Var2 = q0Var.f313490f;
        String str2 = q0Var.f313489e;
        v vVar2 = (v) s0Var2;
        if (str2 != null) {
            vVar2.f313514f = str2;
        } else {
            vVar2.getClass();
        }
        q0Var.f313491g = new Surface(q0Var.f313492h.surfaceTexture());
        s0 s0Var3 = q0Var.f313490f;
        Surface surface = q0Var.f313491g;
        v vVar3 = (v) s0Var3;
        if (surface != null) {
            vVar3.getClass();
            surface.hashCode();
        }
        ITPPlayer iTPPlayer = vVar3.f313511c;
        if (iTPPlayer != null) {
            iTPPlayer.setSurface(surface);
        }
        q0Var.f313490f.getClass();
        s0 s0Var4 = q0Var.f313490f;
        ((v) s0Var4).f313513e = new j0(this);
        ((v) s0Var4).a();
        y.f313530d.a().f313533b.d(((v) q0Var.f313490f).f313512d, rj.k.g(((v) q0Var.f313490f).f313512d.getBytes()));
    }
}

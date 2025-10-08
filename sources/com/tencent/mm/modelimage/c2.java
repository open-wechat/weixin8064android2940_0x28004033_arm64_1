package com.tencent.mm.modelimage;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

@cv4.b
/* loaded from: classes7.dex */
public class c2 extends bv4.w {

    /* renamed from: d */
    public o0 f66847d;

    /* renamed from: e */
    public r0 f66848e;

    /* renamed from: f */
    public j f66849f;

    /* renamed from: g */
    public m f66850g = null;

    /* renamed from: h */
    public d f66851h = null;

    /* renamed from: i */
    public m2 f66852i = null;

    /* renamed from: m */
    public final com.tencent.mm.app.k2 f66853m = new b2(this);

    /* renamed from: n */
    public vu0.a f66854n = null;

    public static m2 Ba() {
        rg0.j1.b().c();
        if (fa().f66852i == null) {
            fa().f66852i = new m2();
        }
        return fa().f66852i;
    }

    public static d aa() {
        rg0.j1.b().c();
        if (fa().f66851h == null) {
            fa().f66851h = new d(Looper.getMainLooper());
        }
        return fa().f66851h;
    }

    public static j da() {
        rg0.j1.b().c();
        if (fa().f66849f == null) {
            fa().f66849f = new j();
        }
        return fa().f66849f;
    }

    public static c2 fa() {
        return (c2) bv4.n0.c(c2.class);
    }

    public static m ga() {
        rg0.j1.b().c();
        if (fa().f66850g == null) {
            fa().f66850g = new m();
        }
        return fa().f66850g;
    }

    public static vu0.a ma() {
        rg0.j1.b().c();
        if (fa().f66854n == null) {
            fa().f66854n = vu0.a.b();
        }
        return fa().f66854n;
    }

    public static r0 sa() {
        if (fa().f66848e == null) {
            fa().f66848e = new r0();
        }
        return fa().f66848e;
    }

    public static o0 ya() {
        rg0.j1.b().c();
        if (fa().f66847d == null) {
            fa().f66847d = new o0(rg0.j1.u().f345459f);
        }
        return fa().f66847d;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        this.f66853m.alive();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        this.f66853m.dead();
        r0 r0Var = this.f66848e;
        if (r0Var != null) {
            r0Var.f67042h = 0;
            x0 x0Var = r0Var.f67039e;
            x0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgUpload.ImgServiceKt", "onDestroy", null);
            ((LifecycleScope) ((oh5.n) x0Var.f67098b).getValue()).onDestroy();
        }
        d dVar = this.f66851h;
        if (dVar != null) {
            synchronized (dVar.f66856e) {
                dVar.f66856e.clear();
                ga().d(dVar);
            }
            dVar.f66864p.dead();
            dVar.f66865q.dead();
        }
        m mVar = this.f66850g;
        if (mVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("ModelImage.DownloadImgService", "on detach", null);
            com.tencent.mm.sdk.platformtools.m2.j("ModelImage.DownloadImgService", "cancel all net scene", null);
            mVar.f66983h = true;
            mVar.f(mVar.f66981f);
            while (true) {
                List list = mVar.f66979d;
                if (list.size() <= 0) {
                    break;
                } else {
                    mVar.f((k) list.get(0));
                }
            }
            mVar.f66983h = false;
            mVar.i(-1);
            rg0.j1.n().f345592b.s(109, mVar);
        }
        m2 m2Var = this.f66852i;
        if (m2Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UrlImageCacheService", "detach", null);
            if (x3.e()) {
                ((LinkedList) m2Var.f66992a).clear();
                m2Var.f66994c = true;
            } else {
                ((rd5.t0) rd5.t0.f344539d).B(new h2(m2Var));
            }
        }
        o0 o0Var = fa().f66847d;
        if (o0Var != null) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "clearCacheMap stack:%s", new c4());
            ((on0.f) o0Var.f67012d).clear();
        }
        vu0.a aVar = fa().f66854n;
        if (aVar != null) {
            aVar.c();
        }
        ((HashMap) ul.n.f373965a).put("local_cdn_img_cache", null);
        vu0.a aVar2 = this.f66854n;
        if (aVar2 != null) {
            aVar2.c();
            this.f66854n = null;
        }
    }
}

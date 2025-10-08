package pk4;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import rd5.t0;

/* loaded from: classes4.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f328069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f328070e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f328071f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f328072g;

    public w(Bitmap bitmap, String str, di5.a aVar, di5.a aVar2) {
        this.f328069d = bitmap;
        this.f328070e = str;
        this.f328071f = aVar;
        this.f328072g = aVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap = this.f328069d;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        r6 r6Var = new r6(this.f328070e);
        try {
            t tVar = new t(this.f328069d);
            boolean z16 = com.tencent.mm.sdk.platformtools.x.f182570a;
            com.tencent.mm.sdk.platformtools.x.k0(r6Var.o(), tVar);
            ((t0) t0.f344539d).B(new u(this.f328071f));
        } catch (Exception e16) {
            m2.j("WebviewScreenShotHelper", e16.toString(), null);
            ((t0) t0.f344539d).B(new v(this.f328072g));
        }
    }
}

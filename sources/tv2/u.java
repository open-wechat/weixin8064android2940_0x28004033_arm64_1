package tv2;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f367278d;

    /* renamed from: e */
    public final /* synthetic */ v f367279e;

    public u(v vVar, Bitmap bitmap) {
        this.f367279e = vVar;
        this.f367278d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        v vVar = this.f367279e;
        vVar.f367292e.f367226g.setVisibility(8);
        vVar.f367292e.f367225f.setImageBitmap(this.f367278d);
        m2.j("MicroMsg.Haowan.GameVideoPreviewUI", "load thumb:%s", vVar.f367291d.f439445i);
    }
}

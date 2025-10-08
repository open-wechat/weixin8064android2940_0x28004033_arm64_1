package x83;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f421514d;

    /* renamed from: e */
    public final /* synthetic */ c93.d f421515e;

    /* renamed from: f */
    public final /* synthetic */ Bitmap f421516f;

    /* renamed from: g */
    public final /* synthetic */ int f421517g;

    public m(o oVar, c93.d dVar, Bitmap bitmap, int i16) {
        this.f421514d = oVar;
        this.f421515e = dVar;
        this.f421516f = bitmap;
        this.f421517g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f421514d.f421527h = false;
        x3.h(new l(this.f421515e, this.f421516f, this.f421517g));
    }
}

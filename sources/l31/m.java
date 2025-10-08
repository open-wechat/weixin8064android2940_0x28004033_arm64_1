package l31;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class m implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f295522a;

    public m(o oVar) {
        this.f295522a = oVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Bitmap bitmapD = ((jd.o) ((jd.g) this.f295522a.P0(jd.g.class))).f279266g.getMagicBrush().f30030n.d();
        m2.j("AppBrandGame.WAGamePageView", "try get game sharing screenshot: %s", bitmapD);
        return bitmapD;
    }
}

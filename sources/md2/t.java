package md2;

import android.graphics.Bitmap;
import wq4.vi2;

/* loaded from: classes.dex */
public final class t implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vi2 f304194a;

    public t(vi2 vi2Var) {
        this.f304194a = vi2Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        if (((Bitmap) obj).getHeight() != 0) {
            this.f304194a.set(23, Float.valueOf(r3.getWidth() / r3.getHeight()));
        }
    }
}

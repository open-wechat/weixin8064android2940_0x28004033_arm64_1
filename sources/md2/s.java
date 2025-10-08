package md2;

import android.graphics.Bitmap;
import wq4.vi2;

/* loaded from: classes.dex */
public final class s implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vi2 f304181a;

    public s(vi2 vi2Var) {
        this.f304181a = vi2Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        if (((Bitmap) obj).getHeight() != 0) {
            this.f304181a.set(21, Float.valueOf(r3.getWidth() / r3.getHeight()));
        }
    }
}

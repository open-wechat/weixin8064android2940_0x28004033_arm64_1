package t42;

import android.graphics.Bitmap;
import wq4.is;

/* loaded from: classes2.dex */
public final class q7 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ y7 f361187a;

    /* renamed from: b */
    public final /* synthetic */ is f361188b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f361189c;

    public q7(y7 y7Var, is isVar, di5.l lVar) {
        this.f361187a = y7Var;
        this.f361188b = isVar;
        this.f361189c = lVar;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        is isVar = this.f361188b;
        y7 y7Var = this.f361187a;
        if (bitmap != null) {
            ah0.v.V(new p7(isVar, bitmap, y7Var, this.f361189c));
        }
        com.tencent.mm.sdk.platformtools.m2.j(y7Var.f361389v, "getImage resource :" + bitmap + ' ' + isVar.getString(0), null);
    }
}

package gj0;

import android.graphics.Bitmap;
import di5.p;
import kotlin.jvm.internal.o;
import mj0.d;
import mj0.n;

/* loaded from: classes15.dex */
public final class a extends d {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f247281c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(p pVar, n nVar) {
        super(nVar);
        this.f247281c = pVar;
    }

    @Override // mj0.d, mj0.f
    public /* bridge */ /* synthetic */ boolean b(Object obj, n nVar) {
        b((Bitmap) obj, nVar);
        return true;
    }

    @Override // mj0.d
    /* renamed from: e */
    public boolean b(Bitmap bitmap, n viewWeakHolder) {
        o.g(viewWeakHolder, "viewWeakHolder");
        super.b(bitmap, viewWeakHolder);
        p pVar = this.f247281c;
        if (pVar == null) {
            return true;
        }
        pVar.invoke(viewWeakHolder, bitmap);
        return true;
    }
}

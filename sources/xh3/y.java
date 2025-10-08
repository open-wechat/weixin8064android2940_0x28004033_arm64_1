package xh3;

import android.graphics.Bitmap;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f423904d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(f0 f0Var) {
        super(1);
        this.f423904d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap;
        ((Number) obj).longValue();
        gk3.g gVar = this.f423904d.f423836e;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("frameRetriever");
            throw null;
        }
        gk3.d dVar = gVar.f247919a;
        gk3.a aVar = (!((dVar.f247912j.length() > 0) && w6.k(dVar.f247912j)) || (bitmap = gVar.f247926h) == null) ? null : new gk3.a(bitmap, 0L);
        if (aVar != null) {
            return aVar.f247901a;
        }
        return null;
    }
}

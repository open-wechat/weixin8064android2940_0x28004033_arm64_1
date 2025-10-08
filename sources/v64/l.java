package v64;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f379476d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, Continuation continuation) {
        super(2, continuation);
        this.f379476d = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f379476d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        n nVar = this.f379476d;
        if (w6.k(nVar.f379481n)) {
            nVar.f379485r = com.tencent.mm.sdk.platformtools.x.G(nVar.f379481n);
            String str = nVar.f379478k;
            StringBuilder sb6 = new StringBuilder("loadImageBitmap file already exist: ");
            sb6.append(nVar.f379485r);
            sb6.append(", size:[");
            Bitmap bitmap = nVar.f379485r;
            sb6.append(bitmap != null ? new Integer(bitmap.getWidth()) : null);
            sb6.append(", ");
            Bitmap bitmap2 = nVar.f379485r;
            sb6.append(bitmap2 != null ? new Integer(bitmap2.getHeight()) : null);
            sb6.append("], path:");
            sb6.append(nVar.f379481n);
            m2.j(str, sb6.toString(), null);
            if (nVar.f379485r != null) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }
}

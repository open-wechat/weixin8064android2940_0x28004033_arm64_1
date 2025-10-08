package r35;

import android.graphics.Bitmap;
import android.view.SurfaceView;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;
import oh5.f0;

/* loaded from: classes3.dex */
public final class k extends vh5.l implements p {

    /* renamed from: d */
    public int f341852d;

    /* renamed from: e */
    public /* synthetic */ Object f341853e;

    /* renamed from: f */
    public final /* synthetic */ SurfaceView f341854f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(SurfaceView surfaceView, Continuation continuation) {
        super(2, continuation);
        this.f341854f = surfaceView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k kVar = new k(this.f341854f, continuation);
        kVar.f341853e = obj;
        return kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f341852d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f341853e;
            j jVar = new j(this.f341854f, null);
            this.f341853e = x0Var;
            this.f341852d = 1;
            obj = y3.c(100L, jVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            return bitmap;
        }
        m2.e("MicroMsg.SnapShotUtilKt", "PixelCopy request timed out", null);
        return null;
    }
}

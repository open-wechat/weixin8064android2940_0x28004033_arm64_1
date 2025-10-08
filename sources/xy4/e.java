package xy4;

import android.graphics.Bitmap;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f428410d;

    /* renamed from: e */
    public int f428411e;

    /* renamed from: f */
    public final /* synthetic */ h3 f428412f;

    /* renamed from: g */
    public final /* synthetic */ yy4.h f428413g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h3 h3Var, yy4.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f428412f = h3Var;
        this.f428413g = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f428412f, this.f428413g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h0 h0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f428411e;
        h3 h3Var = this.f428412f;
        yy4.h hVar = this.f428413g;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                h0 h0Var2 = new h0();
                o0 o0Var = p1.f293216c;
                d dVar = new d(hVar, h0Var2, h3Var, null);
                this.f428410d = h0Var2;
                this.f428411e = 1;
                if (kotlinx.coroutines.l.g(o0Var, dVar, this) == aVar) {
                    return aVar;
                }
                h0Var = h0Var2;
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                h0Var = (h0) this.f428410d;
                ResultKt.throwOnFailure(obj);
            }
            Object obj2 = h0Var.f292782d;
            if (obj2 != null) {
                kotlin.jvm.internal.o.d(obj2);
                if (!((Bitmap) obj2).isRecycled() && kotlin.jvm.internal.o.b(((r) h3Var).f428445i.getTag(), hVar.f440607g)) {
                    ((r) h3Var).f428445i.setImageBitmap((Bitmap) h0Var.f292782d);
                }
            }
        } catch (Exception unused) {
            m2.e("MicroMsg.FTSMultiAllResultAdapter", "decode failed " + hVar.f440607g, null);
        }
        return f0.f319900a;
    }
}

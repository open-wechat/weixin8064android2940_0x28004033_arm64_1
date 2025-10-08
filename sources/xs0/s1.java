package xs0;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import ls0.l7;

/* loaded from: classes6.dex */
public final class s1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f427465d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f427466e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f427467f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b2 f427468g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c f427469h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(String str, b2 b2Var, com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f427467f = str;
        this.f427468g = b2Var;
        this.f427469h = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        s1 s1Var = new s1(this.f427467f, this.f427468g, this.f427469h, continuation);
        s1Var.f427466e = obj;
        return s1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        kotlinx.coroutines.q2 q2Var;
        kotlinx.coroutines.x0 x0Var2;
        kotlinx.coroutines.q2 q2Var2;
        kotlinx.coroutines.x0 x0Var3;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f427465d;
        boolean z16 = false;
        b2 b2Var = this.f427468g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0Var = (kotlinx.coroutines.x0) this.f427466e;
            kotlinx.coroutines.q2 q2Var3 = b2Var.B;
            if (q2Var3 != null) {
                ((kotlinx.coroutines.a) q2Var3).a();
            }
            kotlinx.coroutines.q2 q2Var4 = b2Var.C;
            if (q2Var4 != null) {
                q2Var4.a();
            }
            kotlinx.coroutines.q2 q2Var5 = b2Var.C;
            if ((q2Var5 != null && q2Var5.a()) && (q2Var = b2Var.C) != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            Activity context = b2Var.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            l7 l7Var = ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).f65677d;
            kotlinx.coroutines.q2 q2Var6 = l7Var != null ? l7Var.f299798f : null;
            if (q2Var6 != null && q2Var6.a()) {
                this.f427466e = x0Var;
                this.f427465d = 1;
                if (((b3) q2Var6).S(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                x0Var3 = (kotlinx.coroutines.x0) this.f427466e;
                ResultKt.throwOnFailure(obj);
                x0Var2 = x0Var3;
                b2Var.C = kotlinx.coroutines.l.d(x0Var2, null, null, new r1(this.f427469h, this.f427467f, b2Var, null), 3, null);
                return oh5.f0.f319900a;
            }
            kotlinx.coroutines.x0 x0Var4 = (kotlinx.coroutines.x0) this.f427466e;
            ResultKt.throwOnFailure(obj);
            x0Var = x0Var4;
        }
        kotlinx.coroutines.q2 q2Var7 = b2Var.B;
        if (q2Var7 != null && ((kotlinx.coroutines.a) q2Var7).a()) {
            z16 = true;
        }
        if (!z16 || (q2Var2 = b2Var.B) == null) {
            x0Var2 = x0Var;
            b2Var.C = kotlinx.coroutines.l.d(x0Var2, null, null, new r1(this.f427469h, this.f427467f, b2Var, null), 3, null);
            return oh5.f0.f319900a;
        }
        this.f427466e = x0Var;
        this.f427465d = 2;
        if (((b3) q2Var2).S(this) == aVar) {
            return aVar;
        }
        x0Var3 = x0Var;
        x0Var2 = x0Var3;
        b2Var.C = kotlinx.coroutines.l.d(x0Var2, null, null, new r1(this.f427469h, this.f427467f, b2Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}

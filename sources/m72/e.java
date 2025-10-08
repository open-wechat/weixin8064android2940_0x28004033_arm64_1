package m72;

import com.tencent.mm.view.MMPAGView;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;
import qb2.w6;
import vh5.l;
import wq4.jv2;
import wq4.wf5;
import yi.j;

/* loaded from: classes3.dex */
public final class e extends l implements p {

    /* renamed from: d */
    public int f303011d;

    /* renamed from: e */
    public final /* synthetic */ f f303012e;

    /* renamed from: f */
    public final /* synthetic */ a f303013f;

    /* renamed from: g */
    public final /* synthetic */ int f303014g;

    /* renamed from: h */
    public final /* synthetic */ String f303015h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, a aVar, int i16, String str, Continuation continuation) {
        super(2, continuation);
        this.f303012e = fVar;
        this.f303013f = aVar;
        this.f303014g = i16;
        this.f303015h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f303012e, this.f303013f, this.f303014g, this.f303015h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        wf5 wf5Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f303011d;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f303011d = 1;
            if (j1.b(100L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        int i17 = this.f303014g;
        f fVar = this.f303012e;
        a aVar2 = this.f303013f;
        if (f.N3(fVar, aVar2, i17)) {
            fVar.getClass();
            jv2 jv2Var = (jv2) w6.f335075m.get(this.f303015h);
            String string = (jv2Var == null || (wf5Var = (wf5) jv2Var.getCustom(0)) == null) ? null : wf5Var.getString(0);
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            if (!z16 && (!aVar2.f303001b.f() || !o.b(string, aVar2.f303003d))) {
                MMPAGView mMPAGView = aVar2.f303001b;
                mMPAGView.n();
                j.a(pe2.d.f326752a.c(), string, aVar2.f303001b, null, 4, null);
                mMPAGView.setScaleMode(3);
                mMPAGView.setRepeatCount(0);
                mMPAGView.setProgress(0.0d);
                mMPAGView.g();
                mMPAGView.d();
                mMPAGView.setVisibility(0);
                aVar2.f303003d = string;
            }
        }
        return f0.f319900a;
    }
}

package xq0;

import com.tencent.maas.instamovie.MJRecordingSettings;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426502d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f426503e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJRecordingSettings f426504f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f426505g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f426506h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(e1 e1Var, MJRecordingSettings mJRecordingSettings, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f426503e = e1Var;
        this.f426504f = mJRecordingSettings;
        this.f426505g = z16;
        this.f426506h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f426503e, this.f426504f, this.f426505g, this.f426506h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426502d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f426503e.f426322g = this.f426504f.isExportPhoto();
            if (this.f426503e.f426318c && this.f426505g && !this.f426503e.f426319d) {
                e1 e1Var = this.f426503e;
                this.f426502d = 1;
                if (e1.c(e1Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f426506h.invoke(Boolean.valueOf(this.f426505g));
        return oh5.f0.f319900a;
    }
}

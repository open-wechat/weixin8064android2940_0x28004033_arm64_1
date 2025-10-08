package jq2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282160d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f282161e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f282162f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, q qVar, Continuation continuation) {
        super(2, continuation);
        this.f282161e = str;
        this.f282162f = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f282161e, this.f282162f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282160d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String it = this.f282161e;
            long jL = w6.l(it);
            q qVar = this.f282162f;
            if (jL <= qVar.f282177h) {
                kotlin.jvm.internal.o.f(it, "$it");
                this.f282160d = 1;
                if (q.b(qVar, it, this) == aVar) {
                    return aVar;
                }
            } else {
                q.a(qVar);
                m2.e("MicroMsg.FaceFlashRecordManagerForPay", "file size too big, cancel upload", null);
                qVar.c("", "");
                oz1.s.e().d();
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}

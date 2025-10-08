package nq;

import android.os.Bundle;
import bq.c;
import ch0.h;
import ch0.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import wq4.e95;
import wq4.f95;

/* loaded from: classes4.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f313301d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SimilarEmojiQueryModel f313302e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f313303f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f313304g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(SimilarEmojiQueryModel similarEmojiQueryModel, Bundle bundle, r rVar, Continuation continuation) {
        super(2, continuation);
        this.f313302e = similarEmojiQueryModel;
        this.f313303f = bundle;
        this.f313304g = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f313302e, this.f313303f, this.f313304g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Bundle bundle = this.f313303f;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313301d;
        r rVar = this.f313304g;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                SimilarEmojiQueryModel similarEmojiQueryModel = this.f313302e;
                this.f313301d = 1;
                e95 e95Var = new e95();
                e95Var.f398050d = similarEmojiQueryModel.f182666d;
                e95Var.f398051e = similarEmojiQueryModel.f182668f;
                e95Var.f398052f = String.valueOf(similarEmojiQueryModel.f182669g);
                e95Var.f398053g = similarEmojiQueryModel.f182672m;
                e95Var.f398055i = similarEmojiQueryModel.f182670h;
                obj = h.a(new c(e95Var), 0L, null, this, 3, null);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            bundle.putByteArray("resp", ((f95) obj).toByteArray());
            if (rVar != null) {
                rVar.a(bundle);
            }
        } catch (j unused) {
            if (rVar != null) {
                rVar.a(null);
            }
        }
        return f0.f319900a;
    }
}

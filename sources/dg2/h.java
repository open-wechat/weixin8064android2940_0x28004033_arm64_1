package dg2;

import android.content.Context;
import android.widget.ImageView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes2.dex */
public final class h extends vh5.l implements p {

    /* renamed from: d */
    public int f211136d;

    /* renamed from: e */
    public final /* synthetic */ s0 f211137e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f211138f;

    /* renamed from: g */
    public final /* synthetic */ ImageView f211139g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(s0 s0Var, BaseFinderFeed baseFinderFeed, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f211137e = s0Var;
        this.f211138f = baseFinderFeed;
        this.f211139g = imageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f211137e, this.f211138f, this.f211139g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f211136d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s00.x0 x0Var = (s00.x0) n0.c(s00.x0.class);
            Context context = this.f211137e.f20431e;
            o.f(context, "getContext(...)");
            BaseFinderFeed baseFinderFeed = this.f211138f;
            long j16 = baseFinderFeed.getFeedObject().field_id;
            String objectNonceId = baseFinderFeed.getFeedObject().getObjectNonceId();
            ImageView iconView = this.f211139g;
            o.f(iconView, "$iconView");
            this.f211136d = 1;
            if (((v4) x0Var).Db(context, j16, objectNonceId, iconView, 1, this) == aVar) {
                return aVar;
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

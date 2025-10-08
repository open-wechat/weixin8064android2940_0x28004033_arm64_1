package e52;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import di5.l;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ d f218660d;

    /* renamed from: e */
    public final /* synthetic */ Continuation f218661e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, Continuation continuation) {
        super(1);
        this.f218660d = dVar;
        this.f218661e = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse iResponse;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        l lVar = this.f218660d.f218665c;
        if (lVar != null) {
            o.d(fVar);
            iResponse = (IResponse) ((b) lVar).invoke(fVar);
        } else {
            iResponse = null;
        }
        this.f218661e.resumeWith(Result.m311constructorimpl(iResponse));
        return f0.f319900a;
    }
}

package rq0;

/* loaded from: classes6.dex */
public final class i implements com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o {

    /* renamed from: a, reason: collision with root package name */
    public final di5.a f348015a;

    public i(di5.a onResult) {
        kotlin.jvm.internal.o.g(onResult, "onResult");
        this.f348015a = onResult;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o
    public void onResult(Object result) {
        kotlin.jvm.internal.o.g(result, "result");
        this.f348015a.invoke();
    }
}

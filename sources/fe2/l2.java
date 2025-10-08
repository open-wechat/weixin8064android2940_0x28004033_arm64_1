package fe2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;

/* loaded from: classes.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewStub f228142d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228143e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(ViewStub viewStub, td2.c cVar) {
        super(0);
        this.f228142d = viewStub;
        this.f228143e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewInflate = this.f228142d.inflate();
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new kb2.b0((ViewGroup) viewInflate, this.f228143e);
    }
}

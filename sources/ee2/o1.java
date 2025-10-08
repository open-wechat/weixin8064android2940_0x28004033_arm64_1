package ee2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.plugin.finder.live.plugin.a50;

/* loaded from: classes3.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewStub f220669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.b f220670e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(ViewStub viewStub, td2.b bVar) {
        super(0);
        this.f220669d = viewStub;
        this.f220670e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewInflate = this.f220669d.inflate();
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new a50((ViewGroup) viewInflate, this.f220670e);
    }
}

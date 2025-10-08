package fe2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.plugin.finder.live.plugin.x00;

/* loaded from: classes3.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewStub f228254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228255e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(ViewStub viewStub, td2.c cVar) {
        super(0);
        this.f228254d = viewStub;
        this.f228255e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewInflate = this.f228254d.inflate();
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new x00((ViewGroup) viewInflate, this.f228255e);
    }
}

package fe2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.plugin.finder.live.plugin.m10;

/* loaded from: classes3.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewStub f228240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228241e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(ViewStub viewStub, td2.c cVar) {
        super(0);
        this.f228240d = viewStub;
        this.f228241e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewInflate = this.f228240d.inflate();
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new m10((ViewGroup) viewInflate, this.f228241e);
    }
}

package ee2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.plugin.finder.live.plugin.x00;

/* loaded from: classes3.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewStub f220663d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.b f220664e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(ViewStub viewStub, td2.b bVar) {
        super(0);
        this.f220663d = viewStub;
        this.f220664e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewInflate = this.f220663d.inflate();
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new x00((ViewGroup) viewInflate, this.f220664e);
    }
}

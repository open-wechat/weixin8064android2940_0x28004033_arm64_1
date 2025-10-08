package fe2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewStub f228227d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228228e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l5 f228229f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(ViewStub viewStub, td2.c cVar, l5 l5Var) {
        super(0);
        this.f228227d = viewStub;
        this.f228228e = cVar;
        this.f228229f = l5Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewInflate = this.f228227d.inflate();
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ConstraintLayout constraintLayout = this.f228229f.f228208v0;
        kotlin.jvm.internal.o.d(constraintLayout);
        td2.c cVar = this.f228228e;
        return new kb2.s((ViewGroup) viewInflate, cVar, constraintLayout, (ViewGroup) cVar.findViewById(R.id.fow));
    }
}

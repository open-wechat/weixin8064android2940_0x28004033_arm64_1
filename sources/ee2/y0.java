package ee2;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.p5;

/* loaded from: classes3.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220743d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.b f220744e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(r2 r2Var, td2.b bVar) {
        super(0);
        this.f220743d = r2Var;
        this.f220744e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity appCompatActivity = this.f220743d.f389177b;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type android.app.Activity");
        View viewFindViewById = appCompatActivity.findViewById(R.id.evz);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new p5((ViewGroup) viewFindViewById, this.f220744e);
    }
}

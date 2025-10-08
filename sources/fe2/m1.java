package fe2;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.yg;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228226e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228225d = l5Var;
        this.f228226e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity appCompatActivity = this.f228225d.f389182b;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        td2.c cVar = this.f228226e;
        View viewFindViewById = cVar.findViewById(R.id.evv);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new yg((MMActivity) appCompatActivity, (ViewGroup) viewFindViewById, cVar);
    }
}

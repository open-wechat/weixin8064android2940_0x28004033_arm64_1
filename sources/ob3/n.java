package ob3;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.j1;
import ft4.s;
import ft4.t;
import ft4.u;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public abstract class n extends a {

    /* renamed from: d, reason: collision with root package name */
    public ft4.f f317682d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    public abstract ft4.a I3();

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        AppCompatActivity context = getActivity();
        ft4.a initState = I3();
        o.g(context, "context");
        o.g(initState, "initState");
        Object objA = new j1(context.getViewModel(), new u(initState, context)).a(s.class);
        ft4.f fVar = objA instanceof ft4.f ? (ft4.f) objA : null;
        if (fVar == null) {
            throw new t();
        }
        this.f317682d = fVar;
    }
}

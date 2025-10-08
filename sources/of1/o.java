package of1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y0;

/* loaded from: classes9.dex */
public final class o extends UIComponent implements p {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f319293d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f319293d = oh5.h.a(new k(activity));
    }

    public final ArrayList B3() {
        return (ArrayList) ((oh5.n) this.f319293d).getValue();
    }

    @Override // of1.p
    public void D0(jf1.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        Iterator it = B3().iterator();
        while (it.hasNext()) {
            ((p) it.next()).D0(listener);
        }
    }

    @Override // of1.p
    public void M1(jf1.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        Iterator it = B3().iterator();
        while (it.hasNext()) {
            ((p) it.next()).M1(listener);
        }
    }

    @Override // of1.p
    public void c1(jf1.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        Iterator it = B3().iterator();
        while (it.hasNext()) {
            ((p) it.next()).c1(listener);
        }
    }

    @Override // of1.p
    public Object d(boolean z16, boolean z17, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        kotlinx.coroutines.l.d(y0.b(), null, null, new l(this, nVar, z16, null), 3, null);
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    @Override // of1.p
    public void m3(jf1.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        Iterator it = B3().iterator();
        while (it.hasNext()) {
            ((p) it.next()).m3(listener);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (getActivity() instanceof androidx.activity.j) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type androidx.activity.OnBackPressedDispatcherOwner");
            activity.getOnBackPressedDispatcher().b(new n(this));
        }
    }
}

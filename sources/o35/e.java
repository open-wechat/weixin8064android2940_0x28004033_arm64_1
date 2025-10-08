package o35;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class e implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f316381d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f316382e;

    public e(View view, r rVar) {
        this.f316381d = view;
        this.f316382e = rVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f316381d.removeOnAttachStateChangeListener(this);
        r rVar = this.f316382e;
        Iterator it = x.b(rVar.f316419a).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            h3 h3Var = (h3) it.next();
            View itemView = h3Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            r.a(rVar, itemView);
            View itemView2 = h3Var.itemView;
            kotlin.jvm.internal.o.f(itemView2, "itemView");
            rVar.c(itemView2, true);
        }
        rVar.f316423e.clear();
        int[] iArrB = rVar.b();
        int i16 = iArrB[0];
        int iB = fi5.d.b((i16 * 100.0f) / (1 < i16 + iArrB[1] ? r3 : 1));
        m2.j(rVar.f316420b, "[doOnDetach] " + ph5.z.s0(iArrB) + " hitRate=" + iB + '%', null);
        HashMap map = r.f316418h;
        HashMap map2 = r.f316418h;
        c2 adapter = rVar.f316419a.getAdapter();
        map2.remove(Integer.valueOf(adapter != null ? adapter.hashCode() : 0));
    }
}

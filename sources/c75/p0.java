package c75;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class p0 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f20422d;

    public p0(q0 q0Var) {
        this.f20422d = q0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) throws Resources.NotFoundException {
        String resourceEntryName;
        kotlin.jvm.internal.o.g(view, "view");
        q0 q0Var = this.f20422d;
        if (q0Var.f20427f) {
            StringBuilder sb6 = new StringBuilder("rvnotify-test-onViewAttachedToWindow-detachedFromWindow, id:");
            d dVar = d.f20330a;
            try {
                resourceEntryName = a3.f181960a.getResources().getResourceEntryName(view.getId());
                kotlin.jvm.internal.o.d(resourceEntryName);
            } catch (Exception unused) {
                resourceEntryName = "";
            }
            sb6.append(resourceEntryName);
            sb6.append(", parent:");
            sb6.append(dVar.a(view));
            sb6.append(", root:");
            sb6.append(dVar.b(view));
            m2.o(q0Var.f20425d, sb6.toString(), new Object[0]);
            q0Var.notifyDataSetChanged();
            q0Var.f20427f = false;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        q0 q0Var = this.f20422d;
        m2.j(q0Var.f20425d, "rvnotify-test-onViewDetachedFromWindow, clear scopeSet:" + q0Var.f20426e.size(), null);
        if (q0Var.f20426e.size() > 0) {
            q0Var.f20427f = true;
        }
        Iterator it = q0Var.f20426e.iterator();
        while (it.hasNext()) {
            kotlinx.coroutines.y0.e((kotlinx.coroutines.x0) it.next(), null, 1, null);
        }
        q0Var.f20426e.clear();
    }
}

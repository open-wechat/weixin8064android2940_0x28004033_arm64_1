package te2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final o2 f364094a;

    /* renamed from: b, reason: collision with root package name */
    public final String f364095b;

    /* renamed from: c, reason: collision with root package name */
    public final LifecycleScope f364096c;

    public w(o2 viewCallback) {
        kotlin.jvm.internal.o.g(viewCallback, "viewCallback");
        this.f364094a = viewCallback;
        this.f364095b = "FinderLiveLotteryCreateGiftHelper";
        this.f364096c = new LifecycleScope("FinderLiveLotteryCreateGiftHelper", viewCallback.f363996e, 0, 4, null);
    }

    public static final void a(w wVar, View view, TextView textView, View view2, TextView textView2, List list) {
        int i16;
        wVar.getClass();
        boolean z16 = false;
        if ((list instanceof Collection) && list.isEmpty()) {
            i16 = 0;
        } else {
            Iterator it = list.iterator();
            i16 = 0;
            while (it.hasNext()) {
                if (((t2) it.next()).f364069a && (i16 = i16 + 1) < 0) {
                    ph5.c0.o();
                    throw null;
                }
            }
        }
        int i17 = ((t2) ph5.n0.V(list)).f364070b;
        if (i16 > 0 && i16 <= i17) {
            z16 = true;
        }
        view.setEnabled(z16);
        Iterator it5 = list.iterator();
        float integer = 0.0f;
        while (it5.hasNext()) {
            t2 t2Var = (t2) it5.next();
            if (t2Var.f364069a) {
                integer += t2Var.f364071c.getInteger(1) * t2Var.f364072d.getFloat(9);
            }
        }
        textView2.setText(String.valueOf((int) integer));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(wq4.xr1 r24, java.util.List r25) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: te2.w.b(wq4.xr1, java.util.List):void");
    }
}

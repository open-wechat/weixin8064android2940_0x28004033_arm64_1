package el5;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.plugin.appbrand.page.o1;
import com.tencent.mm.plugin.appbrand.page.p1;
import com.tencent.mm.plugin.appbrand.page.w1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* loaded from: classes14.dex */
public class g extends k {

    /* renamed from: a */
    public boolean f222019a;

    /* renamed from: b */
    public final /* synthetic */ SwipeBackLayout f222020b;

    public g(SwipeBackLayout swipeBackLayout, a aVar) {
        this.f222020b = swipeBackLayout;
    }

    @Override // el5.k
    public void a(View view, int i16, int i17, int i18, int i19) {
        SwipeBackLayout swipeBackLayout = this.f222020b;
        int i26 = swipeBackLayout.f304402x;
        if ((i26 & 1) != 0) {
            swipeBackLayout.f304390i = Math.abs(i16 / (swipeBackLayout.f304388g.getWidth() + swipeBackLayout.f304395q.getIntrinsicWidth()));
        } else if ((i26 & 2) != 0) {
            swipeBackLayout.f304390i = Math.abs(i16 / (swipeBackLayout.f304388g.getWidth() + swipeBackLayout.f304396r.getIntrinsicWidth()));
        } else if ((i26 & 8) != 0) {
            swipeBackLayout.f304390i = Math.abs(i17 / (swipeBackLayout.f304388g.getHeight() + swipeBackLayout.f304397s.getIntrinsicHeight()));
        }
        swipeBackLayout.f304391m = i16;
        swipeBackLayout.f304392n = i17;
        swipeBackLayout.invalidate();
        if (swipeBackLayout.f304390i < swipeBackLayout.f304386e && !this.f222019a) {
            this.f222019a = true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = swipeBackLayout.f304393o;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator it = swipeBackLayout.f304393o.iterator();
            while (it.hasNext()) {
                ((e) it.next()).d(swipeBackLayout.f304389h.f222023a, swipeBackLayout.f304390i);
            }
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = swipeBackLayout.f304393o;
        if (copyOnWriteArrayList2 != null && !copyOnWriteArrayList2.isEmpty() && swipeBackLayout.f304389h.f222023a == 1 && swipeBackLayout.f304390i >= swipeBackLayout.f304386e && this.f222019a) {
            this.f222019a = false;
            Iterator it5 = swipeBackLayout.f304393o.iterator();
            while (it5.hasNext()) {
                ((e) it5.next()).f();
            }
        }
        if (swipeBackLayout.f304390i >= 1.0f) {
            if (swipeBackLayout.f304403y == 1) {
                swipeBackLayout.f304388g.setTranslationX(0.0f);
                swipeBackLayout.f304388g.setTranslationY(0.0f);
            }
            CopyOnWriteArrayList copyOnWriteArrayList3 = swipeBackLayout.f304393o;
            if (copyOnWriteArrayList3 != null && !copyOnWriteArrayList3.isEmpty()) {
                Iterator it6 = swipeBackLayout.f304393o.iterator();
                while (it6.hasNext()) {
                    e eVar = (e) it6.next();
                    if (eVar instanceof f) {
                        w1 w1Var = ((p1) ((f) eVar)).f81864a;
                        w1Var.setVisibility(8);
                        w1Var.post(new o1(w1Var));
                    }
                }
            }
        }
        if (swipeBackLayout.f304403y == 1) {
            swipeBackLayout.C = -i16;
            swipeBackLayout.D = (i16 * swipeBackLayout.getHeight()) / swipeBackLayout.getWidth();
        } else {
            swipeBackLayout.C = 0.0f;
            swipeBackLayout.D = 0.0f;
        }
        boolean z16 = SystemClock.uptimeMillis() < swipeBackLayout.f304404z;
        if (z16) {
            swipeBackLayout.f304388g.setTranslationX(-i16);
            swipeBackLayout.f304388g.setTranslationY(-i17);
        } else {
            if (swipeBackLayout.B != null) {
                m2.j("SwipeBackLayout", "startFreezeResetAnim|onViewPositionChanged", null);
                SwipeBackLayout.b(swipeBackLayout);
                swipeBackLayout.h();
            }
            swipeBackLayout.f304388g.setTranslationX(swipeBackLayout.C);
            swipeBackLayout.f304388g.setTranslationY(swipeBackLayout.D);
        }
        CopyOnWriteArrayList copyOnWriteArrayList4 = swipeBackLayout.f304393o;
        if (copyOnWriteArrayList4 == null || copyOnWriteArrayList4.isEmpty()) {
            return;
        }
        Iterator it7 = swipeBackLayout.f304393o.iterator();
        while (it7.hasNext()) {
            e eVar2 = (e) it7.next();
            if (z16) {
                eVar2.c(swipeBackLayout.f304388g, 0, 0);
            } else {
                eVar2.c(swipeBackLayout.f304388g, swipeBackLayout.f304391m + ((int) swipeBackLayout.C), swipeBackLayout.f304392n + ((int) swipeBackLayout.D));
            }
        }
    }
}

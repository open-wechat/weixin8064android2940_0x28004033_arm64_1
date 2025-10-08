package k0;

import android.view.View;
import android.view.animation.Interpolator;
import g4.b2;
import g4.e2;
import g4.f2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class l {

    /* renamed from: c, reason: collision with root package name */
    public Interpolator f285319c;

    /* renamed from: d, reason: collision with root package name */
    public e2 f285320d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f285321e;

    /* renamed from: b, reason: collision with root package name */
    public long f285318b = -1;

    /* renamed from: f, reason: collision with root package name */
    public final f2 f285322f = new k(this);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f285317a = new ArrayList();

    public void a() {
        if (this.f285321e) {
            Iterator it = this.f285317a.iterator();
            while (it.hasNext()) {
                ((b2) it.next()).b();
            }
            this.f285321e = false;
        }
    }

    public l b(b2 b2Var) {
        if (!this.f285321e) {
            this.f285317a.add(b2Var);
        }
        return this;
    }

    public l c(b2 b2Var, b2 b2Var2) {
        ArrayList arrayList = this.f285317a;
        arrayList.add(b2Var);
        View view = (View) b2Var.f235874a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) b2Var2.f235874a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(b2Var2);
        return this;
    }

    public void d() {
        View view;
        if (this.f285321e) {
            return;
        }
        Iterator it = this.f285317a.iterator();
        while (it.hasNext()) {
            b2 b2Var = (b2) it.next();
            long j16 = this.f285318b;
            if (j16 >= 0) {
                b2Var.c(j16);
            }
            Interpolator interpolator = this.f285319c;
            if (interpolator != null && (view = (View) b2Var.f235874a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f285320d != null) {
                b2Var.d(this.f285322f);
            }
            b2Var.f();
        }
        this.f285321e = true;
    }
}

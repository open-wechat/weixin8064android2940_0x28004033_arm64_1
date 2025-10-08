package l43;

import android.view.MotionEvent;
import android.view.View;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class w implements n {

    /* renamed from: d, reason: collision with root package name */
    public final p f295725d;

    /* renamed from: e, reason: collision with root package name */
    public final List f295726e;

    public w(p apiCenter, List layers) {
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        kotlin.jvm.internal.o.g(layers, "layers");
        this.f295725d = apiCenter;
        this.f295726e = layers;
    }

    @Override // l43.l
    public void B() {
        Iterator it = this.f295726e.iterator();
        while (it.hasNext()) {
            ((n) it.next()).B();
        }
    }

    @Override // l43.n
    public p C() {
        return this.f295725d;
    }

    @Override // l43.l
    public void b(r bindContext) {
        kotlin.jvm.internal.o.g(bindContext, "bindContext");
        Iterator it = this.f295726e.iterator();
        while (it.hasNext()) {
            ((n) it.next()).b(bindContext);
        }
    }

    @Override // l43.l
    public void e(float f16) {
        Iterator it = this.f295726e.iterator();
        while (it.hasNext()) {
            ((n) it.next()).e(f16);
        }
    }

    @Override // l43.l
    public void h() {
        Iterator it = this.f295726e.iterator();
        while (it.hasNext()) {
            ((n) it.next()).h();
        }
    }

    @Override // l43.l
    public j53.b k() {
        for (n nVar : this.f295726e) {
            if (nVar.k() != null) {
                return nVar.k();
            }
        }
        return null;
    }

    @Override // l43.n
    public boolean m(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        Iterator it = this.f295726e.iterator();
        while (it.hasNext()) {
            if (((n) it.next()).m(event)) {
                return true;
            }
        }
        return false;
    }

    @Override // l43.n
    public void o(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        Iterator it = this.f295726e.iterator();
        while (it.hasNext()) {
            ((n) it.next()).o(value);
        }
    }

    @Override // l43.l
    public void onPause() {
        Iterator it = this.f295726e.iterator();
        while (it.hasNext()) {
            ((n) it.next()).onPause();
        }
    }

    @Override // l43.l
    public void onResume() {
        Iterator it = this.f295726e.iterator();
        while (it.hasNext()) {
            ((n) it.next()).onResume();
        }
    }

    @Override // l43.l
    public void p(float f16) {
        Iterator it = this.f295726e.iterator();
        while (it.hasNext()) {
            ((n) it.next()).p(f16);
        }
    }

    @Override // l43.l
    public void recycle() {
        Iterator it = this.f295726e.iterator();
        while (it.hasNext()) {
            ((n) it.next()).recycle();
        }
    }

    @Override // l43.l
    public void s(View parentView) {
        kotlin.jvm.internal.o.g(parentView, "parentView");
        Iterator it = this.f295726e.iterator();
        while (it.hasNext()) {
            ((n) it.next()).s(parentView);
        }
    }
}

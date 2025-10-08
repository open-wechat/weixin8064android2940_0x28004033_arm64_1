package k43;

import android.view.MotionEvent;
import com.tencent.mm.xcompat.viewpager2.widget.ViewPager2;

/* loaded from: classes3.dex */
public final class v implements j53.e {

    /* renamed from: d */
    public final /* synthetic */ j53.e f286275d;

    /* renamed from: e */
    public final /* synthetic */ y f286276e;

    public v(j53.e eVar, y yVar) {
        this.f286275d = eVar;
        this.f286276e = yVar;
    }

    @Override // j53.e
    public void a(float f16, float f17) {
        j53.e eVar = this.f286275d;
        if (eVar != null) {
            eVar.a(f16, f17);
        }
    }

    @Override // j53.e
    public void b() {
        j53.e eVar = this.f286275d;
        if (eVar != null) {
            eVar.b();
        }
    }

    @Override // j53.e
    public boolean c(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        j53.e eVar = this.f286275d;
        if (eVar != null) {
            return eVar.c(event);
        }
        return false;
    }

    @Override // j53.e
    public boolean d(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        ViewPager2 viewPager2 = this.f286276e.f286279d;
        if (viewPager2 != null) {
            return viewPager2.dispatchTouchEvent(event);
        }
        return false;
    }

    @Override // j53.e
    public boolean e() {
        return this.f286276e.f286282g.f259194i != 0;
    }
}

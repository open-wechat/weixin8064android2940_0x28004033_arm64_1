package a25;

import android.view.MotionEvent;
import com.tencent.mm.ui.base.MMViewPager;

/* loaded from: classes3.dex */
public final class h implements j53.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j53.e f830e;

    public h(i iVar, j53.e eVar) {
        this.f829d = iVar;
        this.f830e = eVar;
    }

    @Override // j53.e
    public void a(float f16, float f17) {
        j53.e eVar;
        if (this.f829d.f834d || (eVar = this.f830e) == null) {
            return;
        }
        eVar.a(f16, f17);
    }

    @Override // j53.e
    public void b() {
        j53.e eVar;
        if (this.f829d.f834d || (eVar = this.f830e) == null) {
            return;
        }
        eVar.b();
    }

    @Override // j53.e
    public boolean c(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        j53.e eVar = this.f830e;
        if (eVar != null) {
            return eVar.c(event);
        }
        return false;
    }

    @Override // j53.e
    public boolean d(MotionEvent event) {
        MMViewPager mMViewPager;
        kotlin.jvm.internal.o.g(event, "event");
        i iVar = this.f829d;
        if (iVar.f834d || (mMViewPager = iVar.f831a) == null) {
            return false;
        }
        return mMViewPager.dispatchTouchEvent(event);
    }

    @Override // j53.e
    public boolean e() {
        h53.r rVar;
        q qVar = this.f829d.f833c;
        return (qVar == null || (rVar = qVar.f849d) == null || rVar.f259194i == 0) ? false : true;
    }
}

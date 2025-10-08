package ia2;

import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import n4.r;
import n4.t;

/* loaded from: classes3.dex */
public final class k implements g {

    /* renamed from: a, reason: collision with root package name */
    public final ImageView f268915a;

    /* renamed from: b, reason: collision with root package name */
    public final f f268916b;

    /* renamed from: c, reason: collision with root package name */
    public t f268917c;

    /* renamed from: d, reason: collision with root package name */
    public t f268918d;

    public k(ImageView battleStartView, f animateCallback) {
        o.g(battleStartView, "battleStartView");
        o.g(animateCallback, "animateCallback");
        this.f268915a = battleStartView;
        this.f268916b = animateCallback;
        battleStartView.setVisibility(8);
    }

    @Override // ia2.g
    public View a() {
        return this.f268915a;
    }

    @Override // ia2.g
    public void b(x0 scope) {
        o.g(scope, "scope");
        ImageView imageView = this.f268915a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(imageView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/start/MultiNewBattlePagStartView", "doSpringAnimation", "(Landroid/view/View;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(imageView, "com/tencent/mm/plugin/finder/live/mic/pk/start/MultiNewBattlePagStartView", "doSpringAnimation", "(Landroid/view/View;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageView.setScaleX(0.0f);
        imageView.setScaleY(0.0f);
        t tVar = new t(imageView, r.f308616m, 1.0f);
        tVar.f308633s.b(300.0f);
        tVar.f308633s.a(0.5f);
        tVar.f308623b = 0.0f;
        tVar.f308624c = true;
        j jVar = new j(scope, this);
        ArrayList arrayList2 = tVar.f308631j;
        if (!arrayList2.contains(jVar)) {
            arrayList2.add(jVar);
        }
        this.f268917c = tVar;
        t tVar2 = new t(imageView, r.f308617n, 1.0f);
        tVar2.f308633s.b(300.0f);
        tVar2.f308633s.a(0.5f);
        tVar2.f308623b = 0.0f;
        tVar2.f308624c = true;
        this.f268918d = tVar2;
        t tVar3 = this.f268917c;
        if (tVar3 != null) {
            tVar3.d();
        }
        t tVar4 = this.f268918d;
        if (tVar4 != null) {
            tVar4.d();
        }
        this.f268916b.onAnimationStart();
    }

    @Override // ia2.g
    public int getVisibility() {
        return this.f268915a.getVisibility();
    }

    @Override // ia2.g
    public void reset() {
        t tVar = this.f268917c;
        if (tVar != null) {
            tVar.c();
        }
        t tVar2 = this.f268918d;
        if (tVar2 != null) {
            tVar2.c();
        }
        setVisibility(8);
    }

    @Override // ia2.g
    public void setVisibility(int i16) {
        this.f268915a.setVisibility(i16);
    }
}

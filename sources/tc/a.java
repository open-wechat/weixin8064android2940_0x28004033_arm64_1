package tc;

import android.view.View;
import android.view.ViewTreeObserver;
import g4.a1;
import g4.o1;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f363409d;

    public a(f fVar, WeakReference weakReference) {
        this.f363409d = weakReference;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        e eVar;
        f fVar = (f) this.f363409d.get();
        if (fVar != null) {
            fVar.f363417g = true;
            WeakHashMap weakHashMap = o1.f235921a;
            if (a1.c(fVar)) {
                boolean z16 = true;
                boolean z17 = false;
                boolean z18 = false;
                for (int i16 = 0; i16 < fVar.getChildCount(); i16++) {
                    View childAt = fVar.getChildAt(i16);
                    if (childAt != null && childAt != fVar.f363415e && (eVar = (e) fVar.f363420m.get(childAt)) != null) {
                        if (!z17 && eVar.f363413b != 0 && childAt.getVisibility() == 0) {
                            fVar.f363414d = childAt;
                            fVar.post(fVar.f363421n);
                            z17 = true;
                        }
                        z18 |= eVar.f363413b == 0;
                        z16 &= childAt.getVisibility() != 0;
                        eVar.f363413b = childAt.getVisibility();
                    }
                }
                if (z17 || (z18 && z16)) {
                    fVar.post(fVar.f363422o);
                }
            }
            if (fVar.f363419i != null) {
                View view = fVar.f363414d;
                ((h) fVar.f363419i).d(fVar, true, 0, 0, 0, (view == null || !view.isShown()) ? 0 : fVar.f363414d.getMeasuredHeight());
            }
            fVar.f363417g = false;
        }
    }
}

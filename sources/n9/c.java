package n9;

import android.view.View;
import androidx.customview.widget.l;
import com.google.android.material.behavior.SwipeDismissBehavior;
import g4.o1;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final View f309430d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f309431e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f309432f;

    public c(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z16) {
        this.f309432f = swipeDismissBehavior;
        this.f309430d = view;
        this.f309431e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SwipeDismissBehavior swipeDismissBehavior = this.f309432f;
        l lVar = swipeDismissBehavior.f25984d;
        if (lVar != null && lVar.h(true)) {
            WeakHashMap weakHashMap = o1.f235921a;
            x0.m(this.f309430d, this);
        } else if (this.f309431e) {
            swipeDismissBehavior.getClass();
        }
    }
}

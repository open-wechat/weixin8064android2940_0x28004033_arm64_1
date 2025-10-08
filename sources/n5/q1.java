package n5;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* loaded from: classes11.dex */
public class q1 implements r1 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroupOverlay f308842a;

    public q1(ViewGroup viewGroup) {
        this.f308842a = viewGroup.getOverlay();
    }

    @Override // n5.r1
    public void a(View view) {
        this.f308842a.remove(view);
    }
}

package ey2;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f224574d;

    public r(p pVar) {
        this.f224574d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ViewGroup viewGroup = (ViewGroup) this.f224574d.findViewById(R.id.h3j);
        if (viewGroup != null) {
            viewGroup.sendAccessibilityEvent(8);
        }
    }
}

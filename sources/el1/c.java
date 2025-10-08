package el1;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class c implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f221968d;

    public c(d dVar) {
        this.f221968d = dVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ViewGroup viewGroup;
        Resources resources;
        ViewTreeObserver viewTreeObserver;
        d dVar = this.f221968d;
        ViewGroup viewGroup2 = dVar.f221981s;
        if (viewGroup2 != null && (viewTreeObserver = viewGroup2.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        Context context = dVar.f221969d;
        int dimension = (context == null || (resources = context.getResources()) == null) ? 0 : (int) resources.getDimension(R.dimen.amb);
        if (dVar.f221972g == dVar.c() || (viewGroup = dVar.f221981s) == null) {
            return true;
        }
        o.d(viewGroup);
        if (viewGroup.getHeight() >= dimension) {
            return true;
        }
        ViewGroup viewGroup3 = dVar.f221981s;
        o.d(viewGroup3);
        ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
        layoutParams.height = dimension;
        ViewGroup viewGroup4 = dVar.f221981s;
        o.d(viewGroup4);
        viewGroup4.setLayoutParams(layoutParams);
        return true;
    }
}

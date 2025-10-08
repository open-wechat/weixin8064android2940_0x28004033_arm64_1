package th3;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final a f364571d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        if (it instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) it;
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroup.getChildAt(i16);
                if (childAt != null && childAt.getContentDescription() != null && childAt.getVisibility() == 0) {
                    return childAt.getContentDescription().toString();
                }
            }
        }
        return "";
    }
}

package bo2;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: b */
    public boolean f17175b;

    /* renamed from: c */
    public boolean f17176c;

    /* renamed from: d */
    public float f17177d;

    /* renamed from: e */
    public co2.i f17178e;

    /* renamed from: f */
    public co2.i f17179f;

    /* renamed from: g */
    public co2.i f17180g;

    /* renamed from: l */
    public int f17185l;

    /* renamed from: a */
    public float f17174a = -1.0f;

    /* renamed from: h */
    public final Set f17181h = new HashSet();

    /* renamed from: i */
    public final FrameLayout.LayoutParams f17182i = new FrameLayout.LayoutParams(-1, -1);

    /* renamed from: j */
    public final List f17183j = new ArrayList();

    /* renamed from: k */
    public final int f17184k = 2;

    public final a a(co2.h callbackComponent) {
        kotlin.jvm.internal.o.g(callbackComponent, "callbackComponent");
        ((HashSet) this.f17181h).add(callbackComponent);
        return this;
    }

    public final a b(b area) {
        kotlin.jvm.internal.o.g(area, "area");
        ((ArrayList) this.f17183j).add(area);
        return this;
    }

    public final q c(ViewGroup root) {
        kotlin.jvm.internal.o.g(root, "root");
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (this.f17177d == 0.0f) {
            throw new IllegalStateException("expandHeight should not be zero");
        }
        q qVar = new q(context, this);
        root.removeView(qVar);
        root.addView(qVar);
        return qVar;
    }
}

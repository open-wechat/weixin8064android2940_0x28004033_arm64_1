package cb3;

import android.view.View;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class l implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21771a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21772b;

    public l(int i16, int i17) {
        this.f21771a = i16;
        this.f21772b = i17;
    }

    public void a(p pVar, int i16, boolean z16) {
        View view;
        if ((pVar != null ? pVar.f21776d : null) == null) {
            return;
        }
        WeakReference weakReference = pVar.f21776d;
        kotlin.jvm.internal.o.d(weakReference);
        TextView textView = (TextView) weakReference.get();
        if (textView == null || (view = (View) pVar.f21777e.get()) == null) {
            return;
        }
        p.f21774i.b(textView, view, i16, this.f21771a, this.f21772b, z16);
        p.f21775m.remove(textView);
    }
}

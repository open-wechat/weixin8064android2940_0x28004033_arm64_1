package rc1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.ThreeDotsLoadingView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final View f344138a;

    /* renamed from: b, reason: collision with root package name */
    public final ThreeDotsLoadingView f344139b;

    /* renamed from: c, reason: collision with root package name */
    public final View f344140c;

    /* renamed from: d, reason: collision with root package name */
    public final View f344141d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f344142e;

    public a(ViewGroup parent, int i16) {
        TextView textView;
        o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f44169g3, parent, false);
        this.f344138a = viewInflate;
        this.f344139b = viewInflate != null ? (ThreeDotsLoadingView) viewInflate.findViewById(R.id.imn) : null;
        this.f344140c = viewInflate != null ? viewInflate.findViewById(R.id.gcd) : null;
        this.f344141d = viewInflate;
        this.f344142e = true;
        if (viewInflate != null && (textView = (TextView) viewInflate.findViewById(R.id.gbo)) != null) {
            textView.setText(i16);
        }
        a(true);
    }

    public final void a(boolean z16) {
        this.f344142e = z16;
        View view = this.f344140c;
        ThreeDotsLoadingView threeDotsLoadingView = this.f344139b;
        if (z16) {
            if (threeDotsLoadingView != null) {
                threeDotsLoadingView.setVisibility(0);
                threeDotsLoadingView.e();
            }
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/privacy/AppBrandPrivacyFooterController", "setLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ui/privacy/AppBrandPrivacyFooterController", "setLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (threeDotsLoadingView != null) {
            threeDotsLoadingView.f();
            threeDotsLoadingView.setVisibility(8);
        }
        if (view == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ui/privacy/AppBrandPrivacyFooterController", "setLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ui/privacy/AppBrandPrivacyFooterController", "setLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

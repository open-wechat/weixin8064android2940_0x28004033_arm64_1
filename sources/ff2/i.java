package ff2;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.ui.MMActivity;
import j42.s;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import x90.x;

/* loaded from: classes2.dex */
public class i extends j {

    /* renamed from: e, reason: collision with root package name */
    public z12.g f228674e;

    /* renamed from: f, reason: collision with root package name */
    public FrameLayout f228675f;

    /* renamed from: g, reason: collision with root package name */
    public View f228676g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f228677h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f228678i;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f228679m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f228680n;

    /* renamed from: o, reason: collision with root package name */
    public final int f228681o;

    /* renamed from: p, reason: collision with root package name */
    public int f228682p;

    /* renamed from: q, reason: collision with root package name */
    public final int f228683q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f228681o = getActivity().getResources().getColor(R.color.a9e);
        this.f228682p = getActivity().getResources().getColor(R.color.f35811mi);
        this.f228683q = is4.a.b(getContext(), 72);
    }

    @Override // ff2.j
    public void C3() {
        this.f228675f = (FrameLayout) getActivity().findViewById(R.id.f42260jf4);
        this.f228676g = getActivity().findViewById(R.id.jfw);
        this.f228679m = (FrameLayout) getActivity().findViewById(R.id.jfx);
        this.f228680n = (TextView) getActivity().findViewById(R.id.f39287hd);
        LinearLayout linearLayout = (LinearLayout) getActivity().findViewById(R.id.e9d);
        LinearLayout linearLayout2 = null;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new g(this));
        } else {
            linearLayout = null;
        }
        this.f228677h = linearLayout;
        LinearLayout linearLayout3 = (LinearLayout) getActivity().findViewById(R.id.jf7);
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(new h(this));
            linearLayout2 = linearLayout3;
        }
        this.f228678i = linearLayout2;
        this.f228682p = getActivity().getResources().getColor(R.color.f35330a);
        TextView textView = this.f228680n;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(R.color.a0c));
        }
    }

    @Override // ff2.j
    public void G3(com.tencent.mm.protobuf.f fVar) {
        this.f228684d = fVar;
        TextView textView = this.f228680n;
        if (textView == null) {
            return;
        }
        x xVar = (x) n0.c(x.class);
        AppCompatActivity activity = getActivity();
        String strL3 = L3();
        ((w90.e) xVar).getClass();
        textView.setText(a0.i(activity, strL3));
    }

    public final void J3(float f16, float f17) {
        if (f16 < 0.5d) {
            M3(this.f228680n, 4);
        } else {
            M3(this.f228680n, 0);
        }
        LinearLayout linearLayout = this.f228677h;
        if (linearLayout != null) {
            linearLayout.setAlpha(f17);
        }
        LinearLayout linearLayout2 = this.f228678i;
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setAlpha(f17);
    }

    public z12.g K3() {
        return new gf2.e(getActivity(), "");
    }

    public String L3() {
        return "";
    }

    public final void M3(View view, int i16) {
        if ((view != null && view.getVisibility() == i16) || view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/MemberActionBarUIC", "setVisibleStats", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/member/MemberActionBarUIC", "setVisibleStats", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // ff2.j, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppCompatActivity activity = getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            j42.h.d(mMActivity, false);
        }
        AppCompatActivity activity2 = getActivity();
        o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        s.b((MMActivity) activity2, this.f228676g, this.f228675f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        this.f228681o = getActivity().getResources().getColor(R.color.a9e);
        this.f228682p = getActivity().getResources().getColor(R.color.f35811mi);
        this.f228683q = is4.a.b(getContext(), 72);
    }
}

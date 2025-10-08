package tj2;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.t0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class b extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public View f364988d;

    /* renamed from: e, reason: collision with root package name */
    public View f364989e;

    /* renamed from: f, reason: collision with root package name */
    public View f364990f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        getIntent().getIntExtra("key_member_qa_type", 0);
        View viewFindViewById = findViewById(R.id.pzt);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f364990f = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.q0b);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f364988d = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.q0a);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f364989e = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.q0i);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        getContext().getWindow().getDecorView().setSystemUiVisibility(getContext().getWindow().getDecorView().getSystemUiVisibility() | 1024 | 256);
        View decorView = getActivity().getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1280);
        t0.a(getActivity(), false);
        androidx.appcompat.app.b supportActionBar = getActivity().getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.w(new ColorDrawable(0));
            supportActionBar.o();
        }
        float dimension = getActivity().getResources().getDimension(R.dimen.f36438ay);
        int iH = nk.h(getActivity());
        int iB = fi5.d.b(dimension + iH);
        View view = this.f364990f;
        if (view == null) {
            kotlin.jvm.internal.o.o("postActionaBar");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = iB;
        view.setLayoutParams(layoutParams);
        view.setPadding(0, iH, 0, 0);
        if (getActivity() instanceof MMActivity) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity).getController().W0(getActivity(), getResources().getColor(R.color.aaw));
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity2).setSelfNavigationBarVisible(8);
            AppCompatActivity activity3 = getActivity();
            kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity3).updataStatusBarIcon(oj.C());
        }
        if (isBelongFragment()) {
            View view2 = this.f364988d;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("closeIv");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/question/QAPostActionBarUIC", "showCustomActionBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/question/QAPostActionBarUIC", "showCustomActionBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f364989e;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("cancelTv");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/question/QAPostActionBarUIC", "showCustomActionBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/question/QAPostActionBarUIC", "showCustomActionBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view4 = this.f364988d;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("closeIv");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/question/QAPostActionBarUIC", "showCustomActionBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/question/QAPostActionBarUIC", "showCustomActionBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = this.f364989e;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("cancelTv");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/question/QAPostActionBarUIC", "showCustomActionBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/question/QAPostActionBarUIC", "showCustomActionBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view6 = this.f364989e;
        if (view6 != null) {
            view6.setOnClickListener(new a(this));
        } else {
            kotlin.jvm.internal.o.o("cancelTv");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}

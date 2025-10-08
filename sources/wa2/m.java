package wa2;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final View f390154a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f390155b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f390156c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f390157d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f390158e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f390159f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f390160g;

    /* renamed from: h, reason: collision with root package name */
    public final View f390161h;

    /* renamed from: i, reason: collision with root package name */
    public int f390162i;

    /* renamed from: j, reason: collision with root package name */
    public int f390163j;

    public m(View root) {
        kotlin.jvm.internal.o.g(root, "root");
        this.f390154a = root;
        TextView textView = (TextView) root.findViewById(R.id.eo9);
        this.f390155b = textView;
        TextView textView2 = (TextView) root.findViewById(R.id.eo_);
        this.f390156c = textView2;
        TextView textView3 = (TextView) root.findViewById(R.id.f41121eo4);
        this.f390157d = textView3;
        TextView textView4 = (TextView) root.findViewById(R.id.f41124ep1);
        this.f390158e = textView4;
        this.f390159f = (ViewGroup) root.findViewById(R.id.eo7);
        TextView textView5 = (TextView) root.findViewById(R.id.eo6);
        this.f390160g = textView5;
        this.f390161h = root.findViewById(R.id.eo8);
        this.f390162i = 2;
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        float f16 = (12.0f * displayMetrics.density) / context.getResources().getDisplayMetrics().density;
        textView.setTextSize(1, f16);
        textView2.setTextSize(1, f16);
        textView3.setTextSize(1, f16);
        textView5.setTextSize(1, f16);
        textView4.setVisibility(8);
        textView4.setTextSize(1, f16);
    }

    public final void a(int i16) {
        View view = this.f390154a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveNewBattleAnchorTipWidget$AcceptViewHolder", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveNewBattleAnchorTipWidget$AcceptViewHolder", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void b() {
        int i16 = this.f390162i;
        View view = this.f390154a;
        this.f390156c.setText(i16 == 2 ? this.f390163j == 3 ? view.getContext().getString(R.string.m8r) : view.getContext().getString(R.string.f47569dw4) : view.getContext().getString(R.string.f47567dw1));
    }
}

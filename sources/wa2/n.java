package wa2;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final View f390164a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f390165b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f390166c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f390167d;

    /* renamed from: e, reason: collision with root package name */
    public int f390168e;

    /* renamed from: f, reason: collision with root package name */
    public int f390169f;

    public n(View root) {
        kotlin.jvm.internal.o.g(root, "root");
        this.f390164a = root;
        TextView textView = (TextView) root.findViewById(R.id.eoc);
        this.f390165b = textView;
        TextView textView2 = (TextView) root.findViewById(R.id.eof);
        this.f390166c = textView2;
        TextView textView3 = (TextView) root.findViewById(R.id.eoe);
        this.f390167d = textView3;
        this.f390168e = 2;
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
    }

    public final void a() {
        int i16 = this.f390168e;
        View view = this.f390164a;
        this.f390165b.setText(i16 == 2 ? this.f390169f == 3 ? view.getContext().getString(R.string.m8r) : view.getContext().getString(R.string.f47569dw4) : view.getContext().getString(R.string.f47567dw1));
    }

    public final void b(int i16) {
        View view = this.f390164a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveNewBattleAnchorTipWidget$ApplyViewHolder", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveNewBattleAnchorTipWidget$ApplyViewHolder", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

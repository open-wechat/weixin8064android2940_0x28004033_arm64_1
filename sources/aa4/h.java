package aa4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.widget.dialog.h2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import wq4.ka6;
import wq4.ma6;
import wq4.ym0;

/* loaded from: classes9.dex */
public class h extends h2 {

    /* renamed from: d, reason: collision with root package name */
    public final View f2090d;

    /* renamed from: e, reason: collision with root package name */
    public final Set f2091e;

    /* renamed from: f, reason: collision with root package name */
    public final View f2092f;

    /* renamed from: g, reason: collision with root package name */
    public final View f2093g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f2094h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f2095i;

    /* renamed from: m, reason: collision with root package name */
    public final FlowLayout f2096m;

    /* renamed from: n, reason: collision with root package name */
    public final ym0 f2097n;

    public h(Context context, ma6 ma6Var, g gVar) {
        super(context, R.style.f50142rs);
        this.f2091e = new HashSet();
        ym0 ym0Var = new ym0();
        this.f2097n = ym0Var;
        ym0Var.f415324d = "101";
        ym0Var.f415325e = context.getString(R.string.f49135k02);
        ka6 ka6Var = ma6Var.T;
        if (ka6Var != null) {
            Iterator it = ka6Var.f403010f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ym0 ym0Var2 = (ym0) it.next();
                if (ym0Var2.f415326f) {
                    ym0 ym0Var3 = this.f2097n;
                    ym0Var3.f415324d = ym0Var2.f415324d;
                    ym0Var3.f415325e = ym0Var2.f415325e;
                    ma6Var.T.f403010f.remove(ym0Var2);
                    break;
                }
            }
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d1j, (ViewGroup) null, false);
        this.f2090d = viewInflate;
        this.f2092f = viewInflate.findViewById(R.id.e0o);
        this.f2093g = viewInflate.findViewById(R.id.f40936e10);
        this.f2095i = (TextView) viewInflate.findViewById(R.id.e0l);
        TextView textView = (TextView) viewInflate.findViewById(R.id.osi);
        this.f2094h = textView;
        textView.setOnClickListener(new c(this, gVar));
        this.f2096m = (FlowLayout) viewInflate.findViewById(R.id.e0p);
        Iterator it5 = ma6Var.T.f403010f.iterator();
        while (it5.hasNext()) {
            ym0 ym0Var4 = (ym0) it5.next();
            View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.d1k, (ViewGroup) this.f2096m, false);
            TextView textView2 = (TextView) viewInflate2.findViewById(R.id.e0u);
            textView2.setText(ym0Var4.f415325e);
            textView2.setOnClickListener(new d(this, ym0Var4, textView2, context));
            this.f2096m.addView(viewInflate2);
        }
        this.f2095i.setText(ma6Var.T.f403008d);
        this.f2095i.setOnClickListener(new e(this, ma6Var));
        setContentView(this.f2090d);
        setCanceledOnTouchOutside(true);
        setOnDismissListener(new f(this, gVar));
    }

    public void d(View view, boolean z16, int i16, int i17) {
        super.show();
        int[] iArrA = r.a(view.getContext(), view, this.f2090d, z16);
        if (z16) {
            View view2 = this.f2093g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/widget/FeedbackPopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/widget/FeedbackPopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f2092f;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/widget/FeedbackPopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/widget/FeedbackPopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view4 = this.f2093g;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/widget/FeedbackPopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/topstory/ui/widget/FeedbackPopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = this.f2092f;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/widget/FeedbackPopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/topstory/ui/widget/FeedbackPopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        iArrA[0] = iArrA[0] + i16;
        iArrA[1] = iArrA[1] + i17;
        Window window = getWindow();
        window.setLayout(-2, -2);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        attributes.x = iArrA[0];
        attributes.y = iArrA[1];
        attributes.gravity = 8388659;
        window.setAttributes(attributes);
    }
}

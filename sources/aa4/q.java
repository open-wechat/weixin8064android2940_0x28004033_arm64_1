package aa4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.h2;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ma6;

/* loaded from: classes9.dex */
public class q extends h2 {

    /* renamed from: d, reason: collision with root package name */
    public final View f2112d;

    /* renamed from: e, reason: collision with root package name */
    public final View f2113e;

    /* renamed from: f, reason: collision with root package name */
    public final View f2114f;

    /* renamed from: g, reason: collision with root package name */
    public final View f2115g;

    /* renamed from: h, reason: collision with root package name */
    public final View f2116h;

    public q(Context context, ma6 ma6Var, p pVar) {
        super(context, R.style.f50142rs);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d26, (ViewGroup) null, false);
        this.f2112d = viewInflate;
        this.f2113e = viewInflate.findViewById(R.id.f42347jr0);
        this.f2114f = viewInflate.findViewById(R.id.jrx);
        View viewFindViewById = viewInflate.findViewById(R.id.osj);
        this.f2115g = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.dxu);
        this.f2116h = viewFindViewById2;
        viewFindViewById.setOnClickListener(new l(this, pVar, ma6Var));
        viewFindViewById2.setOnClickListener(new m(this, pVar, ma6Var));
        viewFindViewById2.setOnLongClickListener(new n(this, pVar, ma6Var));
        setContentView(viewInflate);
        setCanceledOnTouchOutside(true);
        setOnDismissListener(new o(this, pVar));
    }

    public void d(View view, boolean z16, int i16, int i17) {
        super.show();
        int[] iArrA = r.a(view.getContext(), view, this.f2112d, z16);
        if (z16) {
            View view2 = this.f2114f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/widget/MorePopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/widget/MorePopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f2113e;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/widget/MorePopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/widget/MorePopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view4 = this.f2114f;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/widget/MorePopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/topstory/ui/widget/MorePopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = this.f2113e;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/widget/MorePopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/topstory/ui/widget/MorePopupWindow", "show", "(Landroid/view/View;ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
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

package hf2;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.i8;
import com.tencent.mm.ui.widget.dialog.v1;
import com.tencent.mm.ui.x2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f261201d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f261202e;

    public q0(y0 y0Var, v1 v1Var) {
        this.f261201d = y0Var;
        this.f261202e = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC$pay$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Activity context = this.f261201d.getContext();
        v1 v1Var = this.f261202e;
        p0 p0Var = new p0(v1Var);
        kotlin.jvm.internal.o.g(context, "context");
        v1 v1Var2 = new v1(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.b2u, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        View viewFindViewById = viewInflate.findViewById(R.id.hcj);
        ((TextView) viewInflate.findViewById(R.id.hcu)).setText(context.getString(R.string.emd));
        View viewFindViewById2 = viewInflate.findViewById(R.id.f42614kr3);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC", "showMemberPayInfoDialog", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC", "showMemberPayInfoDialog", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = (TextView) viewInflate.findViewById(R.id.jfg);
        String string = context.getString(R.string.emk, context.getString(R.string.eml));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add("https://kf.qq.com/touch/product/WXDB_app.html");
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(context.getString(R.string.eml));
        Intent intent = new Intent();
        intent.putExtra("showShare", false);
        intent.putExtra(x2.f199149r, true);
        i8 i8Var = i8.f96776a;
        kotlin.jvm.internal.o.d(textView);
        i8.f(i8Var, context, textView, "Finder.FinderMemberPayUIC", string, arrayList3, arrayList4, null, 64, null);
        viewFindViewById.setOnClickListener(new v0(v1Var2));
        v1Var2.f198628s = new w0(p0Var);
        x0 x0Var = new x0(p0Var);
        Dialog dialog = v1Var2.f198616d;
        if (dialog != null) {
            dialog.setOnCancelListener(x0Var);
        }
        v1Var2.k(viewInflate);
        v1Var2.q();
        v1Var.p(true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC$pay$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package wk2;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class h4 {

    /* renamed from: a, reason: collision with root package name */
    public final View f392902a;

    /* renamed from: b, reason: collision with root package name */
    public final uk2.h1 f392903b;

    /* renamed from: c, reason: collision with root package name */
    public final View f392904c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f392905d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f392906e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f392907f;

    public h4(View root, uk2.h1 shoppingListInternal) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(shoppingListInternal, "shoppingListInternal");
        this.f392902a = root;
        this.f392903b = shoppingListInternal;
        this.f392904c = root.findViewById(R.id.flj);
        this.f392905d = (TextView) root.findViewById(R.id.flk);
        TextView textView = (TextView) root.findViewById(R.id.f41344q43);
        this.f392906e = textView;
        TextView textView2 = (TextView) root.findViewById(R.id.fli);
        h12.f fVar = h12.f.f257991a;
        kotlin.jvm.internal.o.d(textView2);
        fVar.k(textView2, 17.0f, false);
        this.f392907f = textView2;
        textView2.setOnClickListener(new e4(this));
        textView.setOnClickListener(new f4(this));
        String string = root.getContext().getString(R.string.ak_);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = root.getContext().getString(R.string.f47722rv);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2);
        spannableString.setSpan(new ForegroundColorSpan(root.getContext().getResources().getColor(R.color.f35365a5)), 0, spannableString.length(), 17);
        textView.setText(TextUtils.concat(string, spannableString));
        com.tencent.mm.sdk.platformtools.m2.j("ShoppingPanelEmptyHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    public final void a(boolean z16, boolean z17, boolean z18) {
        if (!z16) {
            View view = this.f392904c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelEmptyHolder", "setVisible", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelEmptyHolder", "setVisible", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f392904c;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelEmptyHolder", "setVisible", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelEmptyHolder", "setVisible", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f392907f;
        TextView textView2 = this.f392905d;
        if (!z17) {
            textView2.setVisibility(0);
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        TextView textView3 = this.f392906e;
        if (z18) {
            textView3.setVisibility(0);
            textView2.setVisibility(8);
        } else {
            textView3.setVisibility(8);
            textView2.setVisibility(0);
        }
    }
}

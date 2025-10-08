package p55;

import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f324481d;

    public n(w wVar) {
        this.f324481d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        w wVar = this.f324481d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/pulldown/NestScrollBounceSettingDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            Object value = ((oh5.n) wVar.f324494n).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            x.f324504d = (int) Float.parseFloat(((EditText) value).getText().toString());
            Object value2 = ((oh5.n) wVar.f324495o).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            x.f324505e = (int) Float.parseFloat(((EditText) value2).getText().toString());
            Object value3 = ((oh5.n) wVar.f324497q).getValue();
            kotlin.jvm.internal.o.f(value3, "getValue(...)");
            x.f324503c = (int) Float.parseFloat(((EditText) value3).getText().toString());
            Object value4 = ((oh5.n) wVar.f324496p).getValue();
            kotlin.jvm.internal.o.f(value4, "getValue(...)");
            x.f324502b = (int) Float.parseFloat(((EditText) value4).getText().toString());
            Object value5 = ((oh5.n) wVar.f324498r).getValue();
            kotlin.jvm.internal.o.f(value5, "getValue(...)");
            x.f324501a = Float.parseFloat(((EditText) value5).getText().toString());
        } catch (Throwable unused) {
        }
        wVar.dismiss();
        ie0.a.h(this, "com/tencent/mm/ui/widget/pulldown/NestScrollBounceSettingDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

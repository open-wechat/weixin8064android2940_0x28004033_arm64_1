package t15;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.a3;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class u implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ c0 f360279d;

    public u(c0 c0Var) {
        this.f360279d = c0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/ui/matrix/MatrixOpenGLLeakResultUI$ResultViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        StringBuilder sb6 = new StringBuilder("UI: ");
        c0 c0Var = this.f360279d;
        Object value = ((oh5.n) c0Var.f360246d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        sb6.append((Object) ((TextView) value).getText());
        sb6.append("; TYPE: ");
        Object value2 = ((oh5.n) c0Var.f360247e).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        sb6.append((Object) ((TextView) value2).getText());
        sb6.append("; ID: ");
        Object value3 = ((oh5.n) c0Var.f360248f).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        sb6.append((Object) ((TextView) value3).getText());
        sb6.append("; EglContext: ");
        sb6.append((Object) c0Var.h().getText());
        sb6.append("; java: ");
        sb6.append((Object) c0Var.i().getText());
        sb6.append("; native: ");
        sb6.append((Object) c0Var.j().getText());
        com.tencent.mm.sdk.platformtools.b0.e(sb6.toString());
        co.a.makeText(a3.f181960a, "\u5df2\u590d\u5236", 0).show();
        a.i(true, this, "com/tencent/mm/ui/matrix/MatrixOpenGLLeakResultUI$ResultViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}

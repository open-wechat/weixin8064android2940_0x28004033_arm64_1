package ko1;

import android.view.View;
import android.widget.Button;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Button f292363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f292364e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CleanCacheUI f292365f;

    public p1(Button button, f0 f0Var, CleanCacheUI cleanCacheUI) {
        this.f292363d = button;
        this.f292364e = f0Var;
        this.f292365f = cleanCacheUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheUI$initUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f292364e.d(!kotlin.jvm.internal.o.b(this.f292363d.getTag(), Boolean.TRUE));
        this.f292365f.f90301m.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheUI$initUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

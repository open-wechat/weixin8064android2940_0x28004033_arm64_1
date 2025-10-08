package ko1;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheNewUI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanCacheNewUI f292472d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f292473e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Button f292474f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Button f292475g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Button f292476h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f292477i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(CleanCacheNewUI cleanCacheNewUI, TextView textView, Button button, Button button2, Button button3, View view) {
        super(0);
        this.f292472d = cleanCacheNewUI;
        this.f292473e = textView;
        this.f292474f = button;
        this.f292475g = button2;
        this.f292476h = button3;
        this.f292477i = view;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        boolean z17;
        CleanCacheNewUI cleanCacheNewUI = this.f292472d;
        k0 k0Var = cleanCacheNewUI.f90269e;
        if (k0Var == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        Iterator it = k0Var.f292111d.iterator();
        long j16 = 0;
        while (it.hasNext()) {
            j16 += ((m0) it.next()).f292224d;
        }
        k0 k0Var2 = cleanCacheNewUI.f90269e;
        if (k0Var2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        int size = k0Var2.f292111d.size();
        String string = cleanCacheNewUI.getString(R.string.bom, ho1.l0.b(j16));
        TextView textView = this.f292473e;
        textView.setText(string);
        textView.setVisibility(j16 > 0 ? 0 : 8);
        k0 k0Var3 = cleanCacheNewUI.f90269e;
        if (k0Var3 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        List<m0> list = k0Var3.f292111d;
        if ((list instanceof Collection) && list.isEmpty()) {
            z16 = true;
        } else {
            for (m0 m0Var : list) {
                if (!(m0Var.f292221a < -2 || m0Var.f292223c)) {
                    z16 = false;
                    break;
                }
            }
            z16 = true;
        }
        this.f292474f.setEnabled(!z16);
        k0 k0Var4 = cleanCacheNewUI.f90269e;
        if (k0Var4 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        List<m0> list2 = k0Var4.f292111d;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z17 = false;
        } else {
            for (m0 m0Var2 : list2) {
                if (m0Var2.f292221a >= -2 && (m0Var2.f292223c || m0Var2.f292224d > 0)) {
                    z17 = true;
                    break;
                }
            }
            z17 = false;
        }
        this.f292475g.setEnabled(z17);
        this.f292476h.setEnabled(j16 > 0);
        View view = this.f292477i;
        int i16 = size <= 0 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$initUI$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$initUI$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return oh5.f0.f319900a;
    }
}

package ko1;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f292225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f292226e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CleanCacheUI f292227f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Button f292228g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Button f292229h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f292230i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(f0 f0Var, TextView textView, CleanCacheUI cleanCacheUI, Button button, Button button2, View view) {
        super(0);
        this.f292225d = f0Var;
        this.f292226e = textView;
        this.f292227f = cleanCacheUI;
        this.f292228g = button;
        this.f292229h = button2;
        this.f292230i = view;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        f0 f0Var = this.f292225d;
        long jF = f0Var.f();
        String string = this.f292227f.getString(R.string.bom, ho1.l0.b(jF));
        TextView textView = this.f292226e;
        textView.setText(string);
        boolean[] zArr = f0Var.f291980f;
        int length = zArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                z16 = true;
                break;
            }
            if (!zArr[i16]) {
                z16 = false;
                break;
            }
            i16++;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        Button button = this.f292228g;
        button.setTag(boolValueOf);
        button.setText(z16 ? R.string.aq8 : R.string.f45966hu);
        this.f292229h.setEnabled(jF > 0);
        textView.setVisibility(jF > 0 ? 0 : 8);
        View view = this.f292230i;
        int i17 = f0Var.getGroupCount() <= 0 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheUI$initUI$1", "invoke", "()Ljava/lang/Boolean;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheUI$initUI$1", "invoke", "()Ljava/lang/Boolean;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        button.setEnabled(f0Var.getGroupCount() > 0);
        return Boolean.TRUE;
    }
}

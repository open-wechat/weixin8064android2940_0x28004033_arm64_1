package y62;

import android.widget.TextView;
import java.util.LinkedList;
import wq4.mp3;
import wq4.rx3;

/* loaded from: classes3.dex */
public final class a7 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f430212d;

    public a7(j7 j7Var) {
        this.f430212d = j7Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        LinkedList list;
        mp3 mp3Var;
        rx3 rx3Var = (rx3) obj;
        if (rx3Var == null || rx3Var.getBoolean(8)) {
            return;
        }
        j7 j7Var = this.f430212d;
        if (j7Var.V3(rx3Var)) {
            return;
        }
        LinkedList list2 = rx3Var.getList(2);
        kotlin.jvm.internal.o.f(list2, "getItem_list(...)");
        mp3 mp3Var2 = (mp3) ph5.n0.X(list2);
        if (mp3Var2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j(j7Var.f430970m, "update progress from svr, cur:" + mp3Var2.getInteger(2) + ", target:" + mp3Var2.getInteger(1), null);
            TextView textView = j7Var.F;
            if (textView != null) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(mp3Var2.getInteger(2));
                sb6.append(' ');
                textView.setText(sb6.toString());
            }
            TextView textView2 = j7Var.G;
            if (textView2 != null) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(mp3Var2.getInteger(1));
                sb7.append(' ');
                textView2.setText(sb7.toString());
            }
            rx3 rx3Var2 = j7Var.f430980s;
            if (rx3Var2 == null || (list = rx3Var2.getList(2)) == null || (mp3Var = (mp3) ph5.n0.X(list)) == null) {
                return;
            }
            mp3Var.set(2, Integer.valueOf(mp3Var2.getInteger(2)));
            mp3Var.set(1, Integer.valueOf(mp3Var2.getInteger(1)));
            j7.N3(j7Var, "taskProgressInfo");
        }
    }
}

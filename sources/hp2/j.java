package hp2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.List;
import java.util.Map;
import ph5.c1;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a */
    public static final j f264186a = new j();

    /* renamed from: b */
    public static final Map f264187b = c1.j(new oh5.l(1, Integer.valueOf(R.string.exl)), new oh5.l(2, Integer.valueOf(R.string.csv)), new oh5.l(3, Integer.valueOf(R.string.m11)), new oh5.l(6, Integer.valueOf(R.string.nrt)));

    public final void a(AppCompatActivity activity, List menuData, String str) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(menuData, "menuData");
        boolean z16 = !(str == null || str.length() == 0);
        i1 i1Var = new i1(activity, 1, z16);
        if (z16) {
            i1Var.q(str, 17, 0);
        }
        i1Var.f198461i = new g(menuData, activity);
        i1Var.f198469q = new i(menuData);
        i1Var.f198483x = new h(menuData);
        i1Var.u();
    }
}

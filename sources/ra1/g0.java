package ra1;

import android.view.ContextMenu;
import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;
import tw4.l4;

/* loaded from: classes6.dex */
public final class g0 implements l4 {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f343742a = new g0();

    @Override // tw4.l4
    public final void a(TextView textView, MenuItem menuItem) {
        Objects.toString(menuItem);
        ContextMenu.ContextMenuInfo menuInfo = menuItem.getMenuInfo();
        f1 f1Var = menuInfo instanceof f1 ? (f1) menuInfo : null;
        if (f1Var == null) {
            m2.s("MicroMsg.AppBrand.GridBottomSheetEnhanceLogic", "onAttach, menuInfo is not RawFunctionName2Show", null);
            return;
        }
        kotlin.jvm.internal.o.d(textView);
        if (f1Var.f343739c) {
            textView.post(new s0(textView, f1Var));
        } else {
            textView.setText(f1Var.f343740d);
        }
    }
}

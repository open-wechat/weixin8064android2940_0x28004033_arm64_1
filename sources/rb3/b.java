package rb3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmlist.BaseMvvmListActivity;
import com.tencent.mm.ui.component.UIComponent;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public class b extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    public final a I3() {
        if (!(getActivity() instanceof BaseMvvmListActivity)) {
            return null;
        }
        AppCompatActivity activity = getActivity();
        o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.mvvmlist.BaseMvvmListActivity<T of com.tencent.mm.plugin.mvvmlist.uic.BaseMvvmListUIC>");
        for (UIComponent uIComponent : ((BaseMvvmListActivity) activity).getUiComponents()) {
            boolean z16 = uIComponent instanceof a;
            if (z16) {
                if (z16) {
                    return (a) uIComponent;
                }
                return null;
            }
        }
        return null;
    }
}

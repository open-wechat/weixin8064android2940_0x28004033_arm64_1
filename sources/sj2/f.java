package sj2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class f extends FinderTabUIC {

    /* renamed from: v, reason: collision with root package name */
    public boolean f356799v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f356799v = true;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public IFinderTabProvider K3() {
        return new a(this);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void Y3(int i16) {
        if (this.f356799v) {
            this.f356799v = false;
        } else {
            if (i16 < 0 || i16 >= T3().size()) {
                return;
            }
            boolean z16 = ((po2.i) T3().get(i16)) instanceof b;
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.dse;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        kotlinx.coroutines.l.d(getMainScope(), null, null, new e(this, bundle, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        this.f356799v = true;
    }
}

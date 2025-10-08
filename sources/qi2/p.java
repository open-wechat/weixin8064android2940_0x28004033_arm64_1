package qi2;

import android.content.res.Resources;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.vas.VASCommonFragment;
import pp2.i8;

/* loaded from: classes2.dex */
public final class p extends UIComponent implements i8 {

    /* renamed from: d, reason: collision with root package name */
    public long f337408d;

    /* renamed from: e, reason: collision with root package name */
    public VASCommonFragment f337409e;

    /* renamed from: f, reason: collision with root package name */
    public bo2.q f337410f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f337411g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() throws Resources.NotFoundException {
        bo2.q qVar = this.f337410f;
        if (!(qVar != null ? qVar.isDrawerOpen : false)) {
            return super.onBackPressed();
        }
        if (qVar == null) {
            return true;
        }
        FinderDraggableLayout.b(qVar, false, null, false, null, 15, null);
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f337410f = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}

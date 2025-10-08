package bj2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.ui.component.UIComponent;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q2;

/* loaded from: classes2.dex */
public final class g extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f16495d;

    /* renamed from: e, reason: collision with root package name */
    public List f16496e;

    /* renamed from: f, reason: collision with root package name */
    public q2 f16497f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f16495d = new CopyOnWriteArrayList();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f16495d.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        this.f16495d = new CopyOnWriteArrayList();
    }
}

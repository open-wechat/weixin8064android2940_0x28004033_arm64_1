package f52;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import c75.s0;
import com.tencent.mm.ui.component.UIComponent;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import pp2.p6;

/* loaded from: classes2.dex */
public final class d extends UIComponent implements p6 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f225985d;

    /* renamed from: e, reason: collision with root package name */
    public a f225986e;

    /* renamed from: f, reason: collision with root package name */
    public s0 f225987f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f225985d = new HashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        this.f225985d = new HashMap();
    }
}

package fl3;

import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerFlutterHybridNavigatorDemoUI;

/* loaded from: classes.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFlutterHybridNavigatorDemoUI f231498d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(RepairerFlutterHybridNavigatorDemoUI repairerFlutterHybridNavigatorDemoUI) {
        super(0);
        this.f231498d = repairerFlutterHybridNavigatorDemoUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (FrameLayout) this.f231498d.findViewById(R.id.t6o);
    }
}

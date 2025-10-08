package fl3;

import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPullDownWidgetDemoUI;

/* loaded from: classes.dex */
public final class a5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPullDownWidgetDemoUI f231318d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(RepairerPullDownWidgetDemoUI repairerPullDownWidgetDemoUI) {
        super(0);
        this.f231318d = repairerPullDownWidgetDemoUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (Button) this.f231318d.findViewById(R.id.b1b);
    }
}

package pl3;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class d0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f328177d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f328177d = oh5.h.a(new c0(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.eau;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("TraceInfo");
        hl.g2 g2Var = (hl.g2) ((oh5.n) this.f328177d).getValue();
        if (g2Var.f262646b == null) {
            g2Var.f262646b = (TextView) g2Var.f262645a.findViewById(R.id.u1v);
        }
        g2Var.f262646b.setText(stringExtra);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.addIconOptionMenu(0, R.string.w_, R.raw.actionbar_icon_dark_more, new y(this));
        }
    }
}

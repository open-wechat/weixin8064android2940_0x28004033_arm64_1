package pl3;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes6.dex */
public final class l2 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f328252d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f328252d = oh5.h.a(new k2(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.dxx;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setMMTitle("\u8363\u8000\u98ce\u9669Api\u8c03\u8bd5\u9875\u9762");
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 != null) {
            baseMvvmActivityC32.setBackBtn(new h2(this));
        }
        oh5.g gVar = this.f328252d;
        hl.x1 x1Var = (hl.x1) ((oh5.n) gVar).getValue();
        if (x1Var.f263048c == null) {
            x1Var.f263048c = (Button) x1Var.f263046a.findViewById(R.id.f40687hh4);
        }
        x1Var.f263048c.setOnClickListener(new i2(this));
        hl.x1 x1Var2 = (hl.x1) ((oh5.n) gVar).getValue();
        if (x1Var2.f263047b == null) {
            x1Var2.f263047b = (Button) x1Var2.f263046a.findViewById(R.id.hnl);
        }
        x1Var2.f263047b.setOnClickListener(new j2(this));
    }
}

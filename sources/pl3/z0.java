package pl3;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class z0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f328347d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f328347d = oh5.h.a(new y0(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.eap;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setMMTitle("\u8868\u60c5\u6d88\u606f\u8c03\u8bd5\u9875\u9762");
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 != null) {
            baseMvvmActivityC32.setBackBtn(new w0(this));
        }
        long longExtra = getIntent().getLongExtra("Chat_Msg_Id", 0L);
        String stringExtra = getIntent().getStringExtra("Chat_User");
        if (stringExtra == null) {
            stringExtra = "";
        }
        hl.t1 t1Var = (hl.t1) ((oh5.n) this.f328347d).getValue();
        if (t1Var.f262961b == null) {
            t1Var.f262961b = (Button) t1Var.f262960a.findViewById(R.id.f42609tm4);
        }
        t1Var.f262961b.setOnClickListener(new x0(stringExtra, longExtra, this));
    }
}

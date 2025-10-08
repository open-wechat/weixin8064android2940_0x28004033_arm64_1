package pl3;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class n4 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f328268d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f328268d = oh5.h.a(new m4(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.eaw;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setMMTitle("\u8bed\u97f3\u6d88\u606f\u8c03\u8bd5\u9875\u9762");
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 != null) {
            baseMvvmActivityC32.setBackBtn(new k4(this));
        }
        long longExtra = getIntent().getLongExtra("Chat_Msg_Id", 0L);
        String stringExtra = getIntent().getStringExtra("Chat_User");
        if (stringExtra == null) {
            stringExtra = "";
        }
        hl.k2 k2Var = (hl.k2) ((oh5.n) this.f328268d).getValue();
        if (k2Var.f262757b == null) {
            k2Var.f262757b = (Button) k2Var.f262756a.findViewById(R.id.f42609tm4);
        }
        k2Var.f262757b.setOnClickListener(new l4(stringExtra, longExtra, this));
    }
}

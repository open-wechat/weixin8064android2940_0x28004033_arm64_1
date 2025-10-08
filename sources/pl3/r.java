package pl3;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class r extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f328294d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f328294d = oh5.h.a(new q(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.eak;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setMMTitle("AppMsg\u6d88\u606f\u8c03\u8bd5\u9875\u9762");
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 != null) {
            baseMvvmActivityC32.setBackBtn(new o(this));
        }
        long longExtra = getIntent().getLongExtra("Chat_Msg_Id", 0L);
        String stringExtra = getIntent().getStringExtra("Chat_User");
        if (stringExtra == null) {
            stringExtra = "";
        }
        hl.o1 o1Var = (hl.o1) ((oh5.n) this.f328294d).getValue();
        if (o1Var.f262840b == null) {
            o1Var.f262840b = (Button) o1Var.f262839a.findViewById(R.id.f42609tm4);
        }
        o1Var.f262840b.setOnClickListener(new p(stringExtra, longExtra, this));
    }
}

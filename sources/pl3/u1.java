package pl3;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class u1 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f328314d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f328314d = oh5.h.a(new t1(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.eaq;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setMMTitle("\u6587\u4ef6\u6d88\u606f\u8c03\u8bd5\u9875\u9762");
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 != null) {
            baseMvvmActivityC32.setBackBtn(new r1(this));
        }
        long longExtra = getIntent().getLongExtra("Chat_Msg_Id", 0L);
        String stringExtra = getIntent().getStringExtra("Chat_User");
        if (stringExtra == null) {
            stringExtra = "";
        }
        hl.v1 v1Var = (hl.v1) ((oh5.n) this.f328314d).getValue();
        if (v1Var.f263017b == null) {
            v1Var.f263017b = (Button) v1Var.f263016a.findViewById(R.id.f42609tm4);
        }
        v1Var.f263017b.setOnClickListener(new s1(stringExtra, longExtra, this));
    }
}

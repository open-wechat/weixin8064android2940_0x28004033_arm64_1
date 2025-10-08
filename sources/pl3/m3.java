package pl3;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class m3 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f328260d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f328260d = oh5.h.a(new l3(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.eat;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setMMTitle("\u804a\u5929\u8bb0\u5f55\u6d88\u606f\u8c03\u8bd5\u9875\u9762");
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 != null) {
            baseMvvmActivityC32.setBackBtn(new j3(this));
        }
        long longExtra = getIntent().getLongExtra("Chat_Msg_Id", 0L);
        String stringExtra = getIntent().getStringExtra("Chat_User");
        if (stringExtra == null) {
            stringExtra = "";
        }
        hl.e2 e2Var = (hl.e2) ((oh5.n) this.f328260d).getValue();
        if (e2Var.f262605b == null) {
            e2Var.f262605b = (Button) e2Var.f262604a.findViewById(R.id.t6t);
        }
        e2Var.f262605b.setOnClickListener(new k3(stringExtra, longExtra, this));
    }
}

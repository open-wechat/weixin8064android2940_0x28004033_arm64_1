package pl3;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.storage.i8;

/* loaded from: classes3.dex */
public final class s2 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f328308d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f328308d = oh5.h.a(new r2(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.dw7;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setMMTitle("\u56fe\u7247\u6d88\u606f\u8c03\u8bd5\u9875\u9762");
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 != null) {
            baseMvvmActivityC32.setBackBtn(new m2(this));
        }
        long longExtra = getIntent().getLongExtra("Chat_Msg_Id", 0L);
        String stringExtra = getIntent().getStringExtra("Chat_User");
        if (stringExtra == null) {
            stringExtra = "";
        }
        i8 i8VarK = sn0.g0.U0.k(stringExtra, longExtra);
        oh5.g gVar = this.f328308d;
        hl.z1 z1Var = (hl.z1) ((oh5.n) gVar).getValue();
        if (z1Var.f263081b == null) {
            z1Var.f263081b = (Button) z1Var.f263080a.findViewById(R.id.s8j);
        }
        z1Var.f263081b.setOnClickListener(new n2(i8VarK, this, longExtra));
        hl.z1 z1Var2 = (hl.z1) ((oh5.n) gVar).getValue();
        if (z1Var2.f263082c == null) {
            z1Var2.f263082c = (Button) z1Var2.f263080a.findViewById(R.id.rqt);
        }
        z1Var2.f263082c.setOnClickListener(new o2(i8VarK, this, longExtra));
        hl.z1 z1Var3 = (hl.z1) ((oh5.n) gVar).getValue();
        if (z1Var3.f263084e == null) {
            z1Var3.f263084e = (Button) z1Var3.f263080a.findViewById(R.id.f42299ry1);
        }
        z1Var3.f263084e.setOnClickListener(new p2(i8VarK, this, longExtra));
        hl.z1 z1Var4 = (hl.z1) ((oh5.n) gVar).getValue();
        if (z1Var4.f263083d == null) {
            z1Var4.f263083d = (Button) z1Var4.f263080a.findViewById(R.id.rdp);
        }
        z1Var4.f263083d.setOnClickListener(new q2(i8VarK, this, longExtra));
    }
}

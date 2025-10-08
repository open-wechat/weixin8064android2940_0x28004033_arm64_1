package th1;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class c2 extends ob3.n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // ob3.n
    public ft4.a I3() {
        boolean booleanExtra = getIntent().getBooleanExtra("contactListShowSize", false);
        String stringExtra = getIntent().getStringExtra("titile");
        if (stringExtra == null) {
            stringExtra = "";
        }
        b2 b2Var = new b2(stringExtra, booleanExtra, getIntent().getIntExtra("contactListSortType", 0), getIntent().getLongExtra("reportPageId", 999L));
        String[] stringArrayExtra = getIntent().getStringArrayExtra("already_select_contact");
        if (stringArrayExtra != null) {
            ph5.h0.v(b2Var.f364427n, stringArrayExtra);
        }
        return b2Var;
    }
}

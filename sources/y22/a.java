package y22;

import androidx.appcompat.app.AppCompatActivity;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class a extends b22.d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // b22.d
    public z12.g L3() {
        return new w22.b((vr2) this.f11289d, getActivity());
    }

    @Override // b22.d
    public String M3() {
        String string;
        String stringExtra = getIntent().getStringExtra("key_topic_title");
        if (stringExtra == null) {
            stringExtra = "";
        }
        vr2 vr2Var = (vr2) this.f11289d;
        if (vr2Var != null && (string = vr2Var.getString(0)) != null) {
            stringExtra = string;
        }
        return "#".concat(stringExtra);
    }
}

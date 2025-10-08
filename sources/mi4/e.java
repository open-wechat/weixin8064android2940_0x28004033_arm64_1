package mi4;

import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import ci4.m;
import ci4.q;
import com.tencent.mm.R;
import ji4.a0;
import ki4.z;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class e extends q {

    /* renamed from: b */
    public final z f305564b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(z data) {
        super(m.f23931q);
        o.g(data, "data");
        this.f305564b = data;
    }

    @Override // ci4.j
    public int a() {
        return 1;
    }

    @Override // ci4.n
    public void b(h3 holder) {
        TextView textViewH;
        TextView textViewH2;
        TextView textViewH3;
        TextView textViewH4;
        o.g(holder, "holder");
        a0 a0Var = holder instanceof a0 ? (a0) holder : null;
        if (!this.f305564b.f290476c) {
            textViewH = a0Var != null ? a0Var.h() : null;
            if (textViewH != null) {
                textViewH.setClickable(false);
            }
            if (a0Var == null || (textViewH2 = a0Var.h()) == null) {
                return;
            }
            textViewH2.setTextColor(0);
            return;
        }
        textViewH = a0Var != null ? a0Var.h() : null;
        if (textViewH != null) {
            textViewH.setClickable(true);
        }
        if (a0Var != null && (textViewH4 = a0Var.h()) != null) {
            textViewH4.setTextColor(a0Var.itemView.getResources().getColor(R.color.a5));
        }
        if (a0Var == null || (textViewH3 = a0Var.h()) == null) {
            return;
        }
        textViewH3.setOnClickListener(new d(this));
    }

    @Override // gi4.g
    public String v() {
        return this.f305564b.v();
    }

    @Override // gi4.g
    public void w() {
        this.f305564b.w();
    }
}

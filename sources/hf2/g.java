package hf2;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import wq4.jn0;

/* loaded from: classes2.dex */
public class g extends b22.d {
    public String B;
    public View C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.B = "";
    }

    @Override // b22.d
    public void K3(AppBarLayout view, float f16) {
        kotlin.jvm.internal.o.g(view, "view");
        super.K3(view, f16);
        float fAbs = Math.abs(f16) / view.getTotalScrollRange();
        if (fAbs < 0.95d) {
            View view2 = this.C;
            if (view2 != null) {
                view2.setBackgroundColor(getActivity().getResources().getColor(R.color.a9e));
                return;
            }
            return;
        }
        int i16 = (int) (fAbs * 255);
        View view3 = this.C;
        if (view3 != null) {
            view3.setBackgroundColor(gk.a(this.f11256w, i16));
        }
    }

    @Override // b22.d
    public z12.g L3() {
        return new e(this, getActivity(), this.B);
    }

    @Override // b22.d
    public String M3() {
        jn0 jn0Var = (jn0) this.f11289d;
        String str = jn0Var != null ? jn0Var.f402547e : null;
        return str == null ? "" : str;
    }

    @Override // b22.d, b22.q, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("key_author_finder_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.B = stringExtra;
        this.C = findViewById(R.id.nvf);
        findViewById(R.id.roi).setOnClickListener(new f(this));
    }
}

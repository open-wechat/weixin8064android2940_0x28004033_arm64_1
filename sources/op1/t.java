package op1;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class t extends l {
    public t(View view, vp1.z zVar) {
        super(view, zVar);
        this.f321307i.setVisibility(0);
        this.f321304f.setVisibility(8);
        this.f321312q.setVisibility(8);
        this.f321307i.setTag(this);
        this.f321307i.setOnClickListener(this.f321318w);
    }

    @Override // op1.a
    public int h() {
        return 0;
    }

    @Override // op1.l, op1.a
    public void i(qp1.a aVar, int i16, int i17) {
        this.f321310o.setImageResource(R.raw.msg_state_fail_resend);
        s.e.a(aVar);
        throw null;
    }
}

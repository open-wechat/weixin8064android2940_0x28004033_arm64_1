package gh3;

import com.tencent.mm.R;
import xp4.k0;

/* loaded from: classes7.dex */
public class y implements k0 {

    /* renamed from: a */
    public final /* synthetic */ boolean f247202a;

    /* renamed from: b */
    public final /* synthetic */ a0 f247203b;

    /* renamed from: c */
    public final /* synthetic */ d0 f247204c;

    public y(d0 d0Var, boolean z16, a0 a0Var) {
        this.f247204c = d0Var;
        this.f247202a = z16;
        this.f247203b = a0Var;
    }

    @Override // xp4.p3
    public void onFinish() {
        boolean z16 = this.f247202a;
        a0 a0Var = this.f247203b;
        if (!z16) {
            a0Var.f247129i.setTextColor(this.f247204c.B.getContext().getResources().getColor(R.color.ab0));
            a0Var.f247129i.setBackgroundResource(R.drawable.gv);
        }
        a0Var.f247130j.setVisibility(0);
    }

    @Override // xp4.p3
    public void onStart() {
    }
}

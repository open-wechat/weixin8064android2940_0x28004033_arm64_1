package pm1;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.ui.MMActivity;
import gm1.t0;

/* loaded from: classes13.dex */
public class m {

    /* renamed from: a */
    public final MMActivity f328760a;

    /* renamed from: b */
    public View f328761b;

    /* renamed from: c */
    public nm1.f f328762c;

    /* renamed from: d */
    public ImageView f328763d;

    /* renamed from: e */
    public LinearLayout f328764e;

    /* renamed from: f */
    public LinearLayout f328765f;

    /* renamed from: g */
    public TextView f328766g;

    public m(MMActivity mMActivity, View view) {
        this.f328760a = mMActivity;
    }

    public void a() {
        Integer num = (Integer) t0.ga().a("key_share_card_show_type");
        if (num == null) {
            num = 0;
        }
        nm1.f fVar = this.f328762c;
        if (fVar != null && fVar.k() && ((num.intValue() == 1 || num.intValue() == 4) && nm1.f.c())) {
            this.f328766g.setVisibility(0);
            this.f328764e.setVisibility(8);
            this.f328765f.setVisibility(8);
            return;
        }
        this.f328766g.setVisibility(8);
        nm1.f fVar2 = this.f328762c;
        if (fVar2 == null) {
            this.f328764e.setVisibility(8);
            this.f328765f.setVisibility(8);
            return;
        }
        fVar2.k();
        this.f328762c.l();
        if (!this.f328762c.k() || !this.f328762c.l()) {
            this.f328764e.setVisibility(0);
            this.f328765f.setVisibility(8);
        } else if (this.f328762c.k() && this.f328762c.l()) {
            this.f328764e.setVisibility(8);
            this.f328765f.setVisibility(8);
        }
    }
}

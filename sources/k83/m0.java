package k83;

import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;

/* loaded from: classes12.dex */
public final class m0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f287501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f287502e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f287503f;

    public m0(a1 a1Var, ImageView imageView, TextView textView) {
        this.f287501d = a1Var;
        this.f287502e = imageView;
        this.f287503f = textView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Integer num = (Integer) obj;
        boolean zGa = ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).ga(com.tencent.mm.plugin.multitalk.model.e3.ga().f342963o.a());
        a1 a1Var = this.f287501d;
        a1Var.G = zGa;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "speakeron btn state: " + num + ", " + a1Var.G, null);
        a1Var.H.a();
        boolean z16 = a1Var.G;
        TextView textView = this.f287503f;
        ImageView imageView = this.f287502e;
        if (z16) {
            imageView.setActivated(true);
            imageView.setSelected(true);
            com.tencent.mm.plugin.multitalk.model.e3.ga().f342963o.getClass();
            String str = ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).fa().f284105b;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "speakeron btn state: " + str, null);
            textView.setText(str);
            imageView.setContentDescription(str);
            return;
        }
        imageView.setActivated(false);
        MultiTalkMainUI multiTalkMainUI = a1Var.f287265d;
        if (num != null && num.intValue() == 1) {
            imageView.setSelected(true);
            textView.setText(R.string.f48406h30);
            imageView.setContentDescription(multiTalkMainUI.getString(R.string.f48406h30));
        } else {
            imageView.setSelected(false);
            textView.setText(R.string.h2z);
            imageView.setContentDescription(multiTalkMainUI.getString(R.string.h2z));
        }
    }
}

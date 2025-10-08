package dh3;

import android.view.View;
import com.tencent.mm.plugin.radar.ui.RadarMemberView;
import com.tencent.mm.plugin.radar.ui.RadarViewController;
import java.util.ArrayList;
import wq4.n65;

/* loaded from: classes13.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RadarMemberView f211534d;

    /* renamed from: e */
    public final /* synthetic */ n65 f211535e;

    public i(RadarMemberView radarMemberView, n65 n65Var) {
        this.f211534d = radarMemberView;
        this.f211535e = n65Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e eVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/radar/ui/RadarMemberView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RadarMemberView radarMemberView = this.f211534d;
        if (radarMemberView.getState() == null || (eVar = radarMemberView.f145771v) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/radar/ui/RadarMemberView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (eVar != null) {
            ch3.e state = radarMemberView.getState();
            w0 w0Var = (w0) eVar;
            n65 member = this.f211535e;
            kotlin.jvm.internal.o.g(member, "member");
            String str = member.f405437d;
            if (str == null && (str = member.f405441h) == null) {
                str = "";
            }
            int i16 = state == null ? -1 : r0.f211567a[state.ordinal()];
            RadarViewController radarViewController = w0Var.f211587a;
            if (i16 == 1) {
                ((fr.a) ((gr.k) bv4.n0.c(gr.k.class))).da(radarViewController.getContext(), new t0(radarViewController, str, member, state));
            } else if (i16 == 2) {
                ((fr.a) ((gr.k) bv4.n0.c(gr.k.class))).da(radarViewController.getContext(), new v0(radarViewController, str, member, state));
            }
        }
        radarMemberView.c();
        ie0.a.h(this, "com/tencent/mm/plugin/radar/ui/RadarMemberView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

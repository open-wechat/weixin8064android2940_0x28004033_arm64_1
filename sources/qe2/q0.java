package qe2;

import android.view.View;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import java.util.ArrayList;
import md2.j4;
import wq4.pr1;
import wq4.uc0;

/* loaded from: classes3.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pr1 f336234d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f336235e;

    public q0(pr1 pr1Var, v0 v0Var) {
        this.f336234d = pr1Var;
        this.f336235e = v0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryAudienceUIC$setClaim$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j11.w0 w0Var = new j11.w0();
        uc0 uc0Var = new uc0();
        com.tencent.mm.protobuf.g byteString = this.f336234d.getByteString(7);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            uc0Var = null;
        } else {
            try {
                uc0Var.parseFrom(bArrG);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (uc0Var == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryAudienceUIC$setClaim$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String string = uc0Var.getString(13);
        if (string == null) {
            string = "";
        }
        w0Var.f275950a = string;
        String string2 = uc0Var.getString(14);
        w0Var.f275960f = string2 != null ? string2 : "";
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryAudienceUIC", "jump order detail username = " + w0Var.f275950a + ", path = " + w0Var.f275960f, null);
        w0Var.f275967k = com.tencent.mm.plugin.appbrand.jsapi.contact.u0.CTRL_INDEX;
        ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
        w0Var.f275954c = j4.f304079a.x();
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(this.f336235e.getContext(), w0Var);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryAudienceUIC$setClaim$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

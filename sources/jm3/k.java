package jm3;

import android.view.View;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.ringtone.uic.y1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;

/* loaded from: classes9.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMAnimateView f281282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f281283e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f281284f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f281285g;

    public k(MMAnimateView mMAnimateView, y1 y1Var, h0 h0Var, di5.p pVar) {
        this.f281282d = mMAnimateView;
        this.f281283e = y1Var;
        this.f281284f = h0Var;
        this.f281285g = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MMAnimateView mMAnimateView = this.f281282d;
        mMAnimateView.y();
        mMAnimateView.t();
        y1 y1Var = this.f281283e;
        if (y1Var != null) {
            m2.j("MicroMsg.RingtonePlayUIC", "release", null);
            xl3.o oVar = y1Var.f149217b;
            oVar.D3();
            ((g3) oVar.f424734g).i(new xl3.f(0L, null, 3));
            oVar.A3();
            q2 q2Var = oVar.f424740p;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            y0.e(y1Var.f149216a, null, 1, null);
        }
        ((o3) this.f281284f.f292782d).z();
        di5.p pVar = this.f281285g;
        if (pVar != null) {
            pVar.invoke(Boolean.FALSE, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

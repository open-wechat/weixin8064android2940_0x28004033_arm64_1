package jm3;

import android.view.View;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.ringtone.uic.y1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.m3;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;

/* loaded from: classes9.dex */
public final class m implements m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f281303a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMAnimateView f281304b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y1 f281305c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f281306d;

    public m(View view, MMAnimateView mMAnimateView, y1 y1Var, di5.p pVar) {
        this.f281303a = view;
        this.f281304b = mMAnimateView;
        this.f281305c = y1Var;
        this.f281306d = pVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        View view = this.f281303a;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$8", "dismiss", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$8", "dismiss", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        MMAnimateView mMAnimateView = this.f281304b;
        mMAnimateView.y();
        mMAnimateView.t();
        y1 y1Var = this.f281305c;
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
        di5.p pVar = this.f281306d;
        if (pVar != null) {
            pVar.invoke(Boolean.FALSE, 0);
        }
    }
}

package dh3;

import android.os.Message;
import android.view.View;
import com.tencent.mm.plugin.radar.ui.RadarMemberView;
import com.tencent.mm.plugin.radar.ui.RadarViewController;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Collections;
import wq4.n65;

/* loaded from: classes13.dex */
public final class h extends q3 {

    /* renamed from: a */
    public final /* synthetic */ RadarMemberView f211532a;

    public h(RadarMemberView radarMemberView) {
        this.f211532a = radarMemberView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        String str;
        kotlin.jvm.internal.o.g(msg, "msg");
        int i16 = msg.what;
        int i17 = RadarMemberView.B;
        RadarMemberView radarMemberView = this.f211532a;
        if (i16 == 0) {
            radarMemberView.f(radarMemberView.getMember(), radarMemberView.getState());
            return;
        }
        if (i16 == 1) {
            radarMemberView.setVisibility(4);
            radarMemberView.e();
            View view = radarMemberView.f145756d;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/radar/ui/RadarMemberView$handler$1", "handleMessage", "(Landroid/os/Message;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/radar/ui/RadarMemberView$handler$1", "handleMessage", "(Landroid/os/Message;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            e eVar = radarMemberView.f145771v;
            if (eVar != null) {
                n65 member = radarMemberView.getMember();
                ch3.e state = radarMemberView.getState();
                w0 w0Var = (w0) eVar;
                if (member != null) {
                    str = member.f405437d;
                    if (str == null && (str = member.f405441h) == null) {
                        str = "";
                    }
                } else {
                    str = null;
                }
                RadarViewController radarViewController = w0Var.f211587a;
                p0 p0Var = radarViewController.f145829q;
                if (p0Var == null) {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
                View view2 = (View) p0Var.f211563j.get(str);
                if (view2 != null) {
                    Object tag = view2.getTag();
                    kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.radar.ui.RadarViewController.RadarSearchAdapter.ViewHolder");
                    o0 o0Var = (o0) tag;
                    if (state != ch3.e.f23822d) {
                        o0Var.f211553c.c();
                    }
                }
                radarViewController.getWaveView().a();
            }
        }
    }
}

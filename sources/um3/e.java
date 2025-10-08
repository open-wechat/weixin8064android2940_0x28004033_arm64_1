package um3;

import android.view.View;
import com.tencent.mm.autogen.events.RtosWatchGetQuickReplyEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.gs;
import java.util.ArrayList;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final e f374344d = new e();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/rtos/ui/RepairerRtosWatchUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.Rtos.RepairerRtosWatchUI", "save quick reply.", null);
        RtosWatchGetQuickReplyEvent rtosWatchGetQuickReplyEvent = new RtosWatchGetQuickReplyEvent();
        rtosWatchGetQuickReplyEvent.e();
        gs gsVar = rtosWatchGetQuickReplyEvent.f52063g;
        m2.j("MicroMsg.Rtos.RepairerRtosWatchUI", gsVar.f212958a, null);
        m2.j("MicroMsg.Rtos.RepairerRtosWatchUI", gsVar.f212959b, null);
        m2.j("MicroMsg.Rtos.RepairerRtosWatchUI", new JSONArray(gsVar.f212959b).toString(), null);
        ie0.a.h(this, "com/tencent/mm/plugin/rtos/ui/RepairerRtosWatchUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

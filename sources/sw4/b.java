package sw4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import nt0.n8;

/* loaded from: classes7.dex */
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f359427d;

    public b(c cVar) {
        this.f359427d = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/banner/ChattingMonitoredBanner$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.ChattingMonitoredBanner", "hy: user required close the banner", null);
        c cVar = this.f359427d;
        e.m(cVar.f359429e.f359430d, 2);
        n8.b().n().c(pt0.c.Main);
        n8.b().n().c(pt0.c.Chatting);
        cVar.f359429e.f359430d.l(8);
        ie0.a.h(this, "com/tencent/mm/ui/banner/ChattingMonitoredBanner$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

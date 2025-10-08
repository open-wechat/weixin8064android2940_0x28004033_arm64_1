package tm1;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import wq4.rr;

/* loaded from: classes13.dex */
public class f extends m {

    /* renamed from: b, reason: collision with root package name */
    public View f365771b;

    @Override // tm1.m
    public void c() {
    }

    @Override // tm1.m
    public void d(int i16) {
        View view = this.f365771b;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAnnoucementView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardAnnoucementView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // tm1.m
    public void e() {
        cm1.j jVar = ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).E;
        rr rrVar = jVar.x0().I;
        if (rrVar != null) {
            m2.j("MicroMsg.CardAnnoucementView", "card tp annoucement  endtime: " + rrVar.f409232g, null);
            m2.j("MicroMsg.CardAnnoucementView", "card tp annoucement  text: " + rrVar.f409230e, null);
            m2.j("MicroMsg.CardAnnoucementView", "card tp annoucement  thumb_url: " + rrVar.f409234i, null);
        }
        if (rrVar != null && !TextUtils.isEmpty(rrVar.f409230e) && jVar.m()) {
            if (this.f365771b == null) {
                this.f365771b = ((ViewStub) b(R.id.b7r)).inflate();
            }
            ((TextView) this.f365771b.findViewById(R.id.lcr)).setText(rrVar.f409230e);
            this.f365771b.setOnClickListener(((com.tencent.mm.plugin.card.ui.b0) this.f365826a).X);
            return;
        }
        View view = this.f365771b;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAnnoucementView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardAnnoucementView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}

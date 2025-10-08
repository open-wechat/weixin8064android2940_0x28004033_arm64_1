package t35;

import android.view.View;
import bv4.n0;
import com.tencent.mm.ui.report.g0;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u35.f f360698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f360699e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f360700f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ yi0.a f360701g;

    public n(u35.f fVar, String str, p pVar, yi0.a aVar) {
        this.f360698d = fVar;
        this.f360699e = str;
        this.f360700f = pVar;
        this.f360701g = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tipsbar/convert/LiveTipsBarConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f360698d.f369713e = 3;
        g0 g0Var = g0.f196499a;
        String hostRoomId = this.f360699e;
        kotlin.jvm.internal.o.f(hostRoomId, "$hostRoomId");
        p pVar = this.f360700f;
        List list = pVar.f360705g.f378093f;
        long size = list != null ? ((LinkedList) list).size() : 0;
        yi0.d dVar = (yi0.d) this.f360701g;
        g0Var.b(hostRoomId, size, String.valueOf(dVar.field_liveId), 3L, System.currentTimeMillis());
        ((yi0.e) ((n40.k) ((o40.i) n0.c(o40.i.class))).aa()).G0(dVar.field_liveId);
        pVar.f360705g.k0();
        ie0.a.h(this, "com/tencent/mm/ui/tipsbar/convert/LiveTipsBarConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

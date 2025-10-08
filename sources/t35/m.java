package t35;

import android.view.View;
import c75.s0;
import com.tencent.mm.ui.LiveTalkRoomTipsBar;
import com.tencent.mm.ui.report.g0;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f360694d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f360695e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yi0.a f360696f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s0 f360697g;

    public m(String str, p pVar, yi0.a aVar, s0 s0Var) {
        this.f360694d = str;
        this.f360695e = pVar;
        this.f360696f = aVar;
        this.f360697g = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tipsbar/convert/LiveTipsBarConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g0 g0Var = g0.f196499a;
        String hostRoomId = this.f360694d;
        kotlin.jvm.internal.o.f(hostRoomId, "$hostRoomId");
        List list = this.f360695e.f360705g.f378093f;
        long size = list != null ? ((LinkedList) list).size() : 0;
        yi0.a aVar = this.f360696f;
        g0Var.b(hostRoomId, size, String.valueOf(((yi0.d) aVar).field_liveId), 4L, System.currentTimeMillis());
        LiveTalkRoomTipsBar.b(aVar, this.f360697g.f20431e);
        ie0.a.h(this, "com/tencent/mm/ui/tipsbar/convert/LiveTipsBarConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package tz4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.l5;
import com.tencent.mm.ui.chatting.viewitems.cq;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cq f368453d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f368454e;

    public f(cq cqVar, nx4.c cVar) {
        this.f368453d = cqVar;
        this.f368454e = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/asyncitem/ChattingItemText$ChattingItemTextFrom$filling$11$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cq cqVar = this.f368453d;
        m2.j("MicroMsg.ChattingItemTextFrom", "sourceTV click msgId:%s", cqVar.f190748b.getTag(R.id.bon));
        Object tag = cqVar.f190748b.getTag(R.id.rfh);
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.String");
        Object tag2 = cqVar.f190748b.getTag(R.id.bon);
        kotlin.jvm.internal.o.e(tag2, "null cannot be cast to non-null type kotlin.Long");
        long jLongValue = ((Long) tag2).longValue();
        l5.j(this.f368454e, (String) tag, jLongValue, 1);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/asyncitem/ChattingItemText$ChattingItemTextFrom$filling$11$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

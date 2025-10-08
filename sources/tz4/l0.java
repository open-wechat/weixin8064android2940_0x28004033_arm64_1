package tz4;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.viewitems.cq;

/* loaded from: classes7.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f368478d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(nx4.c cVar) {
        super(1);
        this.f368478d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        cq holder = (cq) obj;
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = holder.f190762p;
        nx4.c cVar = this.f368478d;
        textView.setText(cVar.q().getString(R.string.fsw));
        holder.f190762p.setVisibility(0);
        holder.f190762p.setOnClickListener(new k0(holder, cVar));
        p0.f368497a.a(cVar, holder);
        return oh5.f0.f319900a;
    }
}

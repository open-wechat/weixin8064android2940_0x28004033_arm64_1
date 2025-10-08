package tz4;

import com.tencent.mm.R;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.cq;
import com.tencent.mm.ui.chatting.viewitems.iq;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f368444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f368445e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(i8 i8Var, nx4.c cVar) {
        super(1);
        this.f368444d = i8Var;
        this.f368445e = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        cq it = (cq) obj;
        kotlin.jvm.internal.o.g(it, "it");
        MMNeat7extView mMNeat7extView = it.f190748b;
        i8 i8Var = this.f368444d;
        mMNeat7extView.setTag(R.id.bon, Long.valueOf(i8Var.getMsgId()));
        it.f190748b.setTag(R.id.rfh, i8Var.V0());
        it.f190748b.setTag(R.id.bom, Boolean.TRUE);
        it.f190748b.setMaxLines(Integer.MAX_VALUE);
        it.f190748b.setTag(new iq(i8Var, this.f368445e.B(), it, null));
        return oh5.f0.f319900a;
    }
}

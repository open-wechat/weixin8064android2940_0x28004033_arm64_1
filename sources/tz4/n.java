package tz4;

import com.tencent.mm.R;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.cq;
import com.tencent.mm.ui.chatting.viewitems.iq;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ u f368488d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f368489e;

    /* renamed from: f */
    public final /* synthetic */ i8 f368490f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(u uVar, nx4.c cVar, i8 i8Var) {
        super(1);
        this.f368488d = uVar;
        this.f368489e = cVar;
        this.f368490f = i8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        cq it = (cq) obj;
        kotlin.jvm.internal.o.g(it, "it");
        u uVar = this.f368488d;
        nx4.c cVar = this.f368489e;
        uVar.f191522s = cVar;
        MMNeat7extView mMNeat7extView = it.f190748b;
        i8 i8Var = this.f368490f;
        mMNeat7extView.setTag(R.id.bon, Long.valueOf(i8Var.getMsgId()));
        it.f190748b.setTag(R.id.rfh, i8Var.V0());
        it.f190748b.setTag(R.id.bom, Boolean.TRUE);
        it.f190748b.setTag(new iq(i8Var, cVar.B(), it, null));
        return oh5.f0.f319900a;
    }
}

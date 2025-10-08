package tz4;

import com.tencent.mm.ui.chatting.viewitems.cq;
import com.tencent.mm.ui.chatting.viewitems.gp;
import com.tencent.mm.ui.chatting.viewitems.iq;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ nx4.c f368527d;

    /* renamed from: e */
    public final /* synthetic */ int f368528e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f368529f;

    /* renamed from: g */
    public final /* synthetic */ boolean f368530g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(nx4.c cVar, int i16, kotlin.jvm.internal.h0 h0Var, boolean z16) {
        super(1);
        this.f368527d = cVar;
        this.f368528e = i16;
        this.f368529f = h0Var;
        this.f368530g = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Exception {
        cq it = (cq) obj;
        kotlin.jvm.internal.o.g(it, "it");
        CharSequence charSequence = (CharSequence) this.f368529f.f292782d;
        MMNeat7extView mMNeat7extView = it.f190748b;
        int i16 = this.f368528e;
        boolean z16 = this.f368530g;
        iq iqVar = (iq) mMNeat7extView.getTag();
        com.tencent.mm.ui.chatting.viewitems.a0.m(i16, charSequence, mMNeat7extView, z16, iqVar != null ? iqVar.f180291a : null, new gp(this.f368527d, iqVar));
        return oh5.f0.f319900a;
    }
}

package g32;

import com.tencent.mm.autogen.events.FinderStreamReRankEvent;
import dl.ed;
import java.util.LinkedList;
import wq4.vo2;

/* loaded from: classes2.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i3 f235478d;

    /* renamed from: e */
    public final /* synthetic */ vo2 f235479e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(i3 i3Var, vo2 vo2Var) {
        super(0);
        this.f235478d = i3Var;
        this.f235479e = vo2Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderStreamReRankEvent finderStreamReRankEvent = new FinderStreamReRankEvent();
        LinkedList linkedList = this.f235478d.f235501t;
        ed edVar = finderStreamReRankEvent.f51671g;
        edVar.f212698a = linkedList;
        edVar.f212699b = this.f235479e;
        finderStreamReRankEvent.e();
        return oh5.f0.f319900a;
    }
}

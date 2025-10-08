package l52;

import com.tencent.mm.autogen.events.MultiTalkStatusEvent;

/* loaded from: classes12.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f295918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiTalkStatusEvent f295919e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(q qVar, MultiTalkStatusEvent multiTalkStatusEvent) {
        super(0);
        this.f295918d = qVar;
        this.f295919e = multiTalkStatusEvent;
    }

    @Override // di5.a
    public Object invoke() {
        if (rg0.j1.a()) {
            q qVar = this.f295918d;
            if (qVar.B1() && this.f295919e.f51851g.f212501a) {
                qVar.w2();
            }
        }
        return oh5.f0.f319900a;
    }
}

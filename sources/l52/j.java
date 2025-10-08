package l52;

import com.tencent.mm.autogen.events.MultiTalkActionEvent;

/* loaded from: classes12.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f295913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiTalkActionEvent f295914e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(q qVar, MultiTalkActionEvent multiTalkActionEvent) {
        super(0);
        this.f295913d = qVar;
        this.f295914e = multiTalkActionEvent;
    }

    @Override // di5.a
    public Object invoke() {
        if (rg0.j1.a()) {
            q qVar = this.f295913d;
            if (qVar.B1() && this.f295914e.f51849g.f212324a == 3) {
                qVar.w2();
            }
        }
        return oh5.f0.f319900a;
    }
}

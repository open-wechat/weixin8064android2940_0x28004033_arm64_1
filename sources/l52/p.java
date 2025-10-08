package l52;

import com.tencent.mm.autogen.events.VoipEvent;

/* loaded from: classes12.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f295933d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VoipEvent f295934e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, VoipEvent voipEvent) {
        super(0);
        this.f295933d = qVar;
        this.f295934e = voipEvent;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        if (rg0.j1.a()) {
            q qVar = this.f295933d;
            if (qVar.B1() && ((i16 = this.f295934e.f52286g.f214525b) == 3 || i16 == 7)) {
                qVar.w2();
            }
        }
        return oh5.f0.f319900a;
    }
}

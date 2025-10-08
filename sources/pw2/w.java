package pw2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class w extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f331345d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(f0 f0Var) {
        super(2);
        this.f331345d = f0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        iw2.i result = (iw2.i) obj2;
        kotlin.jvm.internal.o.g(result, "result");
        if (zBooleanValue) {
            j jVar = this.f331345d.f331273b;
            jVar.getClass();
            ah0.v.V(new h(jVar, result));
        } else {
            m2.e("GameLife.ConversationPresenter", "bindConversation fail!", null);
        }
        return oh5.f0.f319900a;
    }
}

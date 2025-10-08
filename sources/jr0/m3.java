package jr0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.hw2;

/* loaded from: classes6.dex */
public final class m3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f282710d;

    /* renamed from: e */
    public final /* synthetic */ boolean f282711e;

    /* renamed from: f */
    public final /* synthetic */ String f282712f;

    /* renamed from: g */
    public final /* synthetic */ z7 f282713g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(boolean z16, String str, z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282711e = z16;
        this.f282712f = str;
        this.f282713g = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m3(this.f282711e, this.f282712f, this.f282713g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282710d;
        String str = this.f282712f;
        z7 z7Var = this.f282713g;
        boolean z16 = this.f282711e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = z16 ? 1 : 2;
            if (!(str.length() > 0)) {
                ((ShootComposingPluginLayout) z7Var.f283094d).F0(str, z16, false);
                return oh5.f0.f319900a;
            }
            di3.j jVar = di3.j.f211739a;
            String str2 = this.f282712f;
            long jCurrentTimeMillis = System.currentTimeMillis();
            hw2 hw2Var = hw2.FromScene_PostPage;
            String selfFinderUsername = z7Var.f283094d.getSelfFinderUsername();
            this.f282710d = 1;
            obj = jVar.a(str2, i17, jCurrentTimeMillis, hw2Var, selfFinderUsername, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ((ShootComposingPluginLayout) z7Var.f283094d).F0(str, z16, ((Boolean) obj).booleanValue());
        return oh5.f0.f319900a;
    }
}

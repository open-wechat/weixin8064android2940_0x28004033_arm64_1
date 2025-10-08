package vs0;

import j1.u2;
import wq4.ow5;

/* loaded from: classes6.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f385724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ es0.b1 f385725e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f385726f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(di5.a aVar, es0.b1 b1Var, u2 u2Var) {
        super(1);
        this.f385724d = aVar;
        this.f385725e = b1Var;
        this.f385726f = u2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.mj_template.sns.compose.widget.e1 it = (com.tencent.mm.mj_template.sns.compose.widget.e1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f385724d.invoke();
        int i16 = k1.f385814a;
        this.f385726f.setValue(Boolean.FALSE);
        di5.l lVar = this.f385725e.f223352c;
        String music_id = ((ow5) it.f65831a).f406854d;
        kotlin.jvm.internal.o.f(music_id, "music_id");
        lVar.invoke(music_id);
        return oh5.f0.f319900a;
    }
}

package bs0;

import com.tencent.mm.mj_template.sns.compose.widget.e1;
import wq4.ow5;

/* loaded from: classes6.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f17680d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f17681e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ es0.b1 f17682f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(di5.a aVar, boolean z16, es0.b1 b1Var) {
        super(1);
        this.f17680d = aVar;
        this.f17681e = z16;
        this.f17682f = b1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e1 it = (e1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f17680d.invoke();
        boolean z16 = this.f17681e;
        es0.b1 b1Var = this.f17682f;
        if (z16) {
            di5.l lVar = b1Var.f223352c;
            String music_id = ((ow5) it.f65831a).f406854d;
            kotlin.jvm.internal.o.f(music_id, "music_id");
            lVar.invoke(music_id);
        } else {
            di5.l lVar2 = b1Var.f223361l;
            if (lVar2 != null) {
                lVar2.invoke(it);
            }
        }
        return oh5.f0.f319900a;
    }
}

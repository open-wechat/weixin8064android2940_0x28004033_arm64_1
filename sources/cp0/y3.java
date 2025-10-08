package cp0;

/* loaded from: classes6.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j f205122d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(j jVar) {
        super(1);
        this.f205122d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qo0.a it = (qo0.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.a onEditOperationClickListener = this.f205122d.getOnEditOperationClickListener();
        if (onEditOperationClickListener != null) {
            onEditOperationClickListener.a(it);
        }
        return oh5.f0.f319900a;
    }
}

package np0;

/* loaded from: classes6.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f313160d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(d dVar) {
        super(1);
        this.f313160d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qo0.a it = (qo0.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.a onEditOperationClickListener = this.f313160d.getOnEditOperationClickListener();
        if (onEditOperationClickListener != null) {
            onEditOperationClickListener.a(it);
        }
        return oh5.f0.f319900a;
    }
}

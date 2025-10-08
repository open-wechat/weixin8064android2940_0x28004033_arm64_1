package np0;

/* loaded from: classes6.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f313168d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(d dVar) {
        super(1);
        this.f313168d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qo0.a it = (qo0.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.a onEditOperationClickListener = this.f313168d.getOnEditOperationClickListener();
        if (onEditOperationClickListener != null) {
            onEditOperationClickListener.a(it);
        }
        return oh5.f0.f319900a;
    }
}

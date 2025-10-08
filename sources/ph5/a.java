package ph5;

/* loaded from: classes6.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f327392d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(1);
        this.f327392d = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return obj == this.f327392d ? "(this Collection)" : String.valueOf(obj);
    }
}

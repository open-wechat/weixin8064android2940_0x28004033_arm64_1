package wk5;

/* loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f393259d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(String str) {
        super(1);
        this.f393259d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String line = (String) obj;
        kotlin.jvm.internal.o.g(line, "line");
        return this.f393259d + line;
    }
}

package rg;

/* loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f345225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f345226e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, int i16) {
        super(0);
        this.f345225d = str;
        this.f345226e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        return "#onTaskStarted: " + this.f345225d + '@' + this.f345226e;
    }
}

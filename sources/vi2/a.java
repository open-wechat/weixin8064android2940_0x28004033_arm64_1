package vi2;

/* loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f382174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f382175e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f382176f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, String str, boolean z16) {
        super(0);
        this.f382174d = cVar;
        this.f382175e = str;
        this.f382176f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        c cVar = this.f382174d;
        String str = this.f382175e;
        if (str == null) {
            str = "";
        }
        cVar.getClass();
        cVar.f382203d = str;
        if (this.f382176f) {
            c cVar2 = this.f382174d;
            String str2 = cVar2.f382203d;
            cVar2.f382204e = up4.a.b(str2) && up4.a.f(str2) > 0;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f382174d.f382205f;
        if (r3Var != null && r3Var.isShowing()) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.f382174d.f382205f;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
            di5.a aVar = this.f382174d.f382206g;
            if (aVar != null) {
                aVar.invoke();
            }
        }
        return oh5.f0.f319900a;
    }
}

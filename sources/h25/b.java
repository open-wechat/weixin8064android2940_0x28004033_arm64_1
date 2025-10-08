package h25;

/* loaded from: classes3.dex */
public final class b implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ g f258564a;

    /* renamed from: b */
    public final /* synthetic */ String f258565b;

    /* renamed from: c */
    public final /* synthetic */ l43.k f258566c;

    public b(g gVar, String str, l43.k kVar) {
        this.f258564a = gVar;
        this.f258565b = str;
        this.f258566c = kVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            kotlin.jvm.internal.o.d(str);
            this.f258564a.L3(this.f258565b, str, this.f258566c);
        }
    }
}

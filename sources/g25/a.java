package g25;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ f f235306a;

    /* renamed from: b */
    public final /* synthetic */ String f235307b;

    /* renamed from: c */
    public final /* synthetic */ l43.k f235308c;

    public a(f fVar, String str, l43.k kVar) {
        this.f235306a = fVar;
        this.f235307b = str;
        this.f235308c = kVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            o.d(str);
            this.f235306a.L3(this.f235307b, str, this.f235308c);
        }
    }
}

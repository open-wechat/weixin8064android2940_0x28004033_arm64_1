package km;

import com.tencent.mm.ui.widget.dialog.y0;

/* loaded from: classes7.dex */
public class h0 implements y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f291376d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f291377e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f291378f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f291379g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f291380h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f291381i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f291382m;

    public h0(int i16, String str, int i17, boolean z16, int i18, String str2, String str3) {
        this.f291376d = i16;
        this.f291377e = str;
        this.f291378f = i17;
        this.f291379g = z16;
        this.f291380h = i18;
        this.f291381i = str2;
        this.f291382m = str3;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        int i16 = this.f291376d;
        if (i16 == 2) {
            k0.c(this.f291377e, 1, this.f291378f, this.f291379g ? 1 : 2, this.f291380h, this.f291381i, this.f291382m);
        }
        if (i16 == 1) {
            k0.b(this.f291377e, this.f291378f, 3, 1, this.f291381i, this.f291382m);
        }
    }
}

package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes12.dex */
public class b4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f86105d;

    /* renamed from: e */
    public final /* synthetic */ String f86106e;

    /* renamed from: f */
    public final /* synthetic */ int f86107f;

    /* renamed from: g */
    public final /* synthetic */ int f86108g;

    /* renamed from: h */
    public final /* synthetic */ c4 f86109h;

    public b4(c4 c4Var, boolean z16, String str, int i16, int i17) {
        this.f86109h = c4Var;
        this.f86105d = z16;
        this.f86106e = str;
        this.f86107f = i16;
        this.f86108g = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f86105d;
        String str = this.f86106e;
        c4 c4Var = this.f86109h;
        if (z16) {
            c4Var.f86129e.u(str);
        } else {
            c4Var.f86129e.setText(str);
        }
        try {
            c4Var.f86129e.setSelection(Math.min(this.f86107f + this.f86108g, str.length()));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.WebEditText", "replace softBank to unicode, setSelection ", e16);
        }
    }
}

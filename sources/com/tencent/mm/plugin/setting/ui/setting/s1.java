package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public final class s1 implements rp3.b {

    /* renamed from: a */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151995a;

    public s1(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        this.f151995a = colorfulSelfQRCodeUI;
    }

    @Override // rp3.b
    public void a() {
        ColorfulSelfQRCodeUI.L6(this.f151995a);
    }

    @Override // rp3.b
    public void b() {
        ColorfulSelfQRCodeUI.M6(this.f151995a);
    }

    @Override // rp3.b
    public void c(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ColorfulSelfQRCodeUI colorfulSelfQRCodeUI = this.f151995a;
        String str = vj0.b.i0("qrcode_tmp").o() + "mmqrcode-" + ((i) colorfulSelfQRCodeUI.component(v.class)).D3(false) + '-' + String.valueOf(((v) colorfulSelfQRCodeUI.component(v.class)).G3()) + ".png";
        if (com.tencent.mm.vfs.w6.k(str)) {
            callback.invoke(str);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new z1(this.f151995a.N6(), str, colorfulSelfQRCodeUI, new r1(callback, str)));
    }

    @Override // rp3.b
    public int d() {
        return ((v) this.f151995a.component(v.class)).K3();
    }
}

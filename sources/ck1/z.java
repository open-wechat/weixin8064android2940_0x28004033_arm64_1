package ck1;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.brandservice.ui.BrandServiceIndexUI;

/* loaded from: classes7.dex */
public class z implements i90.s0 {

    /* renamed from: a */
    public final /* synthetic */ BrandServiceIndexUI f24579a;

    public z(BrandServiceIndexUI brandServiceIndexUI) {
        this.f24579a = brandServiceIndexUI;
    }

    @Override // i90.s0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandService.BrandServiceIndexUI", "doPopUpCloseSheet fail!", null);
    }

    @Override // i90.s0
    public void onSuccess() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandService.BrandServiceIndexUI", "doPopUpCloseSheet success!", null);
        i90.u0 u0Var = (i90.u0) bv4.n0.c(i90.u0.class);
        BrandServiceIndexUI brandServiceIndexUI = this.f24579a;
        AppCompatActivity context = brandServiceIndexUI.getContext();
        ((h90.z0) u0Var).getClass();
        yp3.k0.a(context, 3, 1, 256L, 0L, null, true);
        brandServiceIndexUI.finish();
    }
}

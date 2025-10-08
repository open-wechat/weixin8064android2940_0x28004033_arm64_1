package fo3;

import com.tencent.mm.plugin.scanner.ui.widget.ScanProductMaskDecorView;

/* loaded from: classes13.dex */
public final class o1 implements x0 {

    /* renamed from: a */
    public final /* synthetic */ ScanProductMaskDecorView f232450a;

    public o1(ScanProductMaskDecorView scanProductMaskDecorView) {
        this.f232450a = scanProductMaskDecorView;
    }

    public void a(int i16) {
        ScanProductMaskDecorView scanProductMaskDecorView = this.f232450a;
        scanProductMaskDecorView.f150413i = i16;
        if (i16 == 0 || i16 == 2) {
            i1 i1Var = scanProductMaskDecorView.f150410f;
        }
        k1 k1Var = scanProductMaskDecorView.f150412h;
        if (k1Var != null) {
            k1Var.b(i16);
        }
    }
}

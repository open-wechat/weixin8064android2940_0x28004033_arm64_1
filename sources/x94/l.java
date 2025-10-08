package x94;

/* loaded from: classes13.dex */
public class l implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d */
    public final /* synthetic */ m f421710d;

    public l(m mVar) {
        this.f421710d = mVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        m mVar = this.f421710d;
        if (mVar.f421725g) {
            mVar.f421722d.B2().k();
            mVar.f421725g = false;
        }
        mVar.f421722d.r2();
    }
}

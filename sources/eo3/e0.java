package eo3;

import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class e0 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222497a;

    public e0(ScanGoodsMaskView scanGoodsMaskView) {
        this.f222497a = scanGoodsMaskView;
    }

    @Override // e65.e
    public void a(Object obj) {
        h65.b bVar = (h65.b) obj;
        Object[] objArr = new Object[2];
        objArr[0] = bVar != null ? (Boolean) bVar.a(0) : null;
        objArr[1] = bVar != null ? (String) bVar.a(1) : null;
        m2.e("MicroMsg.ScanGoodsMaskView", "showCustomView onInterrupt result: %s, %s", objArr);
        if (bVar != null ? kotlin.jvm.internal.o.b(bVar.a(0), Boolean.FALSE) : false) {
            int i16 = ScanGoodsMaskView.f150290v1;
            this.f222497a.y();
        }
    }
}

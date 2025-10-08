package fo3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;
import com.tencent.mm.sdk.platformtools.z5;

/* loaded from: classes13.dex */
public final class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ScanCodeProductMergeMaskView f232403d;

    public h0(ScanCodeProductMergeMaskView scanCodeProductMergeMaskView) {
        this.f232403d = scanCodeProductMergeMaskView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z5.e(this.f232403d.getContext(), R.string.hpq);
    }
}

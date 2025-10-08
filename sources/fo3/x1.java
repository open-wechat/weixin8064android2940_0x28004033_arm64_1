package fo3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView;
import com.tencent.mm.sdk.platformtools.m2;
import go3.s2;
import go3.v2;

/* loaded from: classes13.dex */
public final class x1 implements s2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScanSharedMaskView f232499a;

    public x1(ScanSharedMaskView scanSharedMaskView) {
        this.f232499a = scanSharedMaskView;
    }

    @Override // go3.s2
    public void a() {
        ScanSharedMaskView scanSharedMaskView = this.f232499a;
        scanSharedMaskView.f150431w = false;
        m2.j("MicroMsg.ScanSharedMaskView", "onShowTaskEnd isFlashShow: %b, showToast: %b", Boolean.valueOf(scanSharedMaskView.f150432x), Boolean.valueOf(scanSharedMaskView.B));
        if (scanSharedMaskView.f150432x) {
            return;
        }
        if (!scanSharedMaskView.B) {
            scanSharedMaskView.c(true);
            return;
        }
        scanSharedMaskView.B = false;
        if (scanSharedMaskView.f150430v == null) {
            v2 v2Var = new v2();
            TextView textView = scanSharedMaskView.f150418g;
            if (textView == null) {
                kotlin.jvm.internal.o.o("scanToast");
                throw null;
            }
            v2Var.f255059a = textView;
            v2Var.f255060b = 2000L;
            v2Var.f255061c = new y1(scanSharedMaskView);
            scanSharedMaskView.f150430v = v2Var;
        }
        v2 v2Var2 = scanSharedMaskView.f150430v;
        if (v2Var2 != null) {
            v2Var2.b(true);
        }
    }

    @Override // go3.s2
    public void b(boolean z16) {
        ScanSharedMaskView scanSharedMaskView = this.f232499a;
        TextView textView = scanSharedMaskView.f150416e;
        if (textView != null) {
            textView.setShadowLayer(10.0f, 0.0f, 0.0f, scanSharedMaskView.getResources().getColor(R.color.BW_0_Alpha_0_2));
        } else {
            kotlin.jvm.internal.o.o("scanTitle");
            throw null;
        }
    }

    @Override // go3.s2
    public void c(boolean z16) {
        this.f232499a.f150431w = true;
    }

    @Override // go3.s2
    public void d(boolean z16) {
    }
}

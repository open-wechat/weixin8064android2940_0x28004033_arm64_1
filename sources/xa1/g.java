package xa1;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.i0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.HybridOpenMaterialView;

/* loaded from: classes6.dex */
public final class g extends i0 {

    /* renamed from: f, reason: collision with root package name */
    public final HybridOpenMaterialView f421818f;

    /* renamed from: g, reason: collision with root package name */
    public wa1.a f421819g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        super(context, R.style.f49451n);
        kotlin.jvm.internal.o.g(context, "context");
        this.f421818f = new HybridOpenMaterialView(context, null);
        v(1);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.f421818f.hide();
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(67108864);
        }
        HybridOpenMaterialView hybridOpenMaterialView = this.f421818f;
        if (hybridOpenMaterialView.f81236i) {
            Rect rect = new Rect();
            hybridOpenMaterialView.getWindowVisibleDisplayFrame(rect);
            rect.toString();
            layoutParams = new ViewGroup.LayoutParams((int) ((rect.right * 1.0f) / 2.0f), -1);
        } else {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(layoutParams.width, layoutParams.height);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setWindowAnimations(R.style.f49452o);
        }
        hybridOpenMaterialView.setListener(new e(this));
        setContentView(hybridOpenMaterialView, new ViewGroup.LayoutParams(-1, -1));
        setOnShowListener(new f(this));
        setCancelable(true);
    }
}

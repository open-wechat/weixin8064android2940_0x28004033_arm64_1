package cl1;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.plugin.brandservice.ui.widget.BizMaxSizeLinearLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f24625d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(m mVar) {
        super(0);
        this.f24625d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        m mVar = this.f24625d;
        Object systemService = mVar.f24632a.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(new DisplayMetrics());
        int i16 = (int) (r2.heightPixels * 0.75d);
        el1.d dVar = new el1.d(mVar.f24632a, 0, 2, null);
        m2.j("MicroMsg.BizCustomBottomSheetHelper", "peekHeight:" + i16, null);
        if (i16 <= 0) {
            i16 = -2;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(mVar.a(), -1);
        ViewGroup viewGroup = dVar.f221981s;
        kotlin.jvm.internal.o.d(viewGroup);
        View view = mVar.f24639h;
        viewGroup.addView(view, 0, layoutParams);
        if (i16 > 0) {
            BizMaxSizeLinearLayout bizMaxSizeLinearLayout = view instanceof BizMaxSizeLinearLayout ? (BizMaxSizeLinearLayout) view : null;
            if (bizMaxSizeLinearLayout != null) {
                bizMaxSizeLinearLayout.setMaxHeight(i16);
            }
        }
        dVar.f221976n = true;
        ViewGroup viewGroup2 = dVar.f221982t;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        dVar.f221980r = true;
        BottomSheetBehavior bottomSheetBehavior = dVar.f221977o;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.f26084z = new el1.a(dVar);
        }
        return dVar;
    }
}

package fo3;

import android.animation.Animator;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.scanner.model.ScanProductInfo;
import com.tencent.mm.plugin.scanner.ui.widget.ScanProductMaskDecorView;
import com.tencent.mm.plugin.scanner.view.ScanProductDetectRectView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class m1 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanProductMaskDecorView f232436d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ScanProductDetectRectView f232437e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xn3.c0 f232438f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f232439g;

    public m1(ScanProductMaskDecorView scanProductMaskDecorView, ScanProductDetectRectView scanProductDetectRectView, xn3.c0 c0Var, di5.a aVar) {
        this.f232436d = scanProductMaskDecorView;
        this.f232437e = scanProductDetectRectView;
        this.f232438f = c0Var;
        this.f232439g = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f232436d.removeView(this.f232437e);
        i1 i1Var = this.f232436d.f150410f;
        if (i1Var != null) {
            xn3.c0 requestInfo = this.f232438f;
            kotlin.jvm.internal.o.g(requestInfo, "requestInfo");
            ScanProductInfo scanProductInfo = requestInfo.f425509a;
            m2.j("MicroMsg.ScanProductMaskDecorView", "addNewProduct trackId: " + scanProductInfo.getId(), null);
            synchronized (i1Var.f232415m) {
                if (i1Var.f232415m.containsKey(Integer.valueOf(scanProductInfo.getId()))) {
                    m2.j("MicroMsg.ScanProductMaskDecorView", "addNewProduct trackId: " + scanProductInfo.getId() + " insert", null);
                    i1Var.f232414i.add(0, Integer.valueOf(scanProductInfo.getId()));
                    i1Var.notifyItemInserted(1);
                } else {
                    RecyclerView.LayoutManager layoutManager = i1Var.f232410e.getLayoutManager();
                    if (layoutManager != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(layoutManager, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanProductMaskDecorView$ProductInfoAdapter", "addProductInfo", "(Lcom/tencent/mm/plugin/scanner/scan_goods_new/ScanProductRequestInfo;)V", "Undefined", "scrollToPosition", "(I)V");
                        layoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(layoutManager, "com/tencent/mm/plugin/scanner/ui/widget/ScanProductMaskDecorView$ProductInfoAdapter", "addProductInfo", "(Lcom/tencent/mm/plugin/scanner/scan_goods_new/ScanProductRequestInfo;)V", "Undefined", "scrollToPosition", "(I)V");
                    }
                    m2.j("MicroMsg.ScanProductMaskDecorView", "addNewProduct trackId: " + scanProductInfo.getId() + " pending insert", null);
                    i1Var.f232417o.add(Integer.valueOf(scanProductInfo.getId()));
                }
            }
        }
        this.f232439g.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}

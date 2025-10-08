package fo3;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class h1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f232404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f232405e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f232406f;

    public h1(kotlin.jvm.internal.h0 h0Var, i1 i1Var, int i16) {
        this.f232404d = h0Var;
        this.f232405e = i1Var;
        this.f232406f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iIndexOf;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/widget/ScanProductMaskDecorView$ProductInfoAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.h0 h0Var = this.f232404d;
        m2.j("MicroMsg.ScanProductMaskDecorView", "onScanProductItemClick reqKey: %s", ((xn3.z) h0Var.f292782d).f425607i);
        i1 i1Var = this.f232405e;
        l1 l1Var = i1Var.f232416n;
        if (l1Var != null) {
            kotlin.jvm.internal.o.d(view);
            xn3.z zVar = (xn3.z) h0Var.f292782d;
            ArrayList arrayList2 = i1Var.f232414i;
            int size = arrayList2 == null ? 0 : arrayList2.size();
            int i16 = 1;
            if (!(arrayList2 == null || arrayList2.isEmpty()) && (iIndexOf = arrayList2.indexOf(Integer.valueOf(this.f232406f))) != -1) {
                i16 = 1 + iIndexOf;
            }
            l1Var.a(view, zVar, size, i16);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/widget/ScanProductMaskDecorView$ProductInfoAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

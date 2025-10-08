package fo3;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.ui.widget.ScanProductMaskDecorView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class i1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final Context f232409d;

    /* renamed from: e */
    public final RecyclerView f232410e;

    /* renamed from: f */
    public final int f232411f;

    /* renamed from: g */
    public final int f232412g;

    /* renamed from: h */
    public final int f232413h;

    /* renamed from: i */
    public final ArrayList f232414i;

    /* renamed from: m */
    public final HashMap f232415m;

    /* renamed from: n */
    public l1 f232416n;

    /* renamed from: o */
    public final ArrayList f232417o;

    /* renamed from: p */
    public View f232418p;

    public i1(Context context, RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        this.f232409d = context;
        this.f232410e = recyclerView;
        this.f232411f = 1;
        this.f232412g = 2;
        this.f232413h = context.getResources().getDimensionPixelSize(R.dimen.d7);
        this.f232414i = new ArrayList();
        this.f232415m = new HashMap();
        this.f232417o = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f232414i.size() + 2;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        ArrayList arrayList = this.f232414i;
        int i17 = (i16 == 0 || i16 > arrayList.size()) ? this.f232411f : this.f232412g;
        arrayList.size();
        return i17;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        Object obj;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (i16 == 0) {
            if (holder instanceof e1) {
                this.f232418p = ((e1) holder).f232386d;
            }
            StringBuilder sb6 = new StringBuilder("onBindViewHolder  header EmptyViewHolder  recyclerViewHeight:");
            sb6.append(this.f232410e.getHeight());
            sb6.append("  mHeaderEmptyView:");
            View view = this.f232418p;
            sb6.append(view != null ? Integer.valueOf(view.getHeight()) : null);
            sb6.append("  topMargin:");
            ViewGroup.LayoutParams layoutParams = this.f232410e.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            sb6.append(((ViewGroup.MarginLayoutParams) layoutParams).topMargin);
            sb6.append("  pos:");
            sb6.append(i16);
            m2.j("MicroMsg.ScanProductMaskDecorView", sb6.toString(), null);
            return;
        }
        if (i16 > this.f232414i.size()) {
            if (holder instanceof e1) {
                View view2 = ((e1) holder).f232386d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanProductMaskDecorView$ProductInfoAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/scanner/ui/widget/ScanProductMaskDecorView$ProductInfoAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            m2.j("MicroMsg.ScanProductMaskDecorView", "onBindViewHolder  footer EmptyViewHolder pos:" + i16, null);
            return;
        }
        Object obj2 = this.f232414i.get(i16 - 1);
        kotlin.jvm.internal.o.f(obj2, "get(...)");
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        synchronized (this.f232415m) {
            obj = this.f232415m.get(Integer.valueOf(iIntValue));
            h0Var.f292782d = obj;
        }
        if (((xn3.z) obj) != null && (holder instanceof j1)) {
            if (((xn3.z) obj).f425605g == 1 || ((xn3.z) obj).f425605g == 2 || ((xn3.z) obj).f425605g == 2) {
                j1 j1Var = (j1) holder;
                j1Var.f232424g.setVisibility(0);
                j1Var.f232423f.setVisibility(8);
                if (((xn3.z) h0Var.f292782d).f425605g == 1) {
                    View view3 = j1Var.f232425h;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(4);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanProductMaskDecorView$ProductInfoAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/scanner/ui/widget/ScanProductMaskDecorView$ProductInfoAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                j1 j1Var2 = (j1) holder;
                j1Var2.f232423f.setVisibility(0);
                j1Var2.f232424g.setVisibility(8);
                Object obj3 = h0Var.f292782d;
                if (((xn3.z) obj3).f425605g == 4) {
                    View view4 = j1Var2.f232425h;
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanProductMaskDecorView$ProductInfoAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/scanner/ui/widget/ScanProductMaskDecorView$ProductInfoAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    go3.a2 a2Var = go3.a2.f254818a;
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    if (((xn3.z) h0Var.f292782d).f425609k.length() > 0) {
                        j1Var2.f232423f.setText("" + ((xn3.z) h0Var.f292782d).f425609k);
                    } else {
                        j1Var2.f232423f.setText("" + this.f232409d.getString(R.string.iac));
                    }
                } else if (((xn3.z) obj3).f425605g == 3 || ((xn3.z) obj3).f425605g == 5) {
                    j1Var2.f232423f.setText(this.f232409d.getString(R.string.iac));
                    if (((xn3.z) h0Var.f292782d).f425607i.length() == 0) {
                        View view5 = j1Var2.f232425h;
                        ArrayList arrayList4 = new ArrayList();
                        ThreadLocal threadLocal4 = je0.c.f279565a;
                        arrayList4.add(4);
                        Collections.reverse(arrayList4);
                        ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanProductMaskDecorView$ProductInfoAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(view5, "com/tencent/mm/plugin/scanner/ui/widget/ScanProductMaskDecorView$ProductInfoAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    } else {
                        View view6 = j1Var2.f232425h;
                        ArrayList arrayList5 = new ArrayList();
                        ThreadLocal threadLocal5 = je0.c.f279565a;
                        arrayList5.add(0);
                        Collections.reverse(arrayList5);
                        ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanProductMaskDecorView$ProductInfoAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
                        ie0.a.f(view6, "com/tencent/mm/plugin/scanner/ui/widget/ScanProductMaskDecorView$ProductInfoAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            }
            if (((xn3.z) h0Var.f292782d).f425607i.length() > 0) {
                ((j1) holder).f232421d.setOnClickListener(new h1(h0Var, this, iIntValue));
            } else {
                ((j1) holder).f232421d.setOnClickListener(null);
            }
            j1 j1Var3 = (j1) holder;
            j1Var3.f232422e.setImageBitmap(null);
            j1Var3.f232422e.setTag(Integer.valueOf(((xn3.z) h0Var.f292782d).f425606h));
            int i17 = ((xn3.z) h0Var.f292782d).f425606h;
            ImageView imageView = j1Var3.f232422e;
            kotlin.jvm.internal.o.f(imageView, "<get-productInfoIconIv>(...)");
            Object obj4 = h0Var.f292782d;
            byte[] bArr = ((xn3.z) obj4).f425603e;
            int i18 = ((xn3.z) obj4).f425604f;
            HashMap map = ScanProductMaskDecorView.f150407n;
            Bitmap bitmap = (Bitmap) ScanProductMaskDecorView.f150407n.get(String.valueOf(i17));
            if (bitmap == null || bitmap.isRecycled()) {
                ((rd5.t0) rd5.t0.f344539d).g(new g1(i18, bArr, this, i17, imageView));
            } else {
                imageView.setImageBitmap(bitmap);
            }
            Objects.toString(h0Var.f292782d);
            View view7 = this.f232418p;
            if (view7 != null) {
                view7.getHeight();
            }
            ViewGroup.LayoutParams layoutParams2 = this.f232410e.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == this.f232411f) {
            View viewInflate = View.inflate(parent.getContext(), R.layout.chx, null);
            kotlin.jvm.internal.o.d(viewInflate);
            return new e1(viewInflate);
        }
        View viewInflate2 = View.inflate(parent.getContext(), R.layout.chy, null);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new j1(viewInflate2);
    }
}

package u32;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Gallery;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.comment.FinderCommentImageGalleryView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.base.MultiTouchImageView;
import java.util.ArrayList;
import java.util.Collections;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import pp2.f5;

/* loaded from: classes3.dex */
public final class b1 extends BaseAdapter {

    /* renamed from: i */
    public static final /* synthetic */ int f369294i = 0;

    /* renamed from: d */
    public boolean f369295d;

    /* renamed from: e */
    public String f369296e;

    /* renamed from: f */
    public Bitmap f369297f;

    /* renamed from: g */
    public String f369298g;

    /* renamed from: h */
    public final /* synthetic */ FinderCommentImageGalleryView f369299h;

    public b1(FinderCommentImageGalleryView finderCommentImageGalleryView, String str, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        str = (i16 & 1) != 0 ? null : str;
        z16 = (i16 & 2) != 0 ? false : z16;
        this.f369299h = finderCommentImageGalleryView;
        this.f369295d = z16;
        this.f369296e = str;
    }

    public final void a(String str) {
        this.f369298g = str;
        FinderCommentImageGalleryView finderCommentImageGalleryView = this.f369299h;
        if (finderCommentImageGalleryView.f97557y0) {
            return;
        }
        h52.n menuData = finderCommentImageGalleryView.getMenuData();
        boolean z16 = false;
        if (menuData != null && menuData.a(str)) {
            z16 = true;
        }
        finderCommentImageGalleryView.f97557y0 = z16;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return 1;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f369296e;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup parent) {
        View progressBar;
        kotlin.jvm.internal.o.g(parent, "parent");
        String str = this.f369296e;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        Bitmap bitmap = this.f369297f;
        FinderCommentImageGalleryView finderCommentImageGalleryView = this.f369299h;
        if (bitmap == null || view == null || str == null) {
            progressBar = new ProgressBar(finderCommentImageGalleryView.getContext(), null, 0, R.style.w9);
            progressBar.setLayoutParams(new Gallery.LayoutParams(-2, -2));
        } else {
            progressBar = view;
        }
        h0Var.f292782d = progressBar;
        if (progressBar instanceof ProgressBar) {
            Bitmap bitmap2 = this.f369297f;
            if (bitmap2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(progressBar, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                int iIntValue = ((Integer) arrayList.get(0)).intValue();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(iIntValue));
                Collections.reverse(arrayList2);
                ie0.a.d(progressBar, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderCommentImageGalleryView$ImageAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                progressBar.setVisibility(((Integer) arrayList2.get(0)).intValue());
                View view2 = progressBar;
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/comment/FinderCommentImageGalleryView$ImageAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ie0.a.f(view2, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                MultiTouchImageView multiTouchImageView = new MultiTouchImageView(finderCommentImageGalleryView.getContext(), bitmap2.getWidth(), bitmap2.getHeight());
                multiTouchImageView.setImageBitmap(bitmap2);
                multiTouchImageView.i();
                h0Var.f292782d = multiTouchImageView;
                multiTouchImageView.setLayoutParams(new Gallery.LayoutParams(-1, -1));
                return (View) h0Var.f292782d;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(progressBar, arrayList3.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue2 = ((Integer) arrayList3.get(0)).intValue();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Integer.valueOf(iIntValue2));
            Collections.reverse(arrayList4);
            ie0.a.d(progressBar, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderCommentImageGalleryView$ImageAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            progressBar.setVisibility(((Integer) arrayList4.get(0)).intValue());
            View view3 = progressBar;
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/convert/comment/FinderCommentImageGalleryView$ImageAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(view3, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f369297f == null && str != null) {
            if (this.f369295d) {
                fj0.e eVar = fj0.e.f229621a;
                gj0.c cVarH = fj0.e.f229622b.h(str);
                cVarH.f247285d = new y0(str, this, i16, h0Var);
                cVarH.d();
            } else {
                gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(str, f40.f119621e));
                if (cVarA instanceof gj0.b) {
                    cVarA.f247285d = new a1(str, this, i16, h0Var);
                    cVarA.d();
                }
            }
        }
        return (View) h0Var.f292782d;
    }
}

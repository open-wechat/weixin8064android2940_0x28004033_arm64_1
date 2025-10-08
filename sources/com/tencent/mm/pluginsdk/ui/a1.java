package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Gallery;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MultiTouchImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class a1 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GetHdHeadImageGalleryView f179598d;

    public a1(GetHdHeadImageGalleryView getHdHeadImageGalleryView, y0 y0Var) {
        this.f179598d = getHdHeadImageGalleryView;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return 1;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return Integer.valueOf(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        z0 z0Var;
        View viewInflate;
        GetHdHeadImageGalleryView getHdHeadImageGalleryView = this.f179598d;
        if (view == null) {
            z0Var = new z0(this);
            viewInflate = View.inflate(getHdHeadImageGalleryView.getContext(), R.layout.d3s, null);
            z0Var.f181642a = (ProgressBar) viewInflate.findViewById(R.id.gxh);
            z0Var.f181643b = (ImageView) viewInflate.findViewById(R.id.gxg);
            z0Var.f181644c = viewInflate.findViewById(R.id.gxi);
            viewInflate.setTag(z0Var);
        } else {
            z0Var = (z0) view.getTag();
            viewInflate = view;
        }
        viewInflate.setLayoutParams(new Gallery.LayoutParams(-1, -1));
        if (getHdHeadImageGalleryView.f179475l1 == null) {
            z0Var.f181642a.setVisibility(0);
            View view2 = z0Var.f181644c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/GetHdHeadImageGalleryView$ImageAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/GetHdHeadImageGalleryView$ImageAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (getHdHeadImageGalleryView.f179480y0 != null) {
                z0Var.f181643b.setVisibility(0);
                z0Var.f181643b.setImageBitmap(getHdHeadImageGalleryView.f179480y0);
            } else {
                z0Var.f181643b.setVisibility(8);
            }
            return viewInflate;
        }
        z0Var.f181642a.setVisibility(8);
        z0Var.f181643b.setVisibility(8);
        View view3 = z0Var.f181644c;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/GetHdHeadImageGalleryView$ImageAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/pluginsdk/ui/GetHdHeadImageGalleryView$ImageAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MultiTouchImageView multiTouchImageView = new MultiTouchImageView(getHdHeadImageGalleryView.getContext(), getHdHeadImageGalleryView.f179475l1.getWidth(), getHdHeadImageGalleryView.f179475l1.getHeight());
        multiTouchImageView.setLayoutParams(new Gallery.LayoutParams(-1, -1));
        multiTouchImageView.setImageBitmap(getHdHeadImageGalleryView.f179475l1);
        multiTouchImageView.setMaxZoomLimit(2.0f);
        multiTouchImageView.setMaxZoomDoubleTab(true);
        return multiTouchImageView;
    }
}

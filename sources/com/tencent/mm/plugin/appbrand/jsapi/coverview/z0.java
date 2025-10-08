package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Gallery;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MultiTouchImageView;
import java.lang.ref.SoftReference;

/* loaded from: classes13.dex */
public class z0 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ZoomImagePreviewer f76010d;

    public z0(ZoomImagePreviewer zoomImagePreviewer, w0 w0Var) {
        this.f76010d = zoomImagePreviewer;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f76010d.f75949y0.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f76010d.f75949y0.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        MultiTouchImageView multiTouchImageView;
        ZoomImagePreviewer zoomImagePreviewer = this.f76010d;
        if (view == null) {
            MultiTouchImageView multiTouchImageView2 = new MultiTouchImageView(zoomImagePreviewer.getContext(), 0, 0);
            multiTouchImageView2.setLayoutParams(new Gallery.LayoutParams(-1, -1));
            y0 y0Var = new y0(this);
            y0Var.f76007a = multiTouchImageView2;
            multiTouchImageView2.setTag(y0Var);
            multiTouchImageView = multiTouchImageView2;
        } else {
            MultiTouchImageView multiTouchImageView3 = ((y0) view.getTag()).f76007a;
            m2.j("MicroMsg.appbrand.ZoomImagePreviewer", "getView from holder", null);
            multiTouchImageView = multiTouchImageView3;
        }
        multiTouchImageView.setMinZoomLimit(0.5f);
        multiTouchImageView.setMaxZoomDoubleTab(true);
        multiTouchImageView.setOriginScale(zoomImagePreviewer.f75943r1);
        multiTouchImageView.setEnableHorLongBmpMode(false);
        String str = (String) getItem(i16);
        m2.j("MicroMsg.appbrand.ZoomImagePreviewer", "getView url:%s", str);
        ZoomImagePreviewer zoomImagePreviewer2 = this.f76010d;
        p5 p5Var = zoomImagePreviewer2.f75940l1;
        float f16 = zoomImagePreviewer2.f75943r1;
        if (str == null) {
            if (zoomImagePreviewer2 != null) {
                zoomImagePreviewer2.e(str, "invalid imageView or url");
            }
        } else if (!TextUtils.isEmpty(str)) {
            String strZ = ((l21.e) p5Var.B(l21.e.class)).Z(p5Var, str);
            ((xc.b) ((l21.d) p5Var.B(l21.d.class))).c(strZ, null, new h(zoomImagePreviewer2, str, strZ, multiTouchImageView, f16));
        }
        multiTouchImageView.setTag(multiTouchImageView);
        zoomImagePreviewer.f75944s1.put(str, new SoftReference(multiTouchImageView));
        return multiTouchImageView;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        this.f76010d.f75940l1.v0(new x0(this));
        super.notifyDataSetChanged();
    }
}

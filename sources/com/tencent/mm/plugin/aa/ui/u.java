package com.tencent.mm.plugin.aa.ui;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Gallery;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes13.dex */
public class u extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ AAImagPreviewUI f68599d;

    public u(AAImagPreviewUI aAImagPreviewUI, i iVar) {
        this.f68599d = aAImagPreviewUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return 1;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        AAImagPreviewUI aAImagPreviewUI = this.f68599d;
        View viewInflate = View.inflate(aAImagPreviewUI.getContext(), R.layout.a4, null);
        MultiTouchImageView multiTouchImageView = (MultiTouchImageView) viewInflate.findViewById(R.id.h88);
        viewInflate.setLayoutParams(new Gallery.LayoutParams(-1, -1));
        int i17 = aAImagPreviewUI.f68252g;
        if (i17 == 1) {
            Bitmap bitmapFa = ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).fa(aAImagPreviewUI.f68254i);
            if (bitmapFa != null) {
                aAImagPreviewUI.L6(multiTouchImageView, bitmapFa);
            } else {
                aAImagPreviewUI.f68255m = tw4.e1.N(aAImagPreviewUI, null, 3, R.style.i6, aAImagPreviewUI.getString(R.string.ggc), true, true, new o(aAImagPreviewUI));
                ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(aAImagPreviewUI.f68254i, new q(aAImagPreviewUI, multiTouchImageView));
            }
        } else if (i17 == 2) {
            multiTouchImageView.post(new r(aAImagPreviewUI, multiTouchImageView));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PreviewHdHeadImg", "scene(%s) invalid", Integer.valueOf(i17));
            aAImagPreviewUI.finish();
        }
        viewInflate.findViewById(R.id.h9y).setImportantForAccessibility(2);
        return viewInflate;
    }
}

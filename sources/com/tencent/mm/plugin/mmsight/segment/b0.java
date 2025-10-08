package com.tencent.mm.plugin.mmsight.segment;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.h3;

/* loaded from: classes13.dex */
public class b0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f140183d;

    public b0(RecyclerThumbSeekBar recyclerThumbSeekBar, View view, int i16) {
        super(view);
        if (i16 == 0) {
            this.f140183d = (ImageView) ((LinearLayout) view).getChildAt(0);
        }
    }
}

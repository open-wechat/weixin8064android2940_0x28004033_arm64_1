package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x f146995d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f146996e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, ViewGroup viewGroup) {
        super(0);
        this.f146995d = xVar;
        this.f146996e = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        ViewPager viewPager = new ViewPager(this.f146995d.f146916g);
        viewPager.setId(View.generateViewId());
        ((ViewGroup) this.f146996e.findViewById(R.id.pz9)).addView(viewPager, -1, -1);
        return viewPager;
    }
}

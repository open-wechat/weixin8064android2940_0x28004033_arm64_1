package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class GameNewTopBannerView extends FrameLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f132515d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f132516e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f132517f;

    /* renamed from: g, reason: collision with root package name */
    public int f132518g;

    /* renamed from: h, reason: collision with root package name */
    public int f132519h;

    /* renamed from: i, reason: collision with root package name */
    public int f132520i;

    /* renamed from: m, reason: collision with root package name */
    public String f132521m;

    /* renamed from: n, reason: collision with root package name */
    public String f132522n;

    public GameNewTopBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f132521m = "";
        this.f132522n = null;
        this.f132515d = context;
    }

    public final int a(ImageView imageView, int i16, int i17) {
        int iH = aw2.f.h(this.f132515d);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameTopBannerView", "resizeGameThemePic, params is null", null);
            return 0;
        }
        layoutParams.height = (int) ((i16 / i17) * iH);
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        return layoutParams.height;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameNewTopBannerView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() != null && (view.getTag() instanceof String)) {
            String str = (String) view.getTag();
            if (!x8.K0(str)) {
                com.tencent.mm.game.report.l.d(this.f132515d, 10, 1017, 1, aw2.f.v(this.f132515d, str, "game_center_top_banner", null), 0, null, this.f132520i, 0, null, null, this.f132522n);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameNewTopBannerView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132516e = (ImageView) findViewById(R.id.ahg);
        this.f132517f = (ImageView) findViewById(R.id.n0h);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameTopBannerView", "initView finished", null);
    }
}

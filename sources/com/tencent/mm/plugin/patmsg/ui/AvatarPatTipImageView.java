package com.tencent.mm.plugin.patmsg.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import de3.m;
import ge3.a;
import ge3.j;
import w90.e;
import x90.x;

/* loaded from: classes7.dex */
public class AvatarPatTipImageView extends AvatarPatImageView implements m {

    /* renamed from: i, reason: collision with root package name */
    public final PatPopupWindow f144093i;

    public AvatarPatTipImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public float getTipTextSize() {
        try {
            return ((TextView) this.f144093i.getContentView().findViewById(R.id.kpx)).getTextSize();
        } catch (Throwable th6) {
            m2.n("MicroMsg.AvatarPatTipImageView", th6, "getTipTextSize err", new Object[0]);
            return 0.0f;
        }
    }

    @Override // de3.m
    public void m(CharSequence charSequence) throws Resources.NotFoundException {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        int dimensionPixelSize = a3.f181964e.getDimensionPixelSize(R.dimen.f36511cs);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.leftMargin = dimensionPixelSize;
        TextView textView = (TextView) this.f144093i.getContentView().findViewById(R.id.kpx);
        x xVar = (x) n0.c(x.class);
        Context context = a3.f181960a;
        ((e) xVar).getClass();
        textView.setText(a0.i(context, charSequence));
        this.f144093i.a(this, 0, 1, layoutParams, false, true, false);
        post(new a(this, iArr));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        j jVar = (j) this.f144092h;
        jVar.getClass();
        jVar.f237792b = this;
    }

    @Override // com.tencent.mm.plugin.patmsg.ui.AvatarPatImageView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((j) this.f144092h).b();
        this.f144093i.dismiss();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i16) {
        super.onWindowVisibilityChanged(i16);
    }

    @Override // com.tencent.mm.plugin.patmsg.ui.AvatarPatImageView
    public void setTagUsername(String str) {
        String tagUsername = getTagUsername();
        boolean z16 = x8.f182599a;
        if (tagUsername == null) {
            tagUsername = "";
        }
        if (!tagUsername.equals(str)) {
            ((j) this.f144092h).b();
        }
        super.setTagUsername(str);
    }

    public AvatarPatTipImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        PatPopupWindow patPopupWindow = new PatPopupWindow(ad.b(a3.f181960a).inflate(R.layout.c8y, (ViewGroup) null));
        this.f144093i = patPopupWindow;
        patPopupWindow.setAnimationStyle(R.style.f49969ne);
        patPopupWindow.setOutsideTouchable(false);
    }
}

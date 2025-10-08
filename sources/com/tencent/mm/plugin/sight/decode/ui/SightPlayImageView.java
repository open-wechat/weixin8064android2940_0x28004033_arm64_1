package com.tencent.mm.plugin.sight.decode.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.memory.ui.QPictureView;
import com.tencent.mm.plugin.sight.decode.model.a;
import com.tencent.mm.plugin.sight.decode.model.k;
import com.tencent.mm.plugin.sight.decode.model.l;
import com.tencent.mm.plugin.sight.decode.model.m;
import com.tencent.mm.plugin.sight.decode.model.n;
import com.tencent.mm.plugin.sight.decode.model.p;
import com.tencent.mm.plugin.sight.decode.model.s;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gb0.i1;
import hb0.k0;
import java.lang.ref.WeakReference;
import oq3.g;

/* loaded from: classes4.dex */
public class SightPlayImageView extends QPictureView implements a {
    public int H;
    public int I;

    /* renamed from: J */
    public int f152737J;
    public int K;
    public r3 L;
    public final s M;
    public boolean N;
    public boolean P;
    public int Q;

    public SightPlayImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.N = true;
        this.P = false;
        this.Q = 0;
        this.M = new g(0, this);
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.SightPlayImageView", "mController %s", c4.b(true));
    }

    @Override // com.tencent.mm.plugin.sight.decode.model.a
    public void c(String str, boolean z16, int i16) {
        s sVar = this.M;
        m2.j("MicroMsg.SightPlayController", "#0x%x data: set video[%s], old path[%s], fling[%B], last video id %d, recording %B, canPlay %B", Integer.valueOf(sVar.hashCode()), str, sVar.f152695c, Boolean.valueOf(z16), Integer.valueOf(sVar.f152697e), Boolean.valueOf(sVar.D), Boolean.valueOf(sVar.f152714v));
        if (sVar.D) {
            sVar.j(false);
            return;
        }
        sVar.g();
        if (!sVar.f152714v) {
            sVar.c();
            return;
        }
        if (z16) {
            sVar.f152696d = str;
            sVar.j(false);
            return;
        }
        if (sVar.f152695c.equals(str)) {
            sVar.f152696d = "ERROR#PATH";
            sVar.j(false);
            sVar.i();
            return;
        }
        sVar.c();
        if (str == null) {
            str = "";
        }
        sVar.f152695c = str;
        if (x8.K0(str)) {
            m2.s("MicroMsg.SightPlayController", "empty video path, do draw empty thumb and return", null);
            sVar.d(null);
        } else {
            if (!s.b(sVar.f152695c)) {
                m2.s("MicroMsg.SightPlayController", "Check Sight Fail!!! return", null);
                sVar.c();
                return;
            }
            sVar.f152706n = new n(sVar, null);
            k0 k0Var = (k0) n0.c(k0.class);
            n nVar = sVar.f152706n;
            ((i1) k0Var).getClass();
            aw0.m2.Fa(nVar, 0L);
        }
    }

    @Override // com.tencent.mm.plugin.sight.decode.model.a
    public void d(int i16, int i17) {
        this.N = false;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        this.H = i16;
        int i18 = (i17 * i16) / i16;
        this.I = i18;
        layoutParams.width = i16;
        layoutParams.height = i18;
        setLayoutParams(layoutParams);
        postInvalidate();
    }

    public s getController() {
        return this.M;
    }

    public int getDuration() {
        s sVar = this.M;
        if (sVar == null) {
            return 0;
        }
        return (int) (sVar.f152697e == -1 ? 0.0d : ((ISightJNIService) n0.c(ISightJNIService.class)).getVideoDuration(sVar.f152697e));
    }

    @Override // com.tencent.mm.plugin.sight.decode.model.a
    public Object getTagObject() {
        return getTag();
    }

    public Context getUIContext() {
        return getContext();
    }

    @Override // com.tencent.mm.plugin.sight.decode.model.a
    public String getVideoPath() {
        return this.M.f152695c;
    }

    public void o() {
        this.M.c();
    }

    @Override // com.tencent.mm.memory.ui.QPictureView, android.view.View
    public void onAttachedToWindow() {
        hashCode();
        super.onAttachedToWindow();
        this.M.f().alive();
    }

    @Override // com.tencent.mm.memory.ui.QPictureView, com.tencent.mm.ui.widget.QImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2.j("MicroMsg.SightPlayImageView", "#0x%x clear, on deattached to window", Integer.valueOf(hashCode()));
        o();
        this.M.f().dead();
    }

    @Override // com.tencent.mm.ui.widget.QImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void p(boolean z16) {
        s sVar = this.M;
        sVar.getClass();
        m2.j("MicroMsg.SightPlayController", "configure: need sound %B", Boolean.valueOf(z16));
        if (z16) {
            if (sVar.f152708p == null) {
                sVar.f152708p = new p(sVar, null);
                return;
            }
            return;
        }
        if (sVar.f152708p != null) {
            sVar.f152708p.f152686e = 0;
            k0 k0Var = (k0) n0.c(k0.class);
            p pVar = sVar.f152708p;
            ((i1) k0Var).getClass();
            aw0.m2.Fa(pVar, 0L);
        }
        sVar.f152708p = null;
    }

    public void q() {
        this.P = true;
    }

    public void r(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
    }

    @Override // com.tencent.mm.plugin.sight.decode.model.a
    public void setCanPlay(boolean z16) {
        this.M.f152714v = z16;
    }

    public void setDrawWidthAndHeightFix(boolean z16) {
        this.P = z16;
    }

    @Override // com.tencent.mm.plugin.sight.decode.model.a
    public void setDrawableWidth(int i16) {
        this.N = false;
        this.H = i16;
        if (this.f152737J <= 0 || this.K <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int i17 = this.H;
        int i18 = (this.K * i17) / this.f152737J;
        this.I = i18;
        if (layoutParams.width == i17 && layoutParams.height == i18) {
            return;
        }
        layoutParams.width = i17;
        layoutParams.height = i18;
        setLayoutParams(layoutParams);
    }

    public void setForceRecordState(boolean z16) {
    }

    @Override // com.tencent.mm.ui.widget.QImageView
    public void setImageBitmap(Bitmap bitmap) {
        int height;
        int width;
        super.setImageBitmap(bitmap);
        if (this.P) {
            return;
        }
        if (bitmap == null) {
            height = this.I;
            if (height == 0) {
                height = 240;
            }
        } else {
            height = bitmap.getHeight();
        }
        if (bitmap == null) {
            width = this.H;
            if (width == 0) {
                width = km.f31538e;
            }
        } else {
            width = bitmap.getWidth();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int i16 = layoutParams.height;
        int i17 = this.H;
        float f16 = width;
        if (i16 != ((int) ((i17 * height) / f16))) {
            layoutParams.width = i17;
            layoutParams.height = (int) ((i17 * height) / f16);
            setLayoutParams(layoutParams);
        }
    }

    @Override // com.tencent.mm.memory.ui.QPictureView, com.tencent.mm.ui.widget.QImageView
    public void setImageDrawable(Drawable drawable) {
        int intrinsicHeight;
        int intrinsicWidth;
        super.setImageDrawable(drawable);
        if (this.P) {
            return;
        }
        if (drawable == null) {
            intrinsicHeight = this.I;
            if (intrinsicHeight == 0) {
                intrinsicHeight = 240;
            }
        } else {
            intrinsicHeight = drawable.getIntrinsicHeight();
        }
        if (drawable == null) {
            intrinsicWidth = this.H;
            if (intrinsicWidth == 0) {
                intrinsicWidth = km.f31538e;
            }
        } else {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        if (intrinsicHeight == 0 || intrinsicWidth == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int i16 = layoutParams.height;
        int i17 = this.H;
        float f16 = intrinsicHeight;
        float f17 = intrinsicWidth;
        if (i16 == ((int) ((i17 * f16) / f17)) || this.Q != 0) {
            return;
        }
        layoutParams.width = i17;
        layoutParams.height = (int) ((i17 * f16) / f17);
        setLayoutParams(layoutParams);
    }

    public void setIsAdVideo(boolean z16) {
        s sVar = this.M;
        if (sVar != null) {
            sVar.f152715w = z16;
        }
    }

    public void setIsForbidLoopAnim(boolean z16) {
        s sVar = this.M;
        if (sVar != null) {
            sVar.f152716x = z16;
        }
    }

    public void setIsWhatsNew(boolean z16) {
        this.M.f152717y = z16;
    }

    public void setLoopImp(boolean z16) {
        s sVar = this.M;
        if (sVar != null) {
            sVar.f152718z = z16;
        }
    }

    public void setMaskID(int i16) {
    }

    public void setOnCompletionListener(k kVar) {
        this.M.F = kVar;
    }

    public void setOnDecodeDurationListener(l lVar) {
        s sVar = this.M;
        if (lVar == null) {
            sVar.G = sVar.f152712t;
        }
        sVar.G = lVar;
    }

    public void setOnSightCompletionAction(m mVar) {
        this.M.getClass();
    }

    @Override // com.tencent.mm.plugin.sight.decode.model.a
    public void setPosition(int i16) {
        this.M.C = i16;
    }

    public void setScaleMode(int i16) {
        this.Q = i16;
    }

    public void setSightInfoView(TextView textView) {
        this.M.getClass();
        new WeakReference(textView);
    }

    public void setTagObject(Object obj) {
        setTag(obj);
    }

    public void setThumbBgView(View view) {
        s sVar = this.M;
        sVar.getClass();
        sVar.f152701i = new WeakReference(view);
    }

    @Override // com.tencent.mm.plugin.sight.decode.model.a
    public void setThumbBmp(Bitmap bitmap) {
        setImageBitmap(bitmap);
    }

    public void stop() {
        o();
    }

    public SightPlayImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}

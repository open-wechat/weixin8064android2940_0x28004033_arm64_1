package com.tencent.mm.plugin.appbrand.pip;

import android.graphics.Point;
import com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class h implements com.tencent.mm.plugin.appbrand.widget.m {

    /* renamed from: a */
    public int f82368a;

    /* renamed from: b */
    public int f82369b;

    /* renamed from: c */
    public Point f82370c = null;

    /* renamed from: d */
    public final /* synthetic */ i f82371d;

    public h(i iVar, e eVar) {
        this.f82371d = iVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.m
    public void a(int i16, int i17) {
        int i18;
        int i19;
        i iVar = this.f82371d;
        String str = iVar.f82375a;
        if (iVar.f82383i) {
            m2.j(this.f82371d.f82375a, "onStablePositionChange, onVideoPositionGot, released", null);
            return;
        }
        int videoWidth = this.f82371d.f82380f.getVideoWidth();
        if (videoWidth == 0) {
            videoWidth = -1;
        }
        int videoHeight = this.f82371d.f82380f.getVideoHeight();
        if (videoHeight == 0) {
            videoHeight = -1;
        }
        int iH = this.f82371d.f82379e.h();
        int iK = this.f82371d.f82379e.k();
        if (this.f82370c == null) {
            this.f82370c = this.f82371d.b();
        }
        Point point = this.f82370c;
        if (point == null) {
            m2.s(this.f82371d.f82375a, "MyOnStablePositionChangeListener, null == mWebView2PipContainerParentOffset", null);
            return;
        }
        int i26 = this.f82368a;
        int i27 = this.f82369b + point.y;
        m2.j(this.f82371d.f82375a, "MyOnStablePositionChangeListener, originVideoPosX: %d, originVideoPosY: %d", Integer.valueOf(i26), Integer.valueOf(i27));
        i iVar2 = this.f82371d;
        iVar2.getClass();
        boolean z16 = true;
        boolean z17 = (-1 == videoWidth || -1 == videoHeight) ? false : true;
        if (!z17 ? iH < iK : videoWidth < videoHeight) {
            z16 = false;
        }
        if (z16) {
            iVar2.f82399y = AppBrandPipContainerView.K;
            iVar2.f82400z = AppBrandPipContainerView.L;
            i18 = AppBrandPipContainerView.M;
            i19 = AppBrandPipContainerView.N;
        } else {
            iVar2.f82399y = AppBrandPipContainerView.P;
            iVar2.f82400z = AppBrandPipContainerView.Q;
            i18 = AppBrandPipContainerView.R;
            i19 = AppBrandPipContainerView.S;
        }
        AppBrandPipContainerView appBrandPipContainerView = iVar2.f82377c;
        int stablePosX = appBrandPipContainerView.getStablePosX();
        int stablePosY = appBrandPipContainerView.getStablePosY();
        Object[] objArr = {Integer.valueOf(stablePosX), Integer.valueOf(stablePosY)};
        String str2 = iVar2.f82375a;
        m2.j(str2, "calculateStablePipContainerSizeAndPosition, stablePosX: %d, stablePosY: %d", objArr);
        iVar2.A = Math.min(Math.max(0, stablePosX), iVar2.f82384j - iVar2.f82399y);
        iVar2.B = Math.min(Math.max(0, stablePosY), iVar2.f82385k - iVar2.f82400z);
        m2.j(str2, "calculateStablePipContainerSizeAndPosition, mEndPipContainerPosX: %d, mEndPipContainerPosY: %d", Integer.valueOf(iVar2.A), Integer.valueOf(iVar2.B));
        if (!z17) {
            videoWidth = iH;
            videoHeight = iK;
        }
        if ((i18 + 0.0f) / videoWidth >= (i19 + 0.0f) / videoHeight) {
            iVar2.C = i18;
            iVar2.D = (int) Math.ceil(r0 * r4);
        } else {
            iVar2.C = (int) Math.ceil(r12 * r1);
            iVar2.D = i19;
        }
        iVar2.f82391q = iH;
        iVar2.f82392r = iK;
        float f16 = iVar2.f82400z;
        int i28 = (int) (((f16 + 0.0f) / iVar2.D) * iK);
        iVar2.f82388n = i28;
        float f17 = iVar2.f82399y;
        int i29 = (int) (((f17 + 0.0f) / iVar2.C) * iH);
        iVar2.f82387m = i29;
        iVar2.C = i18;
        iVar2.D = i19;
        float f18 = (i29 + 0.0f) / f17;
        float f19 = (i28 + 0.0f) / f16;
        int iMin = Math.min(Math.max(i26, -i29), iVar2.f82384j);
        int iMin2 = Math.min(Math.max(i27, -iVar2.f82388n), iVar2.f82385k);
        if (z17) {
            iVar2.f82389o = iMin - ((int) ((f18 * (iVar2.f82399y - i18)) / 2.0f));
            iVar2.f82390p = iMin2 - ((int) (((iVar2.f82400z - i19) * f19) / 2.0f));
        } else {
            int i36 = iVar2.f82391q;
            iVar2.f82389o = (iMin + ((iH - i36) / 2)) - ((iVar2.f82387m - i36) / 2);
            int i37 = iVar2.f82392r;
            iVar2.f82390p = (iMin2 + ((iK - i37) / 2)) - ((iVar2.f82388n - i37) / 2);
        }
        iVar2.f82393s = (int) Math.ceil((iVar2.f82387m - iVar2.f82391q) * 0.5f);
        iVar2.f82394t = (int) Math.ceil((iVar2.f82388n - iVar2.f82392r) * 0.4f);
        iVar2.f82395u = (int) Math.ceil((iVar2.f82388n - iVar2.f82392r) * 0.6f);
        iVar2.f82396v = (int) (iVar2.H * f19);
        iVar2.f82397w = (int) (iVar2.I * f19);
        iVar2.f82398x = (int) (f19 * iVar2.f82374J);
    }
}

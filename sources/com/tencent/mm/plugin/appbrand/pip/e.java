package com.tencent.mm.plugin.appbrand.pip;

import com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class e implements l61.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f82354a;

    public e(i iVar) {
        this.f82354a = iVar;
    }

    @Override // l61.i
    public void a(int i16, int i17) {
        if (this.f82354a.f82383i) {
            m2.j(this.f82354a.f82375a, "onConfigurationChanged, onVideoPositionGot, released", null);
            return;
        }
        i iVar = this.f82354a;
        AppBrandPipContainerView appBrandPipContainerView = iVar.f82377c;
        if (iVar.f82386l == null) {
            iVar.f82386l = new h(iVar, null);
        }
        h hVar = iVar.f82386l;
        hVar.f82368a = i16;
        hVar.f82369b = i17;
        hVar.f82370c = null;
        appBrandPipContainerView.a(hVar);
    }
}

package com.tencent.mapsdk.internal;

import com.tencent.tencentmap.mapsdk.maps.UiSettings;

/* loaded from: classes15.dex */
public final class ty implements UiSettings {

    /* renamed from: a, reason: collision with root package name */
    private ae f33677a;

    public ty(ae aeVar) {
        this.f33677a = aeVar;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final boolean isCompassEnabled() {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return false;
        }
        return akVar.b();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final boolean isIndoorLevelPickerEnabled() {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return false;
        }
        return akVar.h();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final boolean isMyLocationButtonEnabled() {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return false;
        }
        return akVar.c();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final boolean isRotateGesturesEnabled() {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return false;
        }
        return akVar.g();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final boolean isScaleViewEnabled() {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return false;
        }
        return akVar.i();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final boolean isScrollGesturesEnabled() {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return false;
        }
        return akVar.d();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final boolean isTiltGesturesEnabled() {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return false;
        }
        return akVar.f();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final boolean isZoomControlsEnabled() {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return false;
        }
        return akVar.a();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final boolean isZoomGesturesEnabled() {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return false;
        }
        return akVar.e();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setAllGesturesEnabled(boolean z16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.i(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setCompassEnabled(boolean z16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.b(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setCompassExtraPadding(int i16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.f(i16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setFlingGestureEnabled(boolean z16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.e(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setGestureRotateByMapCenter(boolean z16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.m(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setGestureScaleByMapCenter(boolean z16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.l(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setIndoorLevelPickerEnabled(boolean z16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.n(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setLogoPosition(int i16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.b(i16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setLogoPositionWithMargin(int i16, int i17, int i18, int i19, int i26) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.a(i16, i17, i18, i19, i26);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setLogoScale(float f16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.a(f16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setLogoSize(int i16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.g(i16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setMyLocationButtonEnabled(boolean z16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.c(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setRotateGesturesEnabled(boolean z16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.h(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setScaleViewEnabled(boolean z16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.j(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setScaleViewFadeEnable(boolean z16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.o(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setScaleViewPosition(int i16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.e(i16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setScaleViewPositionWithMargin(int i16, int i17, int i18, int i19, int i26) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.b(i16, i17, i18, i19, i26);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setScrollGesturesEnabled(boolean z16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.d(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setTiltGesturesEnabled(boolean z16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.g(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setZoomControlsEnabled(boolean z16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.a(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setZoomGesturesEnabled(boolean z16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.f(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setZoomPosition(int i16) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.h(i16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setCompassExtraPadding(int i16, int i17) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.a(i16, i17);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.UiSettings
    public final void setLogoPosition(int i16, int[] iArr) {
        ak akVar;
        ae aeVar = this.f33677a;
        if (aeVar == null || (akVar = aeVar.f30295a) == null) {
            return;
        }
        akVar.a(i16, iArr);
    }
}

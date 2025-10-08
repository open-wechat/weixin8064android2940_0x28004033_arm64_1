package jg5;

import com.tencent.tencentmap.mapsdk.map.UiSettings;

/* loaded from: classes15.dex */
public class y implements UiSettings {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.tencentmap.mapsdk.maps.UiSettings f279903a;

    public y(com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings) {
        this.f279903a = uiSettings;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public boolean isAnimationEnabled() {
        return false;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public boolean isCompassEnabled() {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings == null) {
            return false;
        }
        return uiSettings.isCompassEnabled();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public boolean isIndoorLevelPickerEnabled() {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings == null) {
            return false;
        }
        return uiSettings.isIndoorLevelPickerEnabled();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public boolean isRotateGesturesEnabled() {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings == null) {
            return false;
        }
        return uiSettings.isRotateGesturesEnabled();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public boolean isScaleControlsEnabled() {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings != null) {
            return uiSettings.isScaleViewEnabled();
        }
        return false;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public boolean isTiltGesturesEnabled() {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings == null) {
            return false;
        }
        return uiSettings.isTiltGesturesEnabled();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public void setAllGesturesEnabled(boolean z16) {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings != null) {
            uiSettings.setAllGesturesEnabled(z16);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public void setAnimationEnabled(boolean z16) {
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public void setCompassEnabled(boolean z16) {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings == null) {
            return;
        }
        uiSettings.setCompassEnabled(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public void setIndoorLevelPickerEnabled(boolean z16) {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings != null) {
            uiSettings.setIndoorLevelPickerEnabled(z16);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public void setLogoPosition(int i16) {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings != null) {
            uiSettings.setLogoPosition(i16);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public void setLogoScale(float f16) {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings == null) {
            return;
        }
        uiSettings.setLogoScale(f16);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public void setRotateGesturesEnabled(boolean z16) {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings == null) {
            return;
        }
        uiSettings.setRotateGesturesEnabled(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public void setScaleControlsEnabled(boolean z16) {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings != null) {
            uiSettings.setScaleViewEnabled(z16);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public void setScaleViewPositionWithMargin(int i16, int i17, int i18, int i19, int i26) {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings != null) {
            int i27 = 1;
            if (i16 != 1) {
                if (i16 != 2) {
                }
                uiSettings.setScaleViewPositionWithMargin(i27, i17, i18, i19, i26);
            }
            i16 = 4;
            i27 = i16;
            uiSettings.setScaleViewPositionWithMargin(i27, i17, i18, i19, i26);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public void setScrollGesturesEnabled(boolean z16) {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings != null) {
            uiSettings.setScrollGesturesEnabled(z16);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public void setTiltGesturesEnabled(boolean z16) {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings == null) {
            return;
        }
        uiSettings.setTiltGesturesEnabled(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public void setZoomGesturesEnabled(boolean z16) {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings != null) {
            uiSettings.setZoomGesturesEnabled(z16);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.map.UiSettings
    public void setLogoPosition(int i16, int[] iArr) {
        com.tencent.tencentmap.mapsdk.maps.UiSettings uiSettings = this.f279903a;
        if (uiSettings != null) {
            uiSettings.setLogoPosition(i16, iArr);
        }
    }
}

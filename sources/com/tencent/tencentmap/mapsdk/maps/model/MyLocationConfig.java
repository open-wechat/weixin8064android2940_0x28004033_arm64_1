package com.tencent.tencentmap.mapsdk.maps.model;

import com.tencent.tencentmap.mapsdk.maps.LocationSource;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;

/* loaded from: classes11.dex */
public class MyLocationConfig {
    private boolean myLocationEnabled = false;
    private LocationSource locationSource = null;
    private MyLocationStyle myLocationStyle = null;
    private TencentMap.OnMyLocationClickListener myLocationClickListener = null;
    private TencentMap.OnMyLocationChangeListener myLocationChangeListener = null;

    public static class Builder {
        private final MyLocationConfig myLocationConfig;

        public Builder(MyLocationConfig myLocationConfig) {
            if (myLocationConfig != null) {
                this.myLocationConfig = myLocationConfig;
            } else {
                this.myLocationConfig = new MyLocationConfig();
            }
        }

        public MyLocationConfig build() {
            return this.myLocationConfig;
        }

        public Builder setLocationSource(LocationSource locationSource) {
            this.myLocationConfig.locationSource = locationSource;
            return this;
        }

        public Builder setMyLocationChangeListener(TencentMap.OnMyLocationChangeListener onMyLocationChangeListener) {
            this.myLocationConfig.myLocationChangeListener = onMyLocationChangeListener;
            return this;
        }

        public Builder setMyLocationClickListener(TencentMap.OnMyLocationClickListener onMyLocationClickListener) {
            this.myLocationConfig.myLocationClickListener = onMyLocationClickListener;
            return this;
        }

        public Builder setMyLocationEnabled(boolean z16) {
            this.myLocationConfig.myLocationEnabled = z16;
            return this;
        }

        public Builder setMyLocationStyle(MyLocationStyle myLocationStyle) {
            this.myLocationConfig.myLocationStyle = myLocationStyle;
            return this;
        }
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public LocationSource getLocationSource() {
        return this.locationSource;
    }

    public TencentMap.OnMyLocationChangeListener getMyLocationChangeListener() {
        return this.myLocationChangeListener;
    }

    public TencentMap.OnMyLocationClickListener getMyLocationClickListener() {
        return this.myLocationClickListener;
    }

    public MyLocationStyle getMyLocationStyle() {
        return this.myLocationStyle;
    }

    public boolean isMyLocationEnabled() {
        return this.myLocationEnabled;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("MyLocationConfig{myLocationEnabled=");
        sb6.append(this.myLocationEnabled);
        sb6.append(", locationSource=");
        sb6.append(this.locationSource != null);
        sb6.append(", myLocationStyle=");
        sb6.append(this.myLocationStyle != null);
        sb6.append(", myLocationClickListener=");
        sb6.append(this.myLocationClickListener != null);
        sb6.append(", myLocationChangeListener=");
        sb6.append(this.myLocationChangeListener != null);
        sb6.append('}');
        return sb6.toString();
    }

    public static Builder newBuilder(MyLocationConfig myLocationConfig) {
        return new Builder(myLocationConfig);
    }
}

package bs;

/* loaded from: classes.dex */
public enum w {
    TencentMap(0),
    GoogleMap(1),
    SogouMap(2),
    BaiduMap(3),
    AutonaviMap(4);

    w(int i16) {
    }

    public String h() {
        int iOrdinal = ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? "com.tencent.map" : "com.autonavi.minimap" : "com.baidu.BaiduMap" : "com.sogou.map.android.maps" : "com.google.android.apps.maps";
    }
}

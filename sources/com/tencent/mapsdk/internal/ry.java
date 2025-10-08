package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.core.components.protocol.jce.trafficevent.Detail;
import com.tencent.tencentmap.mapsdk.maps.model.TrafficEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes11.dex */
public final class ry implements TrafficEvent {

    /* renamed from: a, reason: collision with root package name */
    private static final String f32723a = "yyyy/MM/dd HH\u65f6";

    /* renamed from: c, reason: collision with root package name */
    private static final String[] f32724c = {"\u4ea4\u901a\u4e8b\u6545", "\u4ea4\u901a\u7ba1\u5236", "\u9053\u8def\u65bd\u5de5", "\u8def\u4e0a\u969c\u788d\u7269", "\u6d3b\u52a8", "\u6076\u52a3\u5929\u6c14", "\u707e\u5bb3", "\u62e5\u5835", "\u68c0\u67e5", "\u4e00\u822c\u4e8b\u6545", "\u79ef\u6c34", "\u5176\u4ed6\u4e8b\u4ef6"};

    /* renamed from: d, reason: collision with root package name */
    private static final String[] f32725d = {"\u53d1\u751f", "\u51fa\u73b0", "\u6709", "\u6709", "\u6709", "\u51fa\u73b0", "\u6709", "\u51fa\u73b0", "\u6709", "\u53d1\u751f", "\u6709", "\u6709"};

    /* renamed from: b, reason: collision with root package name */
    private Detail f32726b;

    public ry(Detail detail) {
        this.f32726b = detail;
    }

    private Detail a() {
        return this.f32726b;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.TrafficEvent
    public final String getDescription() {
        int i16 = this.f32726b.basic.type;
        String str = i16 > f32724c.length ? f32725d[r1.length - 1] : f32725d[i16 - 1];
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f32723a, Locale.US);
        return simpleDateFormat.format(new Date(this.f32726b.basic.start_time * 1000)) + " - " + simpleDateFormat.format(new Date(this.f32726b.basic.end_time * 1000)) + '\uff0c' + getRoadName() + str + getType();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.TrafficEvent
    public final int getEndTime() {
        return this.f32726b.basic.end_time;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.TrafficEvent
    public final String getMessage() {
        return this.f32726b.basic.message;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.TrafficEvent
    public final String getRoadName() {
        return this.f32726b.basic.roadname;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.TrafficEvent
    public final String getSource() {
        return this.f32726b.basic.source;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.TrafficEvent
    public final int getStartTime() {
        return this.f32726b.basic.start_time;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.TrafficEvent
    public final String getType() {
        int i16 = this.f32726b.basic.type;
        String[] strArr = f32724c;
        return i16 > strArr.length ? strArr[strArr.length - 1] : strArr[i16 - 1];
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.TrafficEvent
    public final int getUpdateTime() {
        return this.f32726b.basic.update_time;
    }
}

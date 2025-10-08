package er3;

import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final ImageView.ScaleType f223278a = ImageView.ScaleType.FIT_XY;

    /* renamed from: b, reason: collision with root package name */
    public static final ImageView.ScaleType f223279b;

    /* renamed from: c, reason: collision with root package name */
    public static final ImageView.ScaleType f223280c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f223281d;

    /* renamed from: e, reason: collision with root package name */
    public static final int f223282e;

    /* renamed from: f, reason: collision with root package name */
    public static final int f223283f;

    /* renamed from: g, reason: collision with root package name */
    public static final int f223284g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f223285h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f223286i;

    /* renamed from: j, reason: collision with root package name */
    public static final int f223287j;

    /* renamed from: k, reason: collision with root package name */
    public static final TextUtils.TruncateAt f223288k;

    static {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_START;
        f223279b = ImageView.ScaleType.FIT_CENTER;
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.FIT_END;
        ImageView.ScaleType scaleType3 = ImageView.ScaleType.CENTER;
        f223280c = ImageView.ScaleType.CENTER_CROP;
        ImageView.ScaleType scaleType4 = ImageView.ScaleType.CENTER_INSIDE;
        f223281d = 17;
        f223282e = 3;
        f223283f = 5;
        f223284g = 80;
        f223285h = 48;
        f223286i = 1;
        f223287j = 16;
        f223288k = TextUtils.TruncateAt.END;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.MARQUEE;
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.MIDDLE;
        TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.START;
    }

    public static final ImageView.ScaleType a() {
        SnsMethodCalculate.markStartTimeMs("getCenterCrop", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        SnsMethodCalculate.markEndTimeMs("getCenterCrop", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        return f223280c;
    }

    public static final TextUtils.TruncateAt b() {
        SnsMethodCalculate.markStartTimeMs("getEllipsize_end", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        SnsMethodCalculate.markEndTimeMs("getEllipsize_end", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        return f223288k;
    }

    public static final int c() {
        SnsMethodCalculate.markStartTimeMs("getGone", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        SnsMethodCalculate.markEndTimeMs("getGone", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        return 8;
    }

    public static final int d() {
        SnsMethodCalculate.markStartTimeMs("getGravity_center", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        SnsMethodCalculate.markEndTimeMs("getGravity_center", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        return f223281d;
    }

    public static final int e() {
        SnsMethodCalculate.markStartTimeMs("getGravity_center_horizontal", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        SnsMethodCalculate.markEndTimeMs("getGravity_center_horizontal", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        return f223286i;
    }

    public static final int f() {
        SnsMethodCalculate.markStartTimeMs("getGravity_center_vertical", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        SnsMethodCalculate.markEndTimeMs("getGravity_center_vertical", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        return f223287j;
    }

    public static final int g() {
        SnsMethodCalculate.markStartTimeMs("getGravity_right", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        SnsMethodCalculate.markEndTimeMs("getGravity_right", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        return f223283f;
    }

    public static final int h() {
        SnsMethodCalculate.markStartTimeMs("getHorizontal", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        SnsMethodCalculate.markEndTimeMs("getHorizontal", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        return 0;
    }

    public static final int i() {
        SnsMethodCalculate.markStartTimeMs("getMatch_parent", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        SnsMethodCalculate.markEndTimeMs("getMatch_parent", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        return -1;
    }

    public static final int j() {
        SnsMethodCalculate.markStartTimeMs("getVertical", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        SnsMethodCalculate.markEndTimeMs("getVertical", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        return 1;
    }

    public static final int k() {
        SnsMethodCalculate.markStartTimeMs("getVisible", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        SnsMethodCalculate.markEndTimeMs("getVisible", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        return 0;
    }

    public static final int l() {
        SnsMethodCalculate.markStartTimeMs("getWrap_content", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        SnsMethodCalculate.markEndTimeMs("getWrap_content", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
        return -2;
    }
}

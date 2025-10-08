package p04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes7.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final int f323584a;

    /* renamed from: b, reason: collision with root package name */
    public final int f323585b;

    /* renamed from: c, reason: collision with root package name */
    public final int f323586c;

    /* renamed from: d, reason: collision with root package name */
    public final List f323587d;

    /* renamed from: e, reason: collision with root package name */
    public final CharSequence f323588e;

    /* renamed from: f, reason: collision with root package name */
    public final String f323589f;

    public r(int i16, int i17, int i18, List childItems, CharSequence customTitle, String customSubTitle, int i19, kotlin.jvm.internal.i iVar) {
        customTitle = (i19 & 16) != 0 ? "" : customTitle;
        customSubTitle = (i19 & 32) != 0 ? "" : customSubTitle;
        kotlin.jvm.internal.o.g(childItems, "childItems");
        kotlin.jvm.internal.o.g(customTitle, "customTitle");
        kotlin.jvm.internal.o.g(customSubTitle, "customSubTitle");
        this.f323584a = i16;
        this.f323585b = i17;
        this.f323586c = i18;
        this.f323587d = childItems;
        this.f323588e = customTitle;
        this.f323589f = customSubTitle;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
            return true;
        }
        if (!(obj instanceof r)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
            return false;
        }
        r rVar = (r) obj;
        if (this.f323584a != rVar.f323584a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
            return false;
        }
        if (this.f323585b != rVar.f323585b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
            return false;
        }
        if (this.f323586c != rVar.f323586c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f323587d, rVar.f323587d)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f323588e, rVar.f323588e)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f323589f, rVar.f323589f);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
        int iHashCode = (((((((((Integer.hashCode(this.f323584a) * 31) + Integer.hashCode(this.f323585b)) * 31) + Integer.hashCode(this.f323586c)) * 31) + this.f323587d.hashCode()) * 31) + this.f323588e.hashCode()) * 31) + this.f323589f.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
        String str = "SelectVisibleGroupHeaderConfigItem(visibleState=" + this.f323584a + ", titleResId=" + this.f323585b + ", subTitleResId=" + this.f323586c + ", childItems=" + this.f323587d + ", customTitle=" + ((Object) this.f323588e) + ", customSubTitle=" + this.f323589f + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
        return str;
    }
}

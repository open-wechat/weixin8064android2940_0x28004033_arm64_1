package jx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import wq4.c40;
import wq4.i24;

/* loaded from: classes4.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f284491a;

    /* renamed from: b, reason: collision with root package name */
    public final List f284492b;

    /* renamed from: c, reason: collision with root package name */
    public final c40 f284493c;

    /* renamed from: d, reason: collision with root package name */
    public final int f284494d;

    /* renamed from: e, reason: collision with root package name */
    public String f284495e;

    /* renamed from: f, reason: collision with root package name */
    public final i24 f284496f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f284497g;

    public b0(c0 c0Var, List list, c40 c40Var, int i16, String str, i24 i24Var, boolean z16) {
        this.f284491a = c0Var;
        this.f284492b = list;
        this.f284493c = c40Var;
        this.f284494d = i16;
        this.f284495e = str;
        this.f284496f = i24Var;
        this.f284497g = z16;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
            return true;
        }
        if (!(obj instanceof b0)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
            return false;
        }
        b0 b0Var = (b0) obj;
        if (this.f284491a != b0Var.f284491a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f284492b, b0Var.f284492b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f284493c, b0Var.f284493c)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
            return false;
        }
        if (this.f284494d != b0Var.f284494d) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f284495e, b0Var.f284495e)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f284496f, b0Var.f284496f)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
            return false;
        }
        boolean z16 = this.f284497g;
        boolean z17 = b0Var.f284497g;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
        return z16 == z17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
        c0 c0Var = this.f284491a;
        int iHashCode = (c0Var == null ? 0 : c0Var.hashCode()) * 31;
        List list = this.f284492b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        c40 c40Var = this.f284493c;
        int iHashCode3 = (((iHashCode2 + (c40Var == null ? 0 : c40Var.hashCode())) * 31) + Integer.hashCode(this.f284494d)) * 31;
        String str = this.f284495e;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        i24 i24Var = this.f284496f;
        int iHashCode5 = ((iHashCode4 + (i24Var != null ? i24Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.f284497g);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
        return iHashCode5;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
        String str = "TimelineSessionPostInfo(infoType=" + this.f284491a + ", photos=" + this.f284492b + ", compositionInfo=" + this.f284493c + ", videoSourceScene=" + this.f284494d + ", videoPath=" + this.f284495e + ", location=" + this.f284496f + ", shouldShowShare=" + this.f284497g + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
        return str;
    }

    public /* synthetic */ b0(c0 c0Var, List list, c40 c40Var, int i16, String str, i24 i24Var, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? null : c0Var, (i17 & 2) != 0 ? null : list, (i17 & 4) != 0 ? null : c40Var, (i17 & 8) != 0 ? -1 : i16, (i17 & 16) != 0 ? null : str, (i17 & 32) == 0 ? i24Var : null, (i17 & 64) != 0 ? true : z16);
    }
}

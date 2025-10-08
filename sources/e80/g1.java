package e80;

import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import java.util.List;

/* loaded from: classes.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public int f219658a;

    /* renamed from: b, reason: collision with root package name */
    public final int f219659b;

    /* renamed from: c, reason: collision with root package name */
    public final int f219660c;

    /* renamed from: d, reason: collision with root package name */
    public final List f219661d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f219662e;

    /* renamed from: f, reason: collision with root package name */
    public final RecordMediaReportInfo f219663f;

    /* renamed from: g, reason: collision with root package name */
    public final int f219664g;

    public g1(int i16, int i17, int i18, List list, Bundle bundle, RecordMediaReportInfo recordMediaReportInfo, int i19) {
        this.f219658a = i16;
        this.f219659b = i17;
        this.f219660c = i18;
        this.f219661d = list;
        this.f219662e = bundle;
        this.f219663f = recordMediaReportInfo;
        this.f219664g = i19;
    }

    public final f1 a() {
        List list = this.f219661d;
        if (list != null) {
            return (f1) ph5.n0.X(list);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return this.f219658a == g1Var.f219658a && this.f219659b == g1Var.f219659b && this.f219660c == g1Var.f219660c && kotlin.jvm.internal.o.b(this.f219661d, g1Var.f219661d) && kotlin.jvm.internal.o.b(this.f219662e, g1Var.f219662e) && kotlin.jvm.internal.o.b(this.f219663f, g1Var.f219663f) && this.f219664g == g1Var.f219664g;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f219658a) * 31) + Integer.hashCode(this.f219659b)) * 31) + Integer.hashCode(this.f219660c)) * 31;
        List list = this.f219661d;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Bundle bundle = this.f219662e;
        int iHashCode3 = (iHashCode2 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        RecordMediaReportInfo recordMediaReportInfo = this.f219663f;
        return ((iHashCode3 + (recordMediaReportInfo != null ? recordMediaReportInfo.hashCode() : 0)) * 31) + Integer.hashCode(this.f219664g);
    }

    public String toString() {
        return "MediaOptResult(requestCode=" + this.f219658a + ", resultCode=" + this.f219659b + ", optCode=" + this.f219660c + ", mediaList=" + this.f219661d + ", extraData=" + this.f219662e + ", reportInfo=" + this.f219663f + ", source=" + this.f219664g + ')';
    }

    public /* synthetic */ g1(int i16, int i17, int i18, List list, Bundle bundle, RecordMediaReportInfo recordMediaReportInfo, int i19, int i26, kotlin.jvm.internal.i iVar) {
        this(i16, i17, (i26 & 4) != 0 ? -1 : i18, (i26 & 8) != 0 ? null : list, (i26 & 16) != 0 ? null : bundle, (i26 & 32) != 0 ? null : recordMediaReportInfo, (i26 & 64) != 0 ? -1 : i19);
    }
}

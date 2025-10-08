package f64;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public int f226108a;

    /* renamed from: b, reason: collision with root package name */
    public int f226109b;

    /* renamed from: c, reason: collision with root package name */
    public int f226110c;

    /* renamed from: d, reason: collision with root package name */
    public final List f226111d;

    /* renamed from: e, reason: collision with root package name */
    public final List f226112e;

    /* renamed from: f, reason: collision with root package name */
    public final String f226113f;

    public h(int i16, int i17, int i18, List custom_icon_list, List custom_word_list, int i19, kotlin.jvm.internal.i iVar) {
        i16 = (i19 & 1) != 0 ? 0 : i16;
        i17 = (i19 & 2) != 0 ? 0 : i17;
        i18 = (i19 & 4) != 0 ? 0 : i18;
        custom_icon_list = (i19 & 8) != 0 ? new ArrayList() : custom_icon_list;
        custom_word_list = (i19 & 16) != 0 ? new ArrayList() : custom_word_list;
        kotlin.jvm.internal.o.g(custom_icon_list, "custom_icon_list");
        kotlin.jvm.internal.o.g(custom_word_list, "custom_word_list");
        this.f226108a = i16;
        this.f226109b = i17;
        this.f226110c = i18;
        this.f226111d = custom_icon_list;
        this.f226112e = custom_word_list;
        this.f226113f = "MicroMsg.TextStatusIconPickerCustomStatusSdkReportModel";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f226108a == hVar.f226108a && this.f226109b == hVar.f226109b && this.f226110c == hVar.f226110c && kotlin.jvm.internal.o.b(this.f226111d, hVar.f226111d) && kotlin.jvm.internal.o.b(this.f226112e, hVar.f226112e);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f226108a) * 31) + Integer.hashCode(this.f226109b)) * 31) + Integer.hashCode(this.f226110c)) * 31) + this.f226111d.hashCode()) * 31) + this.f226112e.hashCode();
    }

    public String toString() {
        return "TextStatusIconPickerCustomStatusSdkReportModel(clk_custom_icon_pv=" + this.f226108a + ", clk_cancel_pv=" + this.f226109b + ", clk_finish_pv=" + this.f226110c + ", custom_icon_list=" + this.f226111d + ", custom_word_list=" + this.f226112e + ')';
    }
}

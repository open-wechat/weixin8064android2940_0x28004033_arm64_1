package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class y0 {

    /* renamed from: a */
    public int f307675a;

    /* renamed from: b */
    public int f307676b;

    /* renamed from: c */
    public int f307677c;

    public y0(u0 u0Var) {
    }

    public static /* synthetic */ int a(y0 y0Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$TypeTriple");
        y0Var.f307675a = i16;
        SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$TypeTriple");
        return i16;
    }

    public static /* synthetic */ int b(y0 y0Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$TypeTriple");
        y0Var.f307676b = i16;
        SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$TypeTriple");
        return i16;
    }

    public static /* synthetic */ int c(y0 y0Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$TypeTriple");
        y0Var.f307677c = i16;
        SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$TypeTriple");
        return i16;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$TypeTriple");
        boolean z16 = false;
        if (!(obj instanceof y0)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$TypeTriple");
            return false;
        }
        y0 y0Var = (y0) obj;
        if (y0Var.f307675a == this.f307675a && y0Var.f307676b == this.f307676b && y0Var.f307677c == this.f307677c) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$TypeTriple");
        return z16;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$TypeTriple");
        int i16 = this.f307675a + this.f307676b + this.f307677c;
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$TypeTriple");
        return i16;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$TypeTriple");
        String str = "[nodeType=" + this.f307675a + ",compType=" + this.f307676b + ",subCompType=" + this.f307677c + "]";
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$TypeTriple");
        return str;
    }
}

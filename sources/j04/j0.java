package j04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class j0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f275440d = oh5.h.a(i0.f275438d);

    public final void A(long j16) {
        SnsMethodCalculate.markStartTimeMs("setRecentLimitedID", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
        h0 h0VarW = w();
        h0VarW.getClass();
        SnsMethodCalculate.markStartTimeMs("getMLimitedID", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        long j17 = h0VarW.f275434c;
        SnsMethodCalculate.markEndTimeMs("getMLimitedID", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        if (0 != j17) {
            SnsMethodCalculate.markEndTimeMs("setRecentLimitedID", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
            return;
        }
        h0 h0VarW2 = w();
        h0VarW2.getClass();
        SnsMethodCalculate.markStartTimeMs("setMLimitedID", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        h0VarW2.f275434c = j16;
        SnsMethodCalculate.markEndTimeMs("setMLimitedID", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        w().getClass();
        SnsMethodCalculate.markStartTimeMs("setMCorrectLimitedID", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        SnsMethodCalculate.markEndTimeMs("setMCorrectLimitedID", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        SnsMethodCalculate.markEndTimeMs("setRecentLimitedID", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
    }

    public final void C(String respMinSeq) {
        SnsMethodCalculate.markStartTimeMs("setRespMinSeq", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
        kotlin.jvm.internal.o.g(respMinSeq, "respMinSeq");
        w().getClass();
        SnsMethodCalculate.markStartTimeMs("setMRespMinSeq", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        SnsMethodCalculate.markEndTimeMs("setMRespMinSeq", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        SnsMethodCalculate.markEndTimeMs("setRespMinSeq", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
    }

    public final void F(String name) {
        SnsMethodCalculate.markStartTimeMs("setUserName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
        kotlin.jvm.internal.o.g(name, "name");
        h0 h0VarW = w();
        h0VarW.getClass();
        SnsMethodCalculate.markStartTimeMs("setMUserName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        h0VarW.f275433b = name;
        SnsMethodCalculate.markEndTimeMs("setMUserName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        SnsMethodCalculate.markEndTimeMs("setUserName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
    }

    public final void G(String limitSeq) {
        SnsMethodCalculate.markStartTimeMs("updateLimitSeq", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
        kotlin.jvm.internal.o.g(limitSeq, "limitSeq");
        h0 h0VarW = w();
        h0VarW.getClass();
        SnsMethodCalculate.markStartTimeMs("setMLimitSeq", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        h0VarW.f275432a = limitSeq;
        SnsMethodCalculate.markEndTimeMs("setMLimitSeq", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        SnsMethodCalculate.markEndTimeMs("updateLimitSeq", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
    }

    public final String v() {
        SnsMethodCalculate.markStartTimeMs("getLimitSeq", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
        h0 h0VarW = w();
        h0VarW.getClass();
        SnsMethodCalculate.markStartTimeMs("getMLimitSeq", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        String str = h0VarW.f275432a;
        SnsMethodCalculate.markEndTimeMs("getMLimitSeq", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        SnsMethodCalculate.markEndTimeMs("getLimitSeq", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
        return str;
    }

    public final h0 w() {
        SnsMethodCalculate.markStartTimeMs("getMSnsArguments", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
        h0 h0Var = (h0) ((oh5.n) this.f275440d).getValue();
        SnsMethodCalculate.markEndTimeMs("getMSnsArguments", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
        return h0Var;
    }

    public final String x() {
        SnsMethodCalculate.markStartTimeMs("getUserName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
        h0 h0VarW = w();
        h0VarW.getClass();
        SnsMethodCalculate.markStartTimeMs("getMUserName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        String str = h0VarW.f275433b;
        SnsMethodCalculate.markEndTimeMs("getMUserName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        SnsMethodCalculate.markEndTimeMs("getUserName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
        return str;
    }

    public final void y(boolean z16, String tips) {
        SnsMethodCalculate.markStartTimeMs("setCurPageLoadAll", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
        kotlin.jvm.internal.o.g(tips, "tips");
        w().getClass();
        SnsMethodCalculate.markStartTimeMs("setMIsCurPageLoadAll", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        SnsMethodCalculate.markEndTimeMs("setMIsCurPageLoadAll", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        w().getClass();
        SnsMethodCalculate.markStartTimeMs("setMTips", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        SnsMethodCalculate.markEndTimeMs("setMTips", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        SnsMethodCalculate.markEndTimeMs("setCurPageLoadAll", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
    }
}

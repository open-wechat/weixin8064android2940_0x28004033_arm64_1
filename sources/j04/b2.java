package j04;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;

/* loaded from: classes4.dex */
public final class b2 implements cw3.i0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumPickerUI f275382d;

    public b2(SnsAlbumPickerUI snsAlbumPickerUI) {
        this.f275382d = snsAlbumPickerUI;
    }

    @Override // cw3.i0
    public void Q2(String respMinSeq, boolean z16, int i16, cw3.z pullSns) {
        SnsMethodCalculate.markStartTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsEventCallback$1");
        kotlin.jvm.internal.o.g(respMinSeq, "respMinSeq");
        kotlin.jvm.internal.o.g(pullSns, "pullSns");
        q3 q3VarSd = l4.sd();
        int i17 = SnsAlbumPickerUI.I;
        SnsMethodCalculate.markStartTimeMs("access$getUpdateAdapterRunnable$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsAlbumPickerUI snsAlbumPickerUI = this.f275382d;
        Runnable runnable = snsAlbumPickerUI.E;
        SnsMethodCalculate.markEndTimeMs("access$getUpdateAdapterRunnable$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        q3VarSd.removeCallbacks(runnable);
        SnsMethodCalculate.markStartTimeMs("access$setMIsDataFetching$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        snsAlbumPickerUI.f160208h = false;
        SnsMethodCalculate.markEndTimeMs("access$setMIsDataFetching$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markStartTimeMs("access$getMLoadingLoop$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        int i18 = snsAlbumPickerUI.f160212o;
        SnsMethodCalculate.markEndTimeMs("access$getMLoadingLoop$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markStartTimeMs("access$setMLoadingLoop$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        snsAlbumPickerUI.f160212o = i18 + 1;
        SnsMethodCalculate.markEndTimeMs("access$setMLoadingLoop$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsAlbumPickerUI.R6(snsAlbumPickerUI).C(respMinSeq);
        g0 g0VarR6 = SnsAlbumPickerUI.R6(snsAlbumPickerUI);
        String strO = pullSns.o();
        if (strO == null) {
            strO = "";
        }
        g0VarR6.y(true, strO);
        String strV = SnsAlbumPickerUI.R6(snsAlbumPickerUI).v();
        m2.j("MicroMsg.SnsAlbumPickerUI", "onNpAddSize , respMinSeq=" + respMinSeq + " , currentLimitSeq=" + strV + " , isDownAll=" + pullSns.i(), null);
        if (z16) {
            SnsAlbumPickerUI.R6(snsAlbumPickerUI).P(true);
        } else {
            if (pullSns.g() != 0) {
                rg0.j1.u().d().x(y2.USERINFO_SNS_RECENT_LIMITED_ID_LONG_SYNC, Long.valueOf(pullSns.g()));
                SnsAlbumPickerUI.R6(snsAlbumPickerUI).A(pullSns.g());
            }
            SnsAlbumPickerUI.P6(snsAlbumPickerUI).postDelayed(new a2(snsAlbumPickerUI, pullSns), 1000L);
            boolean z17 = !pullSns.i();
            SnsMethodCalculate.markStartTimeMs("access$setMHasMore$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            snsAlbumPickerUI.f160214q = z17;
            SnsMethodCalculate.markEndTimeMs("access$setMHasMore$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            if (!SnsAlbumPickerUI.Q6(snsAlbumPickerUI) || kotlin.jvm.internal.o.b(respMinSeq, strV)) {
                snsAlbumPickerUI.setBounceEnabled(true);
                SnsMethodCalculate.markStartTimeMs("access$updateRvState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
                SnsMethodCalculate.markStartTimeMs("updateRvState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
                if (snsAlbumPickerUI.W6().getItemCount() > 0) {
                    snsAlbumPickerUI.T6().setVisibility(0);
                    snsAlbumPickerUI.X6().setVisibility(8);
                } else {
                    snsAlbumPickerUI.T6().setVisibility(4);
                    snsAlbumPickerUI.X6().setVisibility(0);
                    snsAlbumPickerUI.X6().setText(snsAlbumPickerUI.getString(R.string.j96));
                    if (!snsAlbumPickerUI.f160214q) {
                        snsAlbumPickerUI.X6().setText(snsAlbumPickerUI.getString(R.string.j98));
                    }
                }
                SnsMethodCalculate.markEndTimeMs("updateRvState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
                SnsMethodCalculate.markEndTimeMs("access$updateRvState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            } else {
                SnsAlbumPickerUI.R6(snsAlbumPickerUI).G(respMinSeq);
                SnsAlbumPickerUI.R6(snsAlbumPickerUI).O();
                if (SnsAlbumPickerUI.S6(snsAlbumPickerUI)) {
                    SnsAlbumPickerUI.O6(snsAlbumPickerUI);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsEventCallback$1");
    }

    @Override // cw3.i0
    public void W5(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsEventCallback$1");
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsEventCallback$1");
    }

    @Override // cw3.i0
    public void X3(String str, String str2, boolean z16, int i16, cw3.z zVar, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onOtherAddSize", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsEventCallback$1");
        q3 q3VarSd = l4.sd();
        int i17 = SnsAlbumPickerUI.I;
        SnsMethodCalculate.markStartTimeMs("access$getUpdateAdapterRunnable$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        Runnable runnable = this.f275382d.E;
        SnsMethodCalculate.markEndTimeMs("access$getUpdateAdapterRunnable$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        q3VarSd.removeCallbacks(runnable);
        SnsMethodCalculate.markEndTimeMs("onOtherAddSize", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsEventCallback$1");
    }

    @Override // cw3.i0
    public void w2(String respMinSeq, boolean z16, int i16, cw3.z pullSns) {
        SnsMethodCalculate.markStartTimeMs("onFpSetSize", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsEventCallback$1");
        kotlin.jvm.internal.o.g(respMinSeq, "respMinSeq");
        kotlin.jvm.internal.o.g(pullSns, "pullSns");
        int i17 = SnsAlbumPickerUI.I;
        SnsMethodCalculate.markStartTimeMs("access$getMLoadingLoop$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsAlbumPickerUI snsAlbumPickerUI = this.f275382d;
        int i18 = snsAlbumPickerUI.f160212o;
        SnsMethodCalculate.markEndTimeMs("access$getMLoadingLoop$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markStartTimeMs("access$setMLoadingLoop$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        snsAlbumPickerUI.f160212o = i18 + 1;
        SnsMethodCalculate.markEndTimeMs("access$setMLoadingLoop$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsAlbumPickerUI.R6(snsAlbumPickerUI).C(respMinSeq);
        m2.j("MicroMsg.SnsAlbumPickerUI", "onFpSetSize , respMinSeq=" + respMinSeq + " , currentLimitSeq=" + SnsAlbumPickerUI.R6(snsAlbumPickerUI).v() + " pullSns.isDownAll = " + pullSns.i(), null);
        g0 g0VarR6 = SnsAlbumPickerUI.R6(snsAlbumPickerUI);
        String strO = pullSns.o();
        if (strO == null) {
            strO = "";
        }
        g0VarR6.y(true, strO);
        SnsAlbumPickerUI.R6(snsAlbumPickerUI).G(respMinSeq);
        SnsAlbumPickerUI.R6(snsAlbumPickerUI).O();
        if (z16 || !x8.K0(pullSns.o())) {
            SnsAlbumPickerUI.R6(snsAlbumPickerUI).P(true);
        } else {
            if (pullSns.g() != 0) {
                rg0.j1.u().d().x(y2.USERINFO_SNS_RECENT_LIMITED_ID_LONG_SYNC, Long.valueOf(pullSns.g()));
                SnsAlbumPickerUI.R6(snsAlbumPickerUI).A(pullSns.g());
            }
            SnsAlbumPickerUI.P6(snsAlbumPickerUI).postDelayed(new z1(snsAlbumPickerUI, pullSns), 1000L);
            boolean z17 = !pullSns.i();
            SnsMethodCalculate.markStartTimeMs("access$setMHasMore$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            snsAlbumPickerUI.f160214q = z17;
            SnsMethodCalculate.markEndTimeMs("access$setMHasMore$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            if (SnsAlbumPickerUI.Q6(snsAlbumPickerUI) && SnsAlbumPickerUI.S6(snsAlbumPickerUI)) {
                SnsAlbumPickerUI.O6(snsAlbumPickerUI);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onFpSetSize", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsEventCallback$1");
    }
}

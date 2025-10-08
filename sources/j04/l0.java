package j04;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public final class l0 extends com.tencent.mm.plugin.sns.ui.o {

    /* renamed from: c, reason: collision with root package name */
    public final int f275444c;

    /* renamed from: d, reason: collision with root package name */
    public final k0 f275445d;

    /* renamed from: e, reason: collision with root package name */
    public final String f275446e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f275447f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f275448g;

    /* renamed from: h, reason: collision with root package name */
    public String f275449h;

    /* renamed from: i, reason: collision with root package name */
    public String f275450i;

    public l0(int i16, k0 k0Var, String mUserName, boolean z16) {
        kotlin.jvm.internal.o.g(mUserName, "mUserName");
        this.f275444c = i16;
        this.f275445d = k0Var;
        this.f275446e = mUserName;
        this.f275447f = z16;
        this.f275448g = new LinkedList();
        this.f275449h = "";
        this.f275450i = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0290  */
    @Override // com.tencent.mm.plugin.sns.ui.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List b() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 932
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j04.l0.b():java.util.List");
    }

    @Override // com.tencent.mm.plugin.sns.ui.o
    public void c(List list) {
        SnsMethodCalculate.markStartTimeMs("publicNotify", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterHelper");
        kotlin.jvm.internal.o.g(list, "list");
        k0 k0Var = this.f275445d;
        if (k0Var != null) {
            SnsMethodCalculate.markStartTimeMs("onLoadDataFinish", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$initSnsAlbumAdapterHelper$1");
            g0 g0Var = ((z) k0Var).f275501a;
            g0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("updateAdapterData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            SnsMethodCalculate.markStartTimeMs("updateByDataSetChange", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            if (list.isEmpty()) {
                SnsMethodCalculate.markEndTimeMs("updateByDataSetChange", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            } else {
                g0Var.N();
                int size = g0Var.J().size();
                g0Var.J().addAll(list);
                g0Var.notifyItemRangeInserted(size, g0Var.J().size() - size);
                SnsMethodCalculate.markEndTimeMs("updateByDataSetChange", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            }
            SnsMethodCalculate.markEndTimeMs("updateAdapterData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            SnsMethodCalculate.markStartTimeMs("getMLoadDataFinishCallback", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            k kVar = g0Var.f275420p;
            SnsMethodCalculate.markEndTimeMs("getMLoadDataFinishCallback", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            if (kVar != null) {
                SnsMethodCalculate.markStartTimeMs("onLoadDataFinish", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initPickerAdapter$2");
                m2.j("MicroMsg.SnsAlbumPickerUI", "Adapter onLoadDataFinish callback to UI \uff0clist count = " + list.size(), null);
                boolean zIsEmpty = list.isEmpty();
                SnsAlbumPickerUI snsAlbumPickerUI = ((i1) kVar).f275439a;
                if (!zIsEmpty || SnsAlbumPickerUI.R6(snsAlbumPickerUI).getItemCount() > 0) {
                    SnsAlbumPickerUI.P6(snsAlbumPickerUI).setVisibility(0);
                    SnsMethodCalculate.markStartTimeMs("access$getMStateDataTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
                    TextView textViewX6 = snsAlbumPickerUI.X6();
                    SnsMethodCalculate.markEndTimeMs("access$getMStateDataTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
                    textViewX6.setVisibility(8);
                } else {
                    SnsAlbumPickerUI.P6(snsAlbumPickerUI).setVisibility(4);
                    SnsMethodCalculate.markStartTimeMs("access$getMStateDataTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
                    TextView textViewX62 = snsAlbumPickerUI.X6();
                    SnsMethodCalculate.markEndTimeMs("access$getMStateDataTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
                    textViewX62.setVisibility(0);
                    if (!SnsAlbumPickerUI.Q6(snsAlbumPickerUI)) {
                        SnsMethodCalculate.markStartTimeMs("access$getMStateDataTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
                        TextView textViewX63 = snsAlbumPickerUI.X6();
                        SnsMethodCalculate.markEndTimeMs("access$getMStateDataTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
                        textViewX63.setText(snsAlbumPickerUI.getString(R.string.j98));
                    }
                }
                if (list.isEmpty() && SnsAlbumPickerUI.Q6(snsAlbumPickerUI)) {
                    SnsAlbumPickerUI.O6(snsAlbumPickerUI);
                }
                SnsMethodCalculate.markEndTimeMs("onLoadDataFinish", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initPickerAdapter$2");
            }
            if (!g0.H(g0Var).isEmpty()) {
                long j16 = ((f2) ph5.n0.g0(g0.H(g0Var))).a().field_snsId;
            }
            g0Var.v();
            SnsMethodCalculate.markEndTimeMs("onLoadDataFinish", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$initSnsAlbumAdapterHelper$1");
        }
        SnsMethodCalculate.markEndTimeMs("publicNotify", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterHelper");
    }

    public final boolean d(f2 info) {
        SnsMethodCalculate.markStartTimeMs("isLoadingInfo", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterHelper");
        kotlin.jvm.internal.o.g(info, "info");
        boolean z16 = kotlin.jvm.internal.o.b(info.b().f408099d, "-4") && info.a().getCreateTime() == -4 && info.a().getTypeFlag() == -4;
        SnsMethodCalculate.markEndTimeMs("isLoadingInfo", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterHelper");
        return z16;
    }

    public final boolean e(f2 info) {
        SnsMethodCalculate.markStartTimeMs("isTimeInfo", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterHelper");
        kotlin.jvm.internal.o.g(info, "info");
        boolean z16 = kotlin.jvm.internal.o.b(info.b().f408099d, "-1") && info.a().getCreateTime() == -1 && info.a().getTypeFlag() == -1;
        SnsMethodCalculate.markEndTimeMs("isTimeInfo", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterHelper");
        return z16;
    }
}

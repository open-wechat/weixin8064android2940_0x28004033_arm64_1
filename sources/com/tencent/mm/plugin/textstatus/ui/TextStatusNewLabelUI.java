package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ExpandableListView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusNewLabelUI;", "Lcom/tencent/mm/plugin/sns/ui/visiblerange/BaseSelectVisibleRangeUI;", "Lp04/p;", "<init>", "()V", "com/tencent/mm/plugin/textstatus/ui/rc", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class TextStatusNewLabelUI extends BaseSelectVisibleRangeUI implements p04.p {
    public static final /* synthetic */ int K = 0;
    public rc H;
    public final String F = "MicroMsg.TextStatusNewLabelUI";
    public final oh5.g G = oh5.h.a(new tc(this));
    public final oh5.g I = oh5.h.a(new sc(this));

    /* renamed from: J, reason: collision with root package name */
    public final oh5.g f163718J = oh5.h.a(new uc(this));

    /* JADX WARN: Removed duplicated region for block: B:30:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p04.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean E3() {
        /*
            Method dump skipped, instructions count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.TextStatusNewLabelUI.E3():boolean");
    }

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI
    public com.tencent.mm.plugin.sns.ui.x6 P6(Context context, p04.o resCollector) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(resCollector, "resCollector");
        return e7();
    }

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI
    public p04.o Q6() throws Resources.NotFoundException {
        Intent intent = getIntent();
        S6();
        int intExtra = intent.getIntExtra("KLabel_range_index", 0);
        S6();
        CharSequence charSequenceI = "";
        if (intExtra != 0) {
            return new bf(-1, "");
        }
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ArrayList<String> lastRangeUserList = f7().f164250c;
        ArrayList<String> lastRangeLabelIdList = f7().f164249b;
        kotlin.jvm.internal.o.g(lastRangeUserList, "lastRangeUserList");
        kotlin.jvm.internal.o.g(lastRangeLabelIdList, "lastRangeLabelIdList");
        if (!lastRangeUserList.isEmpty() || !lastRangeLabelIdList.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            int iMin = Math.min(lastRangeLabelIdList.size() + lastRangeUserList.size(), 20);
            for (String str : lastRangeLabelIdList) {
                if (arrayList.size() >= iMin) {
                    break;
                }
                if (!hashSet.contains(str) && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    String strG = ((kz2.b) lz2.a.a()).g(str);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strG) || com.tencent.mm.sdk.platformtools.x8.L0(((kz2.b) lz2.a.a()).j(str))) {
                        strG = "";
                    }
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strG)) {
                        kotlin.jvm.internal.o.d(strG);
                        arrayList.add(0, strG);
                        hashSet.add(str);
                    }
                }
            }
            for (String username : lastRangeUserList) {
                if (arrayList.size() >= iMin) {
                    break;
                }
                kotlin.jvm.internal.o.g(username, "username");
                ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                String strE = nt0.x1.e(username);
                if (com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
                    com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(username, true);
                    strE = (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.k2())) ? "" : d3VarN.k2();
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
                    kotlin.jvm.internal.o.d(strE);
                    arrayList.add(strE);
                }
            }
            String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(arrayList, com.tencent.mm.sdk.platformtools.a3.j(R.string.jbm));
            String string = context.getResources().getString(R.string.jfk);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{strC1}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            charSequenceI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2);
        }
        return new bf(f7().f164248a, charSequenceI);
    }

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI
    public void R6(Intent intent) {
        if (intent != null) {
            intent.putExtra("k_last_range_user_clicked", e7().C);
        }
        super.R6(intent);
    }

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI
    public boolean Y6(ExpandableListView expandableListView, View view, int i16, long j16) {
        int i17 = this.f160819s.i(this.f160818r.f161659k);
        int iN = this.f160819s.n(i16);
        boolean zY6 = super.Y6(expandableListView, view, i16, j16);
        if (iN == 5) {
            int i18 = f7().f164248a;
            ArrayList arrayList = f7().f164249b;
            ArrayList arrayList2 = f7().f164250c;
            boolean zO = this.f160819s.o(i18, 2);
            ArrayList arrayList3 = this.f160813m;
            String str = this.f160808e;
            if (zO) {
                arrayList3.addAll(arrayList);
                this.f160818r.f161662n.clear();
                this.f160818r.f161662n.addAll(arrayList);
                this.f160812i = com.tencent.mm.sdk.platformtools.x8.c1(this.f160818r.f161662n, str);
                this.f160818r.e();
                this.f160818r.f161664p = arrayList2;
            } else if (this.f160819s.o(i18, 3)) {
                arrayList3.addAll(arrayList);
                this.f160818r.f161663o.clear();
                this.f160818r.f161663o.addAll(arrayList);
                this.f160812i = com.tencent.mm.sdk.platformtools.x8.c1(this.f160818r.f161663o, str);
                this.f160818r.d();
                this.f160818r.f161665q = arrayList2;
            }
            int i19 = this.f160819s.i(f7().f164248a);
            e7().C = true;
            boolean zIsGroupExpanded = this.f160809f.isGroupExpanded(i19);
            e7().f161659k = f7().f164248a;
            String str2 = "handleOnGroupClick: last group visibleState:" + f7().f164248a + ", pos:" + i19 + ", hadExpand:" + zIsGroupExpanded;
            String str3 = this.F;
            com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
            int i26 = f7().f164248a;
            com.tencent.mm.sdk.platformtools.m2.j(str3, "checkEnableOptionMenu: targetState=" + i26, null);
            if (i26 == 2) {
                enableOptionMenu(a7());
            } else if (i26 != 3) {
                enableOptionMenu(true);
            } else {
                enableOptionMenu(Z6());
            }
            if (!zIsGroupExpanded) {
                if (i17 != i19 && this.f160809f.isGroupExpanded(i17)) {
                    this.f160809f.c(i17);
                }
                this.f160809f.d(i19);
                return true;
            }
            e7().notifyDataSetChanged();
        }
        return zY6;
    }

    public final pb e7() {
        return (pb) ((oh5.n) this.I).getValue();
    }

    public final q f7() {
        return (q) ((oh5.n) this.f163718J).getValue();
    }

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("setDynamicChangeVisibleRange", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        this.A = this;
        SnsMethodCalculate.markEndTimeMs("setDynamicChangeVisibleRange", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        com.tencent.mm.sdk.platformtools.m2.j(this.F, "onCreate: isFromFeedEditUI " + ((Boolean) ((oh5.n) this.G).getValue()).booleanValue(), null);
        super.onCreate(bundle);
        this.H = new rc(new WeakReference(this));
        rg0.j1.n().f345592b.a(5293, this.H);
    }

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.n().f345592b.s(5293, this.H);
    }

    @Override // p04.p
    public boolean s6() {
        boolean zU2;
        boolean z16;
        boolean zU22;
        Intent intent = getIntent();
        S6();
        int intExtra = intent.getIntExtra("KLabel_range_index", 0);
        String stringExtra = intent.getStringExtra("Kother_user_name_list");
        String str = this.f160808e;
        List<String> listO1 = com.tencent.mm.sdk.platformtools.x8.O1(stringExtra, str);
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("label_id");
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>();
        }
        BaseSelectVisibleRangeUI.O6(stringArrayListExtra);
        kotlin.jvm.internal.o.d(listO1);
        b7();
        this.f160820t = intExtra;
        this.f160818r.f161663o.clear();
        if (intExtra == 2) {
            this.f160818r.f161662n.clear();
            for (String str2 : stringArrayListExtra) {
                SnsMethodCalculate.markStartTimeMs("isValidLabel", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    SnsMethodCalculate.markEndTimeMs("isValidLabel", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                    z16 = false;
                } else {
                    List listJ = ((kz2.b) lz2.a.a()).j(String.valueOf(str2));
                    z16 = (listJ != null ? listJ.size() : 0) > 0;
                    SnsMethodCalculate.markEndTimeMs("isValidLabel", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                }
                if (z16) {
                    this.f160818r.f161662n.add(str2);
                }
            }
            ArrayList mIncludeLabel = this.f160818r.f161662n;
            kotlin.jvm.internal.o.f(mIncludeLabel, "mIncludeLabel");
            if (!mIncludeLabel.isEmpty()) {
                this.f160812i = com.tencent.mm.sdk.platformtools.x8.c1(this.f160818r.f161662n, str);
            }
            this.f160818r.e();
            for (String str3 : listO1) {
                SnsMethodCalculate.markStartTimeMs("isValidContact", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                    SnsMethodCalculate.markEndTimeMs("isValidContact", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                    zU2 = false;
                } else {
                    zU2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str3, true).u2();
                    SnsMethodCalculate.markEndTimeMs("isValidContact", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                }
                if (zU2) {
                    this.f160818r.f161664p.add(str3);
                }
            }
            this.f160814n = com.tencent.mm.sdk.platformtools.x8.c1(this.f160818r.f161664p, str);
        } else if (intExtra == 3) {
            Iterator<String> it = stringArrayListExtra.iterator();
            while (it.hasNext()) {
                this.f160818r.f161663o.add(it.next().toString());
            }
            ArrayList mExcludeLabel = this.f160818r.f161663o;
            kotlin.jvm.internal.o.f(mExcludeLabel, "mExcludeLabel");
            if (!mExcludeLabel.isEmpty()) {
                this.f160812i = com.tencent.mm.sdk.platformtools.x8.c1(this.f160818r.f161663o, str);
            }
            this.f160818r.d();
            for (String str4 : listO1) {
                SnsMethodCalculate.markStartTimeMs("isValidContact", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                if (com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
                    SnsMethodCalculate.markEndTimeMs("isValidContact", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                    zU22 = false;
                } else {
                    zU22 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str4, true).u2();
                    SnsMethodCalculate.markEndTimeMs("isValidContact", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                }
                if (zU22) {
                    this.f160818r.f161665q.add(str4);
                }
            }
            this.f160814n = com.tencent.mm.sdk.platformtools.x8.c1(this.f160818r.f161665q, str);
        }
        return true;
    }

    @Override // p04.p
    public boolean u6() {
        return ((Boolean) ((oh5.n) this.G).getValue()).booleanValue();
    }
}

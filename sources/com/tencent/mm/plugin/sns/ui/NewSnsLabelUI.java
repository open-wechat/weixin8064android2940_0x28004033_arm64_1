package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetSnsObjectDetailEvent;
import com.tencent.mm.autogen.events.ReturnSnsObjectDetailEvent;
import com.tencent.mm.autogen.events.SnsPostInfoEvent;
import com.tencent.mm.autogen.mmdata.rpt.TimelineGroupUserBehaviorStruct;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import wq4.tw5;

/* loaded from: classes4.dex */
public class NewSnsLabelUI extends BaseSelectVisibleRangeUI implements p04.p {
    public static final /* synthetic */ int Q = 0;
    public v6 I;

    /* renamed from: J, reason: collision with root package name */
    public ReturnSnsObjectDetailEventListener f156672J;
    public boolean F = false;
    public int G = -1;
    public Long H = -1L;
    public long K = 0;
    public boolean L = false;
    public final IListener M = new IListener<SnsPostInfoEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.sns.ui.NewSnsLabelUI.1
        {
            this.__eventId = 1901115748;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$1");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$1");
            long j16 = ((SnsPostInfoEvent) iEvent).f52169g.f213334b;
            StringBuilder sb6 = new StringBuilder("on sns post success, postId = ");
            sb6.append(j16);
            sb6.append(", sns local id = ");
            int i16 = NewSnsLabelUI.Q;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
            NewSnsLabelUI newSnsLabelUI = NewSnsLabelUI.this;
            int i17 = newSnsLabelUI.G;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
            sb6.append(i17);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", sb6.toString(), null);
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
            int i18 = newSnsLabelUI.G;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
            if (i18 == j16) {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                boolean z16 = newSnsLabelUI.L;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                if (z16) {
                    SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                    newSnsLabelUI.c7();
                    SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$1");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$1");
            return false;
        }
    };
    public long N = 0;
    public long P = 0;

    public static class ReturnSnsObjectDetailEventListener extends IListener<ReturnSnsObjectDetailEvent> {

        /* renamed from: d, reason: collision with root package name */
        public final WeakReference f156674d;

        public ReturnSnsObjectDetailEventListener(MMActivity mMActivity) {
            super(com.tencent.mm.app.b0.f50648d);
            this.f156674d = new WeakReference(mMActivity);
            this.__eventId = -1656522510;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$ReturnSnsObjectDetailEventListener");
            ReturnSnsObjectDetailEvent returnSnsObjectDetailEvent = (ReturnSnsObjectDetailEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$ReturnSnsObjectDetailEventListener");
            boolean z16 = false;
            if (returnSnsObjectDetailEvent == null) {
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$ReturnSnsObjectDetailEventListener");
            } else {
                WeakReference weakReference = this.f156674d;
                NewSnsLabelUI newSnsLabelUI = (weakReference == null || weakReference.get() == null || !(weakReference.get() instanceof NewSnsLabelUI)) ? null : (NewSnsLabelUI) weakReference.get();
                if (newSnsLabelUI == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "ReturnSnsObjectDetailEvent callback, but NewSnsLabelUI not alive !!", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$ReturnSnsObjectDetailEventListener");
                } else {
                    SnsObject snsObject = returnSnsObjectDetailEvent.f52058g.f212437a;
                    if (snsObject != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "ReturnSnsObjectDetailEvent callback, snsobject id:%s", Long.valueOf(snsObject.Id));
                        int i16 = NewSnsLabelUI.Q;
                        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                        newSnsLabelUI.f7(snsObject);
                        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                        SnsMethodCalculate.markStartTimeMs("refreshAdapter", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
                        xi xiVar = newSnsLabelUI.f160818r;
                        int i17 = newSnsLabelUI.f160820t;
                        xiVar.f161659k = i17;
                        if (newSnsLabelUI.f160819s.o(i17, 2)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseSelectVisibleRangeUI", "refreshAdapter: SavedSelect:%d, expand INCLUDE", Integer.valueOf(newSnsLabelUI.f160820t));
                            newSnsLabelUI.f160809f.expandGroup(newSnsLabelUI.f160819s.i(2));
                        } else if (newSnsLabelUI.f160819s.o(newSnsLabelUI.f160818r.f161659k, 3)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseSelectVisibleRangeUI", "refreshAdapter: SavedSelect:%d, expand EXCLUDE", Integer.valueOf(newSnsLabelUI.f160820t));
                            newSnsLabelUI.f160809f.expandGroup(newSnsLabelUI.f160819s.i(3));
                        }
                        newSnsLabelUI.f160818r.notifyDataSetChanged();
                        SnsMethodCalculate.markEndTimeMs("refreshAdapter", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
                        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                    } else {
                        tw4.e1.s(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.sdk.platformtools.a3.j(R.string.f48982jb4), "", new w6(this, newSnsLabelUI));
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$ReturnSnsObjectDetailEventListener");
                    z16 = true;
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$ReturnSnsObjectDetailEventListener");
            return z16;
        }
    }

    public static boolean e7(Context context, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("jumpToSnsLabelUI", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "jumpToSnsLabelUI snsLocalId:%d scene:%s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 <= 0) {
            SnsMethodCalculate.markEndTimeMs("jumpToSnsLabelUI", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("key_from_sns_feed_id", i16);
        intent.setClass(context, NewSnsLabelUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/NewSnsLabelUI", "jumpToSnsLabelUI", "(Landroid/content/Context;II)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/sns/ui/NewSnsLabelUI", "jumpToSnsLabelUI", "(Landroid/content/Context;II)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.E().D = i17;
        SnsMethodCalculate.markEndTimeMs("jumpToSnsLabelUI", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        return true;
    }

    @Override // p04.p
    public boolean E3() {
        boolean z16;
        int i16;
        Iterator it;
        Iterator it5;
        SnsMethodCalculate.markStartTimeMs("dynamicChangeVisibleRange", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "dynamicChangeVisibleRange start", null);
        d7();
        SnsInfo snsInfoG1 = com.tencent.mm.plugin.sns.model.l4.ic().G1(this.G);
        long j16 = snsInfoG1 == null ? 0L : snsInfoG1.field_snsId;
        this.H = Long.valueOf(j16);
        if (j16 != 0) {
            SnsMethodCalculate.markStartTimeMs("changeVisible", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
            tw5 tw5Var = new tw5();
            if (this.f160819s.o(this.f160818r.f161659k, 2)) {
                tw5Var.f411129o = 3;
                tw5Var.f411125h = this.f160818r.f161664p.size();
                Iterator it6 = this.f160818r.f161664p.iterator();
                while (it6.hasNext()) {
                    tw5Var.f411126i.add(yy0.j1.i((String) it6.next()));
                }
                tw5Var.f411127m = this.f160818r.f161662n.size();
                Iterator it7 = this.f160818r.f161662n.iterator();
                i16 = 0;
                while (it7.hasNext()) {
                    String str = (String) it7.next();
                    try {
                        tw5Var.f411128n.add(Integer.valueOf(Integer.parseInt(str)));
                        it5 = it7;
                    } catch (Exception e16) {
                        it5 = it7;
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NewSnsLabelUI", e16, "SnsObjectOpChangeVisibility parse error", new Object[0]);
                    }
                    com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                    int i17 = this.f160818r.f161659k;
                    l0Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("checkSearchLabelOfDynaLabel", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                    Set setZ = l0Var.z(i17);
                    boolean z17 = setZ != null && setZ.contains(str);
                    SnsMethodCalculate.markEndTimeMs("checkSearchLabelOfDynaLabel", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                    if (z17) {
                        i16++;
                    }
                    it7 = it5;
                }
                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.E().M = i16;
            } else if (this.f160819s.o(this.f160818r.f161659k, 3)) {
                tw5Var.f411129o = 4;
                tw5Var.f411121d = this.f160818r.f161665q.size();
                Iterator it8 = this.f160818r.f161665q.iterator();
                while (it8.hasNext()) {
                    tw5Var.f411122e.add(yy0.j1.i((String) it8.next()));
                }
                tw5Var.f411123f = this.f160818r.f161663o.size();
                Iterator it9 = this.f160818r.f161663o.iterator();
                i16 = 0;
                while (it9.hasNext()) {
                    String str2 = (String) it9.next();
                    try {
                        tw5Var.f411124g.add(Integer.valueOf(Integer.parseInt(str2)));
                        it = it9;
                    } catch (Exception e17) {
                        it = it9;
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NewSnsLabelUI", e17, "SnsObjectOpChangeVisibility parse error", new Object[0]);
                    }
                    com.tencent.mm.plugin.sns.statistics.l0 l0Var2 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                    int i18 = this.f160818r.f161659k;
                    l0Var2.getClass();
                    SnsMethodCalculate.markStartTimeMs("checkSearchLabelOfDynaLabel", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                    Set setZ2 = l0Var2.z(i18);
                    boolean z18 = setZ2 != null && setZ2.contains(str2);
                    SnsMethodCalculate.markEndTimeMs("checkSearchLabelOfDynaLabel", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                    if (z18) {
                        i16++;
                    }
                    it9 = it;
                }
                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.E().M = i16;
            } else {
                if (this.f160819s.o(this.f160818r.f161659k, 0)) {
                    tw5Var.f411129o = 1;
                } else if (this.f160819s.o(this.f160818r.f161659k, 1)) {
                    tw5Var.f411129o = 2;
                }
                i16 = 0;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "dynamicChangeVisibleRange: selectVisibleState:%d\uff0c matchLabelCountFromSearch:%d", Integer.valueOf(this.f160818r.f161659k), Integer.valueOf(i16));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "dynamicChangeVisibleRange opChangeVisibility:%s", " OpType:" + tw5Var.f411129o + " GroupUserCount:" + tw5Var.f411125h + " BlackListCount:" + tw5Var.f411121d + " BlackContactTagIdListCount:" + tw5Var.f411123f + " GroupContactTagIdListCount:" + tw5Var.f411127m);
            SnsMethodCalculate.markStartTimeMs("updateInTransform", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            this.f160822v = true;
            SnsMethodCalculate.markEndTimeMs("updateInTransform", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            com.tencent.mm.plugin.sns.model.q2 q2Var = new com.tencent.mm.plugin.sns.model.q2(j16, tw5Var);
            rg0.j1.i();
            rg0.j1.n().f345592b.g(q2Var);
            SnsMethodCalculate.markEndTimeMs("changeVisible", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
            this.L = false;
            z16 = true;
        } else {
            z16 = true;
            this.L = true;
        }
        SnsMethodCalculate.markEndTimeMs("dynamicChangeVisibleRange", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI
    public p04.o Q6() {
        SnsMethodCalculate.markStartTimeMs("createSelectVisibleResCollectorInstance", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        p04.s sVar = new p04.s();
        SnsMethodCalculate.markEndTimeMs("createSelectVisibleResCollectorInstance", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        return sVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI
    public void W6() {
        SnsMethodCalculate.markStartTimeMs("gotoSelectContact", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        super.W6();
        this.N = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("gotoSelectContact", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI
    public void X6() {
        SnsMethodCalculate.markStartTimeMs("gotoSelectLabel", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        super.X6();
        this.P = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("gotoSelectLabel", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f7(com.tencent.mm.protocal.protobuf.SnsObject r14) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.NewSnsLabelUI.f7(com.tencent.mm.protocal.protobuf.SnsObject):boolean");
    }

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        super.onActivityResult(i16, i17, intent);
        if (i16 == 4003) {
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            long jCurrentTimeMillis = l0Var.E().I + (System.currentTimeMillis() - this.N);
            l0Var.E().I = jCurrentTimeMillis;
            if (this.F && intent != null) {
                String stringExtra = intent.getStringExtra("Select_Contact");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                    l0Var.a0(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(",")));
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "setSelectFriendDuration %d", Long.valueOf(jCurrentTimeMillis));
        } else if (i16 == 4005) {
            com.tencent.mm.plugin.sns.statistics.l0 l0Var2 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            long jCurrentTimeMillis2 = l0Var2.E().L + (System.currentTimeMillis() - this.P);
            l0Var2.E().L = jCurrentTimeMillis2;
            if (this.F && intent != null) {
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("label_id");
                SnsMethodCalculate.markStartTimeMs("updateSelectedLabelReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                if (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
                    SnsMethodCalculate.markEndTimeMs("updateSelectedLabelReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                } else {
                    l0Var2.f155135m.f58333w += stringArrayListExtra.size();
                    TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct = l0Var2.f155135m;
                    timelineGroupUserBehaviorStruct.C = timelineGroupUserBehaviorStruct.b("SelectedLabelidList", com.tencent.mm.sdk.platformtools.x8.c1(stringArrayListExtra, ";"), true);
                    StringBuilder sb6 = new StringBuilder();
                    for (String str : stringArrayListExtra) {
                        List listJ = ((kz2.b) lz2.a.a()).j(str);
                        String strG = ((kz2.b) lz2.a.a()).g(str);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsReportHelper", "select label:%s name:%s count:%d", str, strG, Integer.valueOf(listJ.size()));
                        sb6.append(strG);
                        sb6.append("|");
                        sb6.append(listJ.size());
                        sb6.append(";");
                    }
                    TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct2 = l0Var2.f155135m;
                    timelineGroupUserBehaviorStruct2.f58334x = timelineGroupUserBehaviorStruct2.b("SelectedLabelList", sb6.toString(), true);
                    SnsMethodCalculate.markEndTimeMs("updateSelectedLabelReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "setDynamicLabelDuration %d", Long.valueOf(jCurrentTimeMillis2));
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        this.F = getIntent().hasExtra("key_from_sns_feed_id");
        this.G = getIntent().getIntExtra("key_from_sns_feed_id", -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "onCreate isFromFeedDialog:%b", Boolean.valueOf(this.F));
        SnsMethodCalculate.markStartTimeMs("setDynamicChangeVisibleRange", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        this.A = this;
        SnsMethodCalculate.markEndTimeMs("setDynamicChangeVisibleRange", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        this.I = new v6(new WeakReference(this));
        ReturnSnsObjectDetailEventListener returnSnsObjectDetailEventListener = new ReturnSnsObjectDetailEventListener(this);
        this.f156672J = returnSnsObjectDetailEventListener;
        returnSnsObjectDetailEventListener.alive();
        super.onCreate(bundle);
        if (this.F) {
            updateOptionMenuText(0, getString(R.string.j_e));
        }
        this.M.alive();
        this.K = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "onDestroy", null);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(218, this.I);
        this.f156672J.dead();
        this.M.dead();
        super.onDestroy();
        if (u6()) {
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.Q();
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "onResume", null);
        super.onResume();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "onStop", null);
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.E().H = System.currentTimeMillis() - this.K;
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
    }

    @Override // p04.p
    public boolean s6() {
        SnsMethodCalculate.markStartTimeMs("initFromFeedInfo", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        rg0.j1.i();
        rg0.j1.n().f345592b.a(218, this.I);
        GetSnsObjectDetailEvent getSnsObjectDetailEvent = new GetSnsObjectDetailEvent();
        getSnsObjectDetailEvent.f51757g.f213588a = this.G;
        getSnsObjectDetailEvent.e();
        SnsObject snsObject = getSnsObjectDetailEvent.f51758h.f213669a;
        if (snsObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "[initFromFeedInfo] get snsObject null,try request objectdetail, show loading", null);
            d7();
        }
        boolean zF7 = f7(snsObject);
        SnsMethodCalculate.markEndTimeMs("initFromFeedInfo", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        return zF7;
    }

    @Override // p04.p
    public boolean u6() {
        SnsMethodCalculate.markStartTimeMs("isNeedDynamicChangeVisibleRange", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        boolean z16 = this.F;
        SnsMethodCalculate.markEndTimeMs("isNeedDynamicChangeVisibleRange", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
        return z16;
    }
}

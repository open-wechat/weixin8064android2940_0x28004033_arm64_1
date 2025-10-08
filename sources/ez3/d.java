package ez3;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import c75.s0;
import com.tencent.mm.autogen.events.SnsClickUnreadBtnEvent;
import com.tencent.mm.autogen.events.SnsScrollEvent;
import com.tencent.mm.autogen.mmdata.rpt.TimelineMissReadJumpBtnClickActionStruct;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.h0;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import iw1.f0;
import java.util.ArrayList;
import java.util.Iterator;
import mt3.u1;
import pb3.i0;
import ph5.c0;
import pw3.x0;
import wk5.e0;

/* loaded from: classes4.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ImproveUnreadTierView f224695d;

    /* renamed from: e */
    public final /* synthetic */ int f224696e;

    /* renamed from: f */
    public final /* synthetic */ int f224697f;

    /* renamed from: g */
    public final /* synthetic */ nz3.p f224698g;

    /* renamed from: h */
    public final /* synthetic */ ImproveDataUIC f224699h;

    public d(ImproveUnreadTierView improveUnreadTierView, int i16, int i17, nz3.p pVar, ImproveDataUIC improveDataUIC) {
        this.f224695d = improveUnreadTierView;
        this.f224696e = i16;
        this.f224697f = i17;
        this.f224698g = pVar;
        this.f224699h = improveDataUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        v vVar;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$showUnreadTierView$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/component/unread/ImproveUnreadTierView$showUnreadTierView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ImproveUnreadTierView.f159102i;
        SnsMethodCalculate.markStartTimeMs("access$getHolder$p", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        ImproveUnreadTierView improveUnreadTierView = this.f224695d;
        s0 s0Var = improveUnreadTierView.f159106g;
        SnsMethodCalculate.markEndTimeMs("access$getHolder$p", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
        u1.a(204, (s0Var != null ? s0Var.getAdapterPosition() : 0) - 1);
        hz3.e eVar = hz3.e.f265863a;
        SnsMethodCalculate.markStartTimeMs("setUnreadTierClicked", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        hz3.e.f265870h = true;
        SnsMethodCalculate.markEndTimeMs("setUnreadTierClicked", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        int i17 = this.f224696e;
        int i18 = i17 - this.f224697f;
        Context context = improveUnreadTierView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ImproveUnreadUIC improveUnreadUIC = (ImproveUnreadUIC) zVar.a((AppCompatActivity) context).a(ImproveUnreadUIC.class);
        improveUnreadUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("unreadBtnClick", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        nz3.p info = this.f224698g;
        kotlin.jvm.internal.o.g(info, "info");
        improveUnreadUIC.f159120q++;
        SnsMethodCalculate.markStartTimeMs("unreadBtnClickReport", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        v vVar2 = improveUnreadUIC.f159114h;
        if (vVar2 == null) {
            SnsMethodCalculate.markEndTimeMs("unreadBtnClickReport", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
            str = "onClick";
            str2 = "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$showUnreadTierView$2";
            vVar = null;
        } else {
            TimelineMissReadJumpBtnClickActionStruct timelineMissReadJumpBtnClickActionStruct = new TimelineMissReadJumpBtnClickActionStruct();
            timelineMissReadJumpBtnClickActionStruct.f58337d = timelineMissReadJumpBtnClickActionStruct.b("SessionId", ((by1.g) ((f0) n0.c(f0.class))).sa(), true);
            timelineMissReadJumpBtnClickActionStruct.f58338e = info.G0();
            timelineMissReadJumpBtnClickActionStruct.f58339f = x0.E0((String) ph5.n0.V(vVar2.a()));
            timelineMissReadJumpBtnClickActionStruct.f58340g = 1L;
            timelineMissReadJumpBtnClickActionStruct.f58341h = i18;
            timelineMissReadJumpBtnClickActionStruct.f58344k = timelineMissReadJumpBtnClickActionStruct.b("JumpBreakLayerExposureFeeds", "", true);
            a2 a2VarIc = l4.ic();
            if ((a2VarIc != null ? a2VarIc.K1((String) ph5.n0.V(vVar2.a())) : null) != null) {
                timelineMissReadJumpBtnClickActionStruct.f58346m = System.currentTimeMillis() - r3.getCreateTime();
            }
            ArrayList arrayList2 = new ArrayList();
            StringBuilder sb6 = new StringBuilder();
            int i19 = 0;
            for (Object obj : vVar2.a()) {
                int i26 = i19 + 1;
                if (i19 < 0) {
                    c0.p();
                    throw null;
                }
                sb6.append((String) obj);
                sb6.append("|");
                if (i19 != 0 && (i19 % 50 == 0 || i19 == improveUnreadUIC.f159117n.size() - 1)) {
                    arrayList2.add(sb6.toString());
                    e0.d(sb6);
                }
                i19 = i26;
            }
            str = "onClick";
            str2 = "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$showUnreadTierView$2";
            timelineMissReadJumpBtnClickActionStruct.f58347n = System.currentTimeMillis();
            int size = arrayList2.size();
            for (int i27 = 0; i27 < size; i27++) {
                timelineMissReadJumpBtnClickActionStruct.f58342i = timelineMissReadJumpBtnClickActionStruct.b("JumpBreakLayerFeeds", (String) arrayList2.get(i27), true);
                kotlin.jvm.internal.o.f(arrayList2.get(i27), "get(...)");
                timelineMissReadJumpBtnClickActionStruct.f58343j = wk5.n0.b0((CharSequence) r12, new String[]{"|"}, false, 0, 6, null).size() - 1;
                timelineMissReadJumpBtnClickActionStruct.f58348o = i27;
                timelineMissReadJumpBtnClickActionStruct.f58349p = size;
                timelineMissReadJumpBtnClickActionStruct.k();
            }
            SnsMethodCalculate.markEndTimeMs("unreadBtnClickReport", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
            vVar = null;
        }
        improveUnreadUIC.N3(vVar);
        SnsMethodCalculate.markEndTimeMs("unreadBtnClick", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        if (i17 > 0) {
            new SnsClickUnreadBtnEvent().e();
            SnsScrollEvent snsScrollEvent = new SnsScrollEvent();
            snsScrollEvent.f52177g.f214023a = i17 + 1;
            snsScrollEvent.e();
        } else {
            ImproveDataUIC improveDataUIC = this.f224699h;
            improveDataUIC.getClass();
            SnsMethodCalculate.markStartTimeMs("changeToUnreadData", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
            ArrayList arrayListB = improveDataUIC.f158991e.b();
            m2.j("MicroMsg.Improve.DataUIC", "changeToUnreadData size:" + arrayListB.size(), null);
            Iterator it = arrayListB.iterator();
            int i28 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i29 = i28 + 1;
                if (i28 < 0) {
                    c0.p();
                    throw null;
                }
                m2.j("MicroMsg.Improve.DataUIC", "index:" + i28 + "  value:" + ((pz3.a) next).k(), null);
                i28 = i29;
            }
            if (!arrayListB.isEmpty()) {
                improveDataUIC.G3().R3(h0.f159023e, true);
                MvvmList mvvmListF3 = improveDataUIC.F3();
                zy3.f fVar = new zy3.f(arrayListB);
                mvvmListF3.getClass();
                us4.i.d(mvvmListF3.f143234g, null, new i0(fVar, mvvmListF3, false, null), 1, null);
                improveDataUIC.F3().d(new zy3.g(improveDataUIC));
            }
            SnsMethodCalculate.markEndTimeMs("changeToUnreadData", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/component/unread/ImproveUnreadTierView$showUnreadTierView$2", "android/view/View$OnClickListener", str, "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }
}

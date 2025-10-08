package hz3;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.lifecycle.c1;
import bv4.m;
import bv4.n0;
import cj2.i1;
import cl2.k;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import dl2.t;
import dz0.l8;
import dz0.na;
import dz0.w6;
import fk2.f3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import lf0.g;
import oh5.f0;
import pp2.f5;
import pp2.z8;
import to2.g0;
import to2.h;
import to2.i0;
import to2.l0;
import wq4.ed2;
import wq4.lk2;
import wq4.nk2;
import wq4.s26;
import y00.p0;
import y00.q0;

/* loaded from: classes2.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ di5.a f265856d;

    /* renamed from: e */
    public final /* synthetic */ q0 f265857e;

    /* renamed from: f */
    public final /* synthetic */ Context f265858f;

    /* renamed from: g */
    public final /* synthetic */ p0 f265859g;

    /* renamed from: h */
    public final /* synthetic */ ra f265860h;

    public b(di5.a aVar, q0 q0Var, Context context, p0 p0Var, ra raVar) {
        this.f265856d = aVar;
        this.f265857e = q0Var;
        this.f265858f = context;
        this.f265859g = p0Var;
        this.f265860h = raVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        Object next;
        String str;
        String str2;
        f0 f0Var;
        boolean z16;
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$attachFinderTierView$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/finder/FinderTierManager$attachFinderTierView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f265856d.invoke();
        SnsMethodCalculate.markStartTimeMs("access$getReportData$p", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        ArrayList arrayList2 = e.f265867e;
        SnsMethodCalculate.markEndTimeMs("access$getReportData$p", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            a aVar = (a) next;
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getIndicator", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            long j16 = aVar.f265848a;
            SnsMethodCalculate.markEndTimeMs("getIndicator", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            SnsMethodCalculate.markStartTimeMs("access$getFinderTierId$p", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
            long j17 = e.f265866d;
            SnsMethodCalculate.markEndTimeMs("access$getFinderTierId$p", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
            if (j16 == j17) {
                break;
            }
        }
        a aVar2 = (a) next;
        if (aVar2 != null) {
            SnsMethodCalculate.markStartTimeMs("getClickCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            int i16 = aVar2.f265850c;
            SnsMethodCalculate.markEndTimeMs("getClickCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            SnsMethodCalculate.markStartTimeMs("setClickCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            aVar2.f265850c = i16 + 1;
            SnsMethodCalculate.markEndTimeMs("setClickCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
        }
        String finderContextId = this.f265859g.f428595d;
        l8 l8Var = (l8) this.f265857e;
        l8Var.getClass();
        Context context = this.f265858f;
        o.g(context, "context");
        o.g(finderContextId, "finderContextId");
        ra ctrlInfo = this.f265860h;
        o.g(ctrlInfo, "ctrlInfo");
        s26 s26VarDa = l8Var.da(ctrlInfo);
        long j18 = s26VarDa.getLong(0);
        Intent intent = new Intent();
        nk2 nk2Var = ctrlInfo.N;
        int integer = nk2Var.getInteger(9);
        g gVar = new g();
        String str3 = ctrlInfo.field_ctrInfo.f404151x;
        if (str3 == null) {
            str3 = "";
        }
        gVar.h("tips_uuid", str3);
        intent.putExtra("key_extra_info", gVar.toString());
        if (integer == 6) {
            ((w6) ((f5) n0.c(f5.class))).Rb(4, 37, 25, intent);
            intent.putExtra("feed_object_id", s26VarDa.getLong(0));
            intent.putExtra("streamtabtipsinfo", s26VarDa.toByteArray());
            ((j0) n0.c(j0.class)).Je(context, intent, false);
            str2 = "onClick";
            str = "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$attachFinderTierView$3";
        } else {
            u uVar = u.f207372a;
            str = "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$attachFinderTierView$3";
            c1 c1VarA = uVar.e(w6.class).a(l0.class);
            o.f(c1VarA, "get(...)");
            g0 g0VarA3 = ((l0) c1VarA).A3(nk2Var.getInteger(9));
            z8 z8VarKe = ((w6) n0.c(w6.class)).ke();
            str2 = "onClick";
            h hVar = (h) uVar.e(w6.class).a(h.class);
            hVar.getClass();
            m2.j("Finder.AlternateRedDotVM", "[markNeed] scene=22", null);
            hVar.f366237f = 22;
            lk2 lk2Var = ctrlInfo.field_ctrInfo;
            StringBuilder sb6 = new StringBuilder("[markSnsCtrlInfo] ctrlInfo=");
            sb6.append(lk2Var != null ? lk2Var.f404138h : null);
            sb6.append(" show_infos=");
            sb6.append((lk2Var == null || (linkedList = lk2Var.f404137g) == null) ? null : Integer.valueOf(linkedList.size()));
            m2.j("Finder.AlternateRedDotVM", sb6.toString(), null);
            if (lk2Var != null) {
                lk2 lk2Var2 = new lk2();
                lk2Var2.parseFrom(lk2Var.toByteArray());
                hVar.f366239h = lk2Var2;
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                hVar.f366239h = null;
            }
            ra raVarI0 = z8VarKe.I0("FinderEntrance");
            hVar.C3(raVarI0 != null ? raVarI0.field_ctrInfo : null);
            z8VarKe.Q("FinderEntrance");
            z8VarKe.a0(ctrlInfo);
            FinderItem finderItemH = k.f24702a.h(j18);
            i1 i1VarD3 = ((FinderStreamTabPreloadCore) uVar.e(w6.class).a(FinderStreamTabPreloadCore.class)).D3(integer);
            if (i1VarD3 != null) {
                i1VarD3.e(true, "Finder.SnsDeliveryBubbleService");
            }
            g0VarA3.a(i0.f366252e);
            g0VarA3.f366225h = 0L;
            if (finderItemH != null) {
                List list = g0VarA3.f366220c;
                BaseFinderFeed baseFinderFeedP = t.f214868a.p(finderItemH);
                baseFinderFeedP.I1(true);
                ed2 client_local_buffer = baseFinderFeedP.getFeedObject().getFeedObject().getClient_local_buffer();
                if ((client_local_buffer != null ? client_local_buffer.getLong(0) : 0L) <= 0) {
                    ((f3) n0.c(f3.class)).Fe(baseFinderFeedP.getFeedObject().getFeedObject());
                }
                list.add(0, baseFinderFeedP);
                intent.putExtra("isEnableShowUnreadFeed", true);
                m2.j("Finder.SnsDeliveryBubbleService", "use cached feed to unreadList", null);
            } else {
                m2.j("Finder.SnsDeliveryBubbleService", "without cache force to refresh.", null);
                intent.putExtra("isEnableShowUnreadFeed", false);
            }
            m2.j("Finder.SnsDeliveryBubbleService", "[enterFinder] " + v.t(j18) + " tabType=" + integer, null);
            if (integer == 1) {
                z16 = true;
                intent.putExtra("KEY_FINDER_JUMP_FRIEND_TAB", true);
            } else if (integer != 3) {
                intent.putExtra("KEY_FINDER_JUMP_HOT_TAB", true);
                z8.y(((w6) ((f5) n0.c(f5.class))).ke(), 7, null, null, 6, null);
                z16 = true;
            } else {
                z16 = true;
                intent.putExtra("KEY_FINDER_JUMP_FOLLOW_TAB", true);
            }
            if (l8Var.Fa().getInteger(8) == 0) {
                intent.putExtra("KEY_BACK_TO_NORMAL", z16);
            }
            ((w6) ((f5) n0.c(f5.class))).Zb(finderContextId, intent);
            intent.putExtra("KEY_FROM_PATH", "from_sns");
            m mVarC = n0.c(j0.class);
            o.f(mVarC, "getService(...)");
            na.s1((na) mVarC, context, intent, 0, false, 12, null);
        }
        String str4 = str2;
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/finder/FinderTierManager$attachFinderTierView$3", "android/view/View$OnClickListener", str4, "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs(str4, str);
    }
}

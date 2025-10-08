package oz3;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.sns.model.h3;
import com.tencent.mm.plugin.sns.ui.improve.component.g0;
import com.tencent.mm.plugin.sns.ui.improve.component.n1;
import com.tencent.mm.plugin.sns.ui.improve.component.o1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlinx.coroutines.x0;
import mt3.u1;
import rg0.j1;

/* loaded from: classes4.dex */
public final class u extends f implements u0 {

    /* renamed from: m, reason: collision with root package name */
    public static int f323526m = -1;

    /* renamed from: f, reason: collision with root package name */
    public long f323527f;

    /* renamed from: g, reason: collision with root package name */
    public int f323528g;

    /* renamed from: h, reason: collision with root package name */
    public String f323529h;

    /* renamed from: i, reason: collision with root package name */
    public String f323530i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(n1 uic) {
        super(uic);
        kotlin.jvm.internal.o.g(uic, "uic");
        this.f323529h = "";
        this.f323530i = "";
    }

    @Override // oz3.f
    public void b(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        t tVar = new t(this, null);
        SnsMethodCalculate.markStartTimeMs("launch$default", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineCoroutines");
        th5.m mVar = th5.m.f364638d;
        SnsMethodCalculate.markStartTimeMs("launch", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineCoroutines");
        x0 x0Var = yz3.a.f440687a;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, mVar, null, tVar, 2, null);
        }
        SnsMethodCalculate.markEndTimeMs("launch", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineCoroutines");
        SnsMethodCalculate.markEndTimeMs("launch$default", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineCoroutines");
        long jCurrentTimeMillis = System.currentTimeMillis();
        j1.n().f345592b.a(211, this);
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).getClass();
        ql3.a aVarA = gr1.e.f255482a.a(12076, true);
        if (aVarA != null) {
            aVarA.j("BrowseTime", Long.valueOf(System.currentTimeMillis()));
        }
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).sa(12076, "StartBrowseTime", Long.valueOf(jCurrentTimeMillis));
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).sa(12076, "EnterObjectId", Long.valueOf(jCurrentTimeMillis));
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
    }

    @Override // oz3.f
    public void c() {
        long jLongValue;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
        super.c();
        gr1.f fVar = (gr1.f) ((lq1.x) n0.c(lq1.x.class));
        fVar.getClass();
        gr1.e eVar = gr1.e.f255482a;
        ql3.a aVarA = eVar.a(12076, true);
        if (aVarA != null) {
            Object objF = aVarA.f("BrowseTime");
            if (objF instanceof Integer) {
                jLongValue = ((Number) objF).intValue();
            } else {
                kotlin.jvm.internal.o.e(objF, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) objF).longValue();
            }
            aVarA.j("BrowseTime", Long.valueOf(System.currentTimeMillis() - jLongValue));
        }
        fVar.sa(12076, "BrowseNewFeedCount", Integer.valueOf(this.f323528g));
        fVar.sa(12076, "StartBrowseSnsObjectId", this.f323530i);
        fVar.sa(12076, "EndBrowseSnsObjectId", this.f323529h);
        fVar.ya(12076, "ClickFeedIdList", "ClickFeedId");
        fVar.ya(12076, "ExposeFeedIdList", "ExposeFeedCount");
        fVar.ya(12076, "FavFeedIdList", "FavFeedCount");
        fVar.ya(12076, "ClickAlbumUserList", "ClickAlbumCount");
        fVar.ya(12076, "ForwardFeedIdList", "ForwardFeedIdCount");
        fVar.ya(12076, "ClickAvatarFeedIdList", "ClickAvatarFeedIdCount");
        fVar.ya(12076, "ClickNickNameFeedIdList", "NickNameFeedIdCount");
        fVar.ya(12076, "ForwardToSingleChatFeedIdList", "ForwardToSingleChatFeedIdCount");
        fVar.ya(12076, "ForwardToChatRoomFeedIdList", "ForwardToChatRoomFeedIdCount");
        fVar.sa(12076, "contactCount", Integer.valueOf(f323526m));
        int iLongValue = (int) ((Number) fVar.aa(12076, "BrowseTime", 0L)).longValue();
        int iLongValue2 = (int) ((Number) fVar.aa(12076, "BackGroundTime", 0L)).longValue();
        u1.a(2000, iLongValue);
        u1.a(2001, iLongValue2);
        u1.a(2002, iLongValue - iLongValue2);
        ql3.a aVarA2 = eVar.a(12076, false);
        if (aVarA2 == null) {
            gr1.e.f255485d.remove(12076);
            gr1.e.f255483b.remove(12076);
        } else {
            HashSet<gr1.h> hashSet = (HashSet) gr1.e.f255485d.get(12076);
            if (hashSet != null) {
                for (gr1.h hVar : hashSet) {
                    String str = hVar.f255489a;
                    HashSet hashSet2 = hVar.f255490b;
                    aVarA2.j(str, Integer.valueOf(hashSet2.size()));
                    hashSet2.size();
                }
            }
            Iterator it = gr1.e.f255484c.entrySet().iterator();
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                Object key = ((Map.Entry) next).getKey();
                kotlin.jvm.internal.o.f(key, "<get-key>(...)");
                if (wk5.n0.y((CharSequence) key, String.valueOf(12076), false)) {
                    it.remove();
                }
            }
            aVarA2.m();
            aVarA2.k();
            gr1.e.f255485d.remove(12076);
            gr1.e.f255483b.remove(12076);
        }
        j1.n().f345592b.s(211, this);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
    }

    @Override // oz3.f
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
        gr1.e.f255482a.c(12076, "BrowseTimeLineTime");
    }

    @Override // oz3.f
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).da(12076, "BrowseMyAlbumTime");
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).da(12076, "BrowseOtherAlbumTime");
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).da(12076, "BrowseMessageListTime");
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).da(12076, "ClickNewPostTime");
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).da(12076, "BrowseFullScreenImageTime");
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).da(12076, "BrowseFullScreenSightTime");
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).da(12076, "BrowseMPArticleTime");
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).da(12076, "BrowseExternalArticleTime");
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).da(12076, "BrowseAdFullScreenTime");
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).da(12076, "BrowseAdCanvasPageTime");
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).da(12076, "BrowseAdShortVideoTime");
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).da(12076, "BrowseAdLongVideoTime");
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).da(12076, "BrowseForwardAdLongVideoTime");
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).da(12076, "FinderFeedTime");
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).da(12076, "MusicPlayerFeedTime");
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
        gr1.e.f255482a.d(12076, "BrowseTimeLineTime");
    }

    @Override // oz3.f
    public void f(RecyclerView recyclerView, o1 struct, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(struct, "struct");
        SnsMethodCalculate.markStartTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markEndTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        Iterator it = struct.a().iterator();
        while (it.hasNext()) {
            ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).ga(12076, "BrowseFeedCount", ((g0) it.next()).a().k().f1());
        }
        if (struct.a().isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
            return;
        }
        String strF1 = ((g0) ph5.n0.g0(struct.a())).a().k().f1();
        String strF12 = ((g0) ph5.n0.V(struct.a())).a().k().f1();
        if ((this.f323529h.length() == 0) || strF1.compareTo(this.f323529h) < 0) {
            this.f323529h = strF1;
        }
        if ((this.f323530i.length() == 0) || strF12.compareTo(this.f323530i) > 0) {
            this.f323530i = strF12;
        }
        SnsMethodCalculate.markEndTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
        boolean z16 = false;
        if (n1Var != null && n1Var.getType() == 211) {
            z16 = true;
        }
        if (z16) {
            kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.model.NetSceneSnsTimeLine");
            h3 h3Var = (h3) n1Var;
            if (h3Var.F()) {
                LinkedList linkedList = h3Var.L().f414710f;
                if (linkedList.isEmpty()) {
                    SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
                    return;
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    if (((SnsObject) it.next()).Id > this.f323527f) {
                        this.f323528g++;
                    }
                }
                this.f323527f = ((SnsObject) linkedList.getFirst()).Id;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
    }
}

package vi2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.FinderDraftModifyEvent;
import com.tencent.mm.autogen.events.FinderDraftOpEvent;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.finder.storage.h30;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import dl.bb;
import dl.cb;
import dz0.w6;
import java.util.ArrayList;
import nt0.kc;
import wq4.es0;
import wq4.td2;
import wq4.v04;

/* loaded from: classes2.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382416d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(PostMainUIC postMainUIC) {
        super(0);
        this.f382416d = postMainUIC;
    }

    @Override // di5.a
    public Object invoke() {
        String flowId;
        e30 e30VarO0;
        e30 e30VarA;
        boolean z16;
        PostMainUIC postMainUIC = this.f382416d;
        postMainUIC.getClass();
        hk2.b bVar = hk2.b.f262407a;
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        if (finderFeedReportObject == null || (flowId = finderFeedReportObject.getFlowId()) == null) {
            flowId = "";
        }
        bVar.b(flowId, hk2.c.f262414g);
        hp2.q0 q0VarR3 = postMainUIC.R3();
        if (q0VarR3 == null) {
            FinderItem finderItem = postMainUIC.N3().F;
            q0VarR3 = new hp2.q0(false, finderItem != null ? finderItem.getMediaType() : 0, null, null, 0, null, null, 120, null);
            String str = postMainUIC.f115607d;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            q0VarR3.f264248h = str;
        }
        hp2.q0 q0Var = q0VarR3;
        wm2.m0 m0Var = postMainUIC.f115620t;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("postOriginWidget");
            throw null;
        }
        long j16 = m0Var.f393623e.f123560e.f197967x ? 1L : 0L;
        if (postMainUIC.I) {
            j16 |= 2;
        }
        long j17 = j16;
        q0Var.f264249i = postMainUIC.O3().c();
        hp2.o oVarN3 = postMainUIC.N3();
        AppCompatActivity activity = postMainUIC.getActivity();
        String strG3 = postMainUIC.f4().G3();
        ArrayList arrayListC = postMainUIC.f4().Q3().b().c();
        wm2.a aVar = postMainUIC.f115619s;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("activityWidget");
            throw null;
        }
        td2 activityEvent = aVar.f393570g.getActivityEvent();
        wm2.a aVar2 = postMainUIC.f115619s;
        if (aVar2 == null) {
            kotlin.jvm.internal.o.o("activityWidget");
            throw null;
        }
        FinderItem finderItemD = oVarN3.d(activity, strG3, q0Var, false, arrayListC, activityEvent, aVar2.a(), postMainUIC.M3(), j17);
        if (postMainUIC.N3().D <= 0) {
            e30VarO0 = null;
        } else if (postMainUIC.N3().H) {
            h30.f119748a.a(postMainUIC.N3().D);
            e30VarO0 = null;
        } else {
            e30VarO0 = ((w6) bv4.n0.c(w6.class)).Wc().O0(postMainUIC.N3().D);
        }
        if (postMainUIC.N3().F == null || e30VarO0 == null) {
            e30VarA = e30.N.a(finderItemD);
            e30VarA.field_localId = 0L;
            e30VarA.field_createTime = kc.e();
            FinderObjectDesc objectDesc = e30VarA.y0().getFinderObject().getObjectDesc();
            es0 client_draft_ext_info = objectDesc != null ? objectDesc.getClient_draft_ext_info() : null;
            if (client_draft_ext_info != null) {
                FinderFeedReportObject finderFeedReportObject2 = fk2.k2.f230403b;
                client_draft_ext_info.set(14, Integer.valueOf(finderFeedReportObject2 != null ? finderFeedReportObject2.getEnterScene() : 0));
            }
            FinderFeedReportObject finderFeedReportObject3 = fk2.k2.f230403b;
            if (finderFeedReportObject3 != null) {
                finderFeedReportObject3.setSourceEnterScene(finderFeedReportObject3.getEnterScene());
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostUI", "save first version: " + e30VarA.field_version, null);
            z16 = false;
        } else {
            e30VarA = e30.N.a(finderItemD);
            e30VarA.field_objectId = e30VarO0.field_objectId;
            e30VarA.field_localFlag = 1;
            e30VarA.field_version = e30VarO0.field_version + 1;
            v04 v04Var = e30VarA.y0().field_postinfo;
            if (v04Var != null) {
                v04Var.set(1, 0);
            }
            long j18 = e30VarA.field_localId;
            FinderDraftModifyEvent finderDraftModifyEvent = new FinderDraftModifyEvent();
            bb bbVar = finderDraftModifyEvent.f51617g;
            bbVar.f212411a = j18;
            bbVar.f212412b = 1;
            finderDraftModifyEvent.e();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostUI", "save update version: " + e30VarA.field_version, null);
            z16 = true;
        }
        e30VarA.field_extraInfoFlag = 0L;
        e30VarA.field_localFlag = 1;
        e30VarA.field_objectType = 0;
        e30VarA.y0().setCreateTime(kc.e());
        StringBuilder sb6 = new StringBuilder("save localId:");
        sb6.append(e30VarA.field_localId);
        sb6.append(" des:");
        FinderObjectDesc objectDesc2 = e30VarA.y0().getFeedObject().getObjectDesc();
        sb6.append(objectDesc2 != null ? objectDesc2.getDescription() : null);
        sb6.append(" showOrigin:");
        sb6.append(e30VarA.y0().getFeedObject().getShowOriginal());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostUI", sb6.toString(), null);
        dl2.n.f214857a.b(e30VarA);
        if (z16) {
            long j19 = e30VarA.field_localId;
            FinderDraftOpEvent finderDraftOpEvent = new FinderDraftOpEvent();
            cb cbVar = finderDraftOpEvent.f51618g;
            cbVar.f212482a = 112;
            cbVar.f212483b = j19;
            finderDraftOpEvent.e();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostUI", "LogPost save draft.", null);
        im2.e0.f270956a.c();
        if (postMainUIC.I) {
            hf2.a0.E = 109;
        }
        postMainUIC.V3(true, 2);
        FinderItem finderItem2 = postMainUIC.N3().F;
        if (finderItem2 != null) {
            finderItem2.field_id = postMainUIC.N3().E;
        }
        return oh5.f0.f319900a;
    }
}

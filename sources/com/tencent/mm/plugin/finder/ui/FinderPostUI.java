package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.al2;
import wq4.vt2;

@tw4.a(17)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderPostUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes2.dex */
public class FinderPostUI extends MMFinderUI {
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 74;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{vi2.a5.class, vi2.u0.class, vi2.z4.class, vi2.p2.class, PostMainUIC.class, vi2.p4.class, vi2.g1.class, vi2.h1.class, f12.l2.class, vi2.w.class, vi2.r4.class, zl2.j0.class, zl2.y.class, zl2.f0.class, vi2.f.class, vi2.o.class, zl2.w.class});
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionDenied(String str) {
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        int i16;
        int enterScene;
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        ((gu) ((pp2.h8) d05.z.f207384a.a(this).c(pp2.h8.class))).f126493i = true;
        fk2.k2 k2Var = fk2.k2.f230402a;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        fk2.k2.M(k2Var, context, 65, null, 0L, 0, 28, null);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        al2 al2VarJ3 = ((jz) ((pp2.k9) d05.z.f207384a.a(this).c(pp2.k9.class))).J3();
        long longExtra = getIntent().getLongExtra("key_ref_feed_id", 0L);
        int intExtra = getIntent().getIntExtra("key_ref_comment_scene", 0);
        String strMd = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(longExtra, intExtra);
        long longExtra2 = getIntent().getLongExtra("key_topic_id", 0L);
        String stringExtra = getIntent().getStringExtra("KEY_FINDER_TARGET_TEMPLATE_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String str = stringExtra;
        int intExtra2 = getIntent().getIntExtra("KEY_FINDER_TARGET_TEMPLATE_TYPE", 0);
        String stringExtra2 = getIntent().getStringExtra("KEY_FINDER_POST_TOPIC_WORD");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String str2 = stringExtra2;
        vt2 vt2Var = new vt2();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_POST_VIDEO_TEMPLATE");
        if (byteArrayExtra == null) {
            vt2Var = null;
        } else {
            try {
                vt2Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        long longExtra3 = getIntent().getLongExtra("KEY_FINDER_POST_DRAFT_SVR_ID", 0L);
        int intExtra3 = getIntent().getIntExtra("KEY_FINDER_POST_DRAFT_SOURCE_ENTER_SCENE", 0);
        fk2.k2 k2Var2 = fk2.k2.f230402a;
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        if (finderFeedReportObject != null) {
            enterScene = finderFeedReportObject.getEnterScene();
            i16 = intExtra3;
        } else {
            i16 = intExtra3;
            enterScene = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderPostUI", "[onCreate] enterScene:" + enterScene + " refFeedId:" + ah0.v.t(longExtra) + " refCommentScene:" + intExtra + " sourceActivityId:" + longExtra2 + " sourceTemplateId:" + str + " sourceTemplateType:" + intExtra2 + " sourceTopic:" + str2, null);
        k2Var2.F("andr_Post_Page_Expose", null);
        zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
        js0.m7 m7Var = (js0.m7) l0Var;
        vt2 vt2Var2 = vt2Var;
        com.tencent.mm.sdk.platformtools.m2.j(m7Var.f283623d, "notifyJumpFinderPostPage", null);
        synchronized (js0.m7.class) {
            m7Var.C = true;
        }
        qq1.c cVar = qq1.c.FinderPostUI;
        kq1.a aVar = (kq1.a) vVar;
        kq1.a aVar2 = (kq1.a) aVar.Ld(this, cVar);
        aVar2.Xd(this, ((js0.m7) l0Var).da());
        aVar2.xd(this, 12, 6, false);
        kq1.a aVar3 = (kq1.a) aVar.Ld(this, cVar);
        aVar3.sd(this, qq1.a.Finder);
        aVar3.xd(this, 12, 1, false);
        oh5.l[] lVarArr = new oh5.l[19];
        lVarArr[0] = new oh5.l("finder_username", np2.c.e(this));
        lVarArr[1] = new oh5.l("enter_scene", Integer.valueOf(enterScene));
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
        lVarArr[2] = new oh5.l("behaviour_session_id", jzVar != null ? jzVar.f126833p : null);
        FinderFeedReportObject finderFeedReportObject2 = fk2.k2.f230403b;
        lVarArr[3] = new oh5.l("finder_post_sessionid", finderFeedReportObject2 != null ? finderFeedReportObject2.getSessionId() : null);
        lVarArr[4] = new oh5.l("finder_context_id", al2VarJ3.getString(1));
        lVarArr[5] = new oh5.l("finder_tab_context_id", al2VarJ3.getString(2));
        lVarArr[6] = new oh5.l("ref_commentscene", Integer.valueOf(al2VarJ3.getInteger(7)));
        lVarArr[7] = new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5)));
        lVarArr[8] = new oh5.l("source_feedid", ah0.v.t(longExtra));
        lVarArr[9] = new oh5.l("source_feed_commentScene", Integer.valueOf(intExtra));
        lVarArr[10] = new oh5.l("source_feed_sessionbuffer", strMd);
        lVarArr[11] = new oh5.l("source_activityid", Long.valueOf(longExtra2));
        lVarArr[12] = new oh5.l("source_topicname", str2);
        lVarArr[13] = new oh5.l("source_templateid", str);
        lVarArr[14] = new oh5.l("source_template_type", Integer.valueOf(intExtra2));
        lVarArr[15] = new oh5.l("templateid", vt2Var2 != null ? vt2Var2.f412819d : null);
        lVarArr[16] = new oh5.l("template_type", vt2Var2 != null ? Integer.valueOf(vt2Var2.f412820e) : null);
        lVarArr[17] = new oh5.l("draft_objectid", ah0.v.t(longExtra3));
        lVarArr[18] = new oh5.l("source_enterscene", Integer.valueOf(i16));
        aVar3.Xd(this, ph5.c1.j(lVarArr));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.h8.class)));
    }
}

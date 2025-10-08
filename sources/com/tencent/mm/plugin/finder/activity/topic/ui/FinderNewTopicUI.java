package com.tencent.mm.plugin.finder.activity.topic.ui;

import ah0.v;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import b22.e;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.wb;
import com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.f3;
import java.util.Set;
import kotlin.Metadata;
import oh5.l;
import ph5.c1;
import ph5.z;
import qq1.c;
import w22.a;
import wq4.vr2;
import y22.b;
import y22.f;
import y22.h;
import y22.n;
import y22.o;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/topic/ui/FinderNewTopicUI;", "Lcom/tencent/mm/plugin/finder/activity/base/ui/BaseProfileUI;", "Lwq4/vr2;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderNewTopicUI extends BaseProfileUI<vr2> {

    /* renamed from: r, reason: collision with root package name */
    public final a f96323r = new a();

    @Override // com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI, x12.b
    public int H2() {
        return R.layout.b4k;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 22;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI, x12.a
    /* renamed from: i6 */
    public e getF96032q() {
        return this.f96323r;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return z.y0(new Class[]{n.class, y22.a.class, f.class, b.class, o.class, h.class});
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("key_topic_type", 1);
        long longExtra = getIntent().getLongExtra("key_ref_object_id", 0L);
        long longExtra2 = getIntent().getLongExtra("KEY_TOPIC_ID", 0L);
        String stringExtra = getIntent().getStringExtra("key_topic_title");
        if (stringExtra == null) {
            stringExtra = "";
        }
        m2.j("FinderNewTopicUI", "type:" + intExtra + ", topicName:" + stringExtra + " topicId:" + longExtra2 + " refObjectId:" + longExtra, null);
        int intExtra2 = getIntent().getIntExtra("key_report_scene", 0);
        if (intExtra2 != 0) {
            String stringExtra2 = getIntent().getStringExtra("key_from_user");
            String str = stringExtra2 != null ? stringExtra2 : "";
            ((f3) n0.c(f3.class)).Ad(intExtra2, str, stringExtra, intExtra);
            if (getIntent().getIntExtra("key_topic_type", 1) == 4) {
                m mVarC = n0.c(f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                f3 f3Var = (f3) mVarC;
                long longExtra3 = getIntent().getLongExtra("key_ref_object_id", 0L);
                AppCompatActivity context = getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                f3Var.dd(longExtra3, intExtra2, 4L, str, 0, (wb.CTRL_INDEX & 32) != 0 ? 0 : 2, (wb.CTRL_INDEX & 64) != 0 ? null : null, (wb.CTRL_INDEX & 128) != 0 ? null : ((jz) d05.z.f207384a.a(context).a(jz.class)).f126832o, (wb.CTRL_INDEX & 256) != 0 ? 0 : 0, (wb.CTRL_INDEX & 512) != 0 ? 0L : 0L, (wb.CTRL_INDEX & 1024) != 0 ? null : null);
            }
        }
        gu guVar = (gu) d05.z.f207384a.a(this).a(gu.class);
        guVar.C3("feedid", v.t(longExtra));
        guVar.C3("topicid", v.t(longExtra2));
        guVar.C3("topicname", stringExtra);
        lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
        c cVar = c.FinderTopicFeedUI;
        ((kq1.a) vVar).Ld(this, cVar);
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Rd(this, getClass().getSimpleName());
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).ae(this, 40, 24184);
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).da(this, new x22.a(this));
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Ld(this, cVar);
        aVar.sd(this, qq1.a.Finder);
        aVar.xd(this, 12, 3, false);
        aVar.Xd(this, c1.j(new l("topic_enter_source", Integer.valueOf(getIntent().getIntExtra("KEY_TOPIC_ENTER_SOURCE", 3))), new l("page_topic", getIntent().getStringExtra("key_topic_title")), new l("page_topicid", v.t(getIntent().getLongExtra("KEY_TOPIC_ID", 0L)))));
    }
}

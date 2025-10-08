package gc4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.sdk.platformtools.m2;
import dc4.u;
import dz0.a7;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.o;
import l65.w;
import lq1.v;
import m00.k0;
import ph5.c1;
import ui3.y;

/* loaded from: classes13.dex */
public final class j extends k {

    /* renamed from: e */
    public final BasePluginLayout f237275e;

    /* renamed from: f */
    public String f237276f;

    public j(BasePluginLayout pluginLayout) {
        o.g(pluginLayout, "pluginLayout");
        this.f237275e = pluginLayout;
        this.f237276f = "";
    }

    @Override // gc4.k
    public void a(Intent intent) {
        o.g(intent, "intent");
    }

    @Override // gc4.k
    public String f() {
        return "25496";
    }

    public final void i(String editId, RecordConfigProvider recordConfigProvider) {
        w wVar;
        o.g(editId, "editId");
        if (((a7) ((k0) n0.c(k0.class))).aa() == 0) {
            return;
        }
        this.f237276f = editId;
        Map mapJ = c1.j(new oh5.l(Integer.valueOf(R.id.d7_), "edit_page_bgm"), new oh5.l(Integer.valueOf(R.id.d7f), "edit_page_emoji"), new oh5.l(Integer.valueOf(R.id.d7p), "edit_page_word"), new oh5.l(Integer.valueOf(R.id.d81), "edit_page_clip"), new oh5.l(Integer.valueOf(R.id.d7c), "identify_subtitle"), new oh5.l(Integer.valueOf(R.id.o89), "edit_page_finish"));
        BasePluginLayout basePluginLayout = this.f237275e;
        u uVar = (u) basePluginLayout.j(u.class);
        long j16 = 0;
        if (uVar != null && (wVar = uVar.f210088h) != null) {
            Iterator it = fc4.a.a(wVar).f165526c.iterator();
            while (it.hasNext()) {
                l65.j jVar = ((i1) it.next()).f165556l;
                j16 += jVar.f296192g - jVar.f296191f;
            }
        }
        String strB = fc4.b.b(recordConfigProvider);
        String strA = fc4.b.a(recordConfigProvider);
        String strC = fc4.b.c(recordConfigProvider);
        m2.j("TimelineEditorReport25496", "initReport, editId:" + editId + " finderContextId:" + strB + " tabContextId:" + strA + " sessionId:" + strC + " commentScene:101 duration:" + j16, null);
        for (Map.Entry entry : mapJ.entrySet()) {
            View viewFindViewById = basePluginLayout.findViewById(((Number) entry.getKey()).intValue());
            if (viewFindViewById != null) {
                ((kq1.a) ((v) n0.c(v.class))).pe(viewFindViewById, (String) entry.getValue());
                ((kq1.a) ((v) n0.c(v.class))).ae(viewFindViewById, 8, 25496);
                ((kq1.a) ((v) n0.c(v.class))).Xd(viewFindViewById, c1.j(new oh5.l("video_duration_time", Long.valueOf(j16)), new oh5.l("editid", this.f237276f)));
                ((kq1.a) ((v) n0.c(v.class))).da(viewFindViewById, new i(strC, strB, strA, "101"));
            }
        }
    }

    @Override // ui3.z
    public void l(y status, Bundle bundle) {
        o.g(status, "status");
    }
}

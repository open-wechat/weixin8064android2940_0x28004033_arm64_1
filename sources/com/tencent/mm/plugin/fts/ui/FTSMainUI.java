package com.tencent.mm.plugin.fts.ui;

import android.content.res.Resources;
import android.os.Bundle;
import java.io.UnsupportedEncodingException;
import java.util.HashSet;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/fts/ui/FTSMainUI;", "Lcom/tencent/mm/plugin/fts/ui/FTSBaseMainUI;", "<init>", "()V", "ui-fts_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FTSMainUI extends FTSBaseMainUI {
    public final oh5.g J1 = oh5.h.a(i2.f129779d);

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.ui.tools.j7
    public void T2() throws JSONException {
        ps2.f0 f0Var = (ps2.f0) d05.z.f207384a.a(this).e(ps2.f0.class);
        if (f0Var != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exittype", 5);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            f0Var.f330537e = string;
            String strG = this.U.g();
            kotlin.jvm.internal.o.f(strG, "getSearchContent(...)");
            f0Var.f330536d = strG;
        }
        finish();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseMainUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws JSONException {
        ps2.f0 f0Var = (ps2.f0) d05.z.f207384a.a(this).e(ps2.f0.class);
        if (f0Var != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exittype", 4);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            f0Var.f330537e = string;
            String strG = this.U.g();
            kotlin.jvm.internal.o.f(strG, "getSearchContent(...)");
            f0Var.f330536d = strG;
        }
        finish();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseMainUI, com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException, Resources.NotFoundException, UnsupportedEncodingException {
        super.onCreate(bundle);
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            mh4.o0 o0Var = (mh4.o0) bv4.n0.c(mh4.o0.class);
            mh4.z1 z1Var = new mh4.z1(jCurrentTimeMillis);
            ((bi4.e) o0Var).getClass();
            bi4.e.f16386d = z1Var;
            com.tencent.mm.sdk.platformtools.m2.j("FTSMainUI", "recordTeachPageEnterTimestamp: " + jCurrentTimeMillis, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FTSMainUI", "recordTeachPageEnterTimestamp error", e16);
        }
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FTSMainUI)).sd(this, qq1.a.Search);
        ft4.f stateCenter = getStateCenter();
        if (stateCenter != null) {
            stateCenter.r(this, new j2(this));
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseMainUI, com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        if (e3.f()) {
            if (((Boolean) ((oh5.n) this.J1).getValue()).booleanValue()) {
                set.add(vs2.c.class);
            } else {
                set.add(ps2.m.class);
            }
        }
        set.add(ps2.o.class);
        set.add(ps2.q.class);
        set.add(ps2.t.class);
        set.add(ms2.c.class);
        set.add(ps2.f0.class);
        if (e3.f()) {
            set.add(ps2.e0.class);
            set.add(ps2.b0.class);
        }
    }
}

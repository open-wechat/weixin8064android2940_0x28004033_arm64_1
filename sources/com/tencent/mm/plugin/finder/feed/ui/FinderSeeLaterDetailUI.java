package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderSeeLaterDetailUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderSeeLaterDetailUI extends MMFinderUI {
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int N6() {
        return j61.d2.CTRL_INDEX;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{df2.k.class, mr2.n.class});
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        df2.k kVar = (df2.k) d05.z.f207384a.a(this).a(df2.k.class);
        AppCompatActivity activity = kVar.getActivity();
        Intent intent = new Intent();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        we2.u0 u0Var = we2.u0.f391426a;
        Long lValueOf = Long.valueOf(jElapsedRealtime);
        ArrayList dataListJustForAdapter = kVar.B3().getDataListJustForAdapter();
        ArrayList arrayList = new ArrayList();
        Iterator it = dataListJustForAdapter.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof cf2.c) {
                arrayList.add(next);
            }
        }
        we2.u0.f391432g = new oh5.l(lValueOf, arrayList);
        intent.putExtra("key_see_later_data_key", jElapsedRealtime);
        activity.setResult(-1, intent);
        super.onBackPressed();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        String stringExtra = getIntent().getStringExtra("key_context_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).da(stringExtra);
        a20 a20Var = a20.f118939a;
        yh yhVar = ((Number) ((o32.g) ((oh5.n) a20.f118976c6).getValue()).p()).intValue() == 1 ? yh.f104937d : null;
        d05.z zVar = d05.z.f207384a;
        mr2.n nVar = (mr2.n) zVar.a(this).a(mr2.n.class);
        nVar.getClass();
        we2.q qVar = nVar.f306338f;
        if (qVar != null) {
            qVar.f391401g = "WatchLaterList";
        }
        jz jzVar = (jz) zVar.a(this).a(jz.class);
        if (jzVar != null) {
            jzVar.W3(j61.d2.CTRL_INDEX, 2, yhVar);
        }
        ((jz) ((pp2.k9) zVar.a(this).c(pp2.k9.class))).f126832o = stringExtra;
        com.tencent.mm.sdk.platformtools.m2.j("FinderSeeLaterDetailUI", "oldContextId=".concat(stringExtra), null);
        super.onCreate(bundle);
        setMMTitle(getIntent().hasExtra("") ? getIntent().getStringExtra("") : getResources().getString(R.string.lqi));
        setBackBtn(new xh(this));
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderWatchLaterUI);
        aVar.Rd(this, "FinderWatchLaterUI");
        aVar.xd(this, 12, 1, false);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        oh5.l lVar = new oh5.l("finder_context_id", ((jz) zVar.a(context).a(jz.class)).f126832o);
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        aVar.Xd(this, ph5.c1.j(lVar, new oh5.l("comment_scene", Integer.valueOf(((jz) zVar.a(context2).a(jz.class)).f126830m)), new oh5.l("wl_enter_type", 1)));
    }
}

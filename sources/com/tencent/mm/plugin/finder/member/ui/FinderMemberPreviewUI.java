package com.tencent.mm.plugin.finder.member.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.member.preview.b0;
import com.tencent.mm.plugin.finder.member.preview.e0;
import com.tencent.mm.plugin.finder.member.preview.n0;
import com.tencent.mm.plugin.finder.playlist.x1;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.component.UIComponent;
import hf2.y0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lq1.v;
import mf2.s;
import mf2.t;
import oh5.g;
import oh5.h;
import oh5.l;
import oh5.n;
import org.json.JSONException;
import p55.d;
import ph5.c1;
import ph5.q1;
import ph5.z;
import qq1.c;
import r52.b;
import tw4.a;

@a(32)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/member/ui/FinderMemberPreviewUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lr52/b;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes.dex */
public final class FinderMemberPreviewUI extends MMFinderUI implements b {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f114475s = 0;

    /* renamed from: q, reason: collision with root package name */
    public String f114476q = "";

    /* renamed from: r, reason: collision with root package name */
    public final g f114477r = h.a(new t(this));

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 206;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.g(setImportUIComponents, z.y0(new Class[]{ff2.b.class, com.tencent.mm.plugin.finder.member.preview.b.class, b0.class, e0.class, y0.class, n0.class, x1.class}));
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isHideStatusBar() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(a3.a(R.color.a9e));
        String stringExtra = getIntent().getStringExtra("key_author_finder_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f114476q = stringExtra;
        setMMTitle("");
        removeAllOptionMenu();
        addIconOptionMenu(0, R.raw.icons_outlined_more, new s(this));
        ((IListener) ((n) this.f114477r).getValue()).alive();
        d05.z zVar = d05.z.f207384a;
        jz jzVar = (jz) zVar.a(this).a(jz.class);
        ((kq1.a) ((v) bv4.n0.c(v.class))).Ld(this, c.FinderMemberPreviewUI);
        ((kq1.a) ((v) bv4.n0.c(v.class))).ae(this, 12, 27010);
        v vVar = (v) bv4.n0.c(v.class);
        l[] lVarArr = new l[6];
        lVarArr[0] = new l("finder_username", this.f114476q);
        lVarArr[1] = new l("comment_scene", 206);
        lVarArr[2] = new l("finder_tab_context_id", jzVar != null ? jzVar.f126836q : null);
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        ff2.b bVar = (ff2.b) zVar.a(context).e(ff2.b.class);
        lVarArr[3] = new l("member_inlet_source", Integer.valueOf(bVar != null ? bVar.f228662d : 0));
        lVarArr[4] = new l("finder_context_id", jzVar != null ? jzVar.f126832o : null);
        lVarArr[5] = new l("behaviour_session_id", jzVar != null ? jzVar.f126833p : null);
        ((kq1.a) vVar).Xd(this, c1.j(lVarArr));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        ((IListener) ((n) this.f114477r).getValue()).dead();
    }
}

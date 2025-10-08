package oc2;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.rg0;
import com.tencent.mm.plugin.ting.widget.MusicView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import md2.n4;
import org.json.JSONObject;
import qa0.q;
import ta0.w;
import wk5.i0;
import wq4.su1;
import wq4.th4;
import yc2.p0;
import yc2.q3;

/* loaded from: classes3.dex */
public final class k extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public su1 f317855h;

    /* renamed from: i, reason: collision with root package name */
    public final rg0 f317856i;

    /* renamed from: m, reason: collision with root package name */
    public final String f317857m;

    /* renamed from: n, reason: collision with root package name */
    public MusicView f317858n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayout f317859o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, su1 su1Var, rg0 musicPlugin) {
        super(context, context.getResources().getConfiguration().orientation == 2, n4.f304134d, false, 8, null);
        o.g(context, "context");
        o.g(musicPlugin, "musicPlugin");
        this.f317855h = su1Var;
        this.f317856i = musicPlugin;
        this.f317857m = "Finder.FinderLiveMusicInfoPanel";
    }

    public static final void w(k kVar, int i16, boolean z16, String str) {
        kVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("listen_source_type", z16 ? 1 : 2);
        jSONObject.put("base_listenid", str);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        m mVarC = n0.c(p0.class);
        o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.X1, strR, 0L, null, null, null, null, null, 252, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dhy;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int k() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        o.g(rootView, "rootView");
        TextView textView = (TextView) rootView.findViewById(R.id.qgw);
        o.d(textView);
        sj.a(textView);
        View viewFindViewById = rootView.findViewById(R.id.qga);
        o.f(viewFindViewById, "findViewById(...)");
        this.f317858n = (MusicView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.f42065qg2);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f317859o = (LinearLayout) viewFindViewById2;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public boolean p() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void q() {
        a();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        a();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() throws Exception {
        super.u();
        x();
    }

    public final void x() throws Exception {
        m2.j(this.f317857m, "fillMusicPanel musicInfo:" + this.f317855h, null);
        su1 su1Var = this.f317855h;
        if (su1Var != null) {
            ((w) ((q) n0.c(q.class))).getClass();
            th4 th4Var = new th4();
            th4Var.f410757d = su1Var.getString(1);
            th4Var.f410758e = su1Var.getString(2) + "  " + xi0.m.f423963a.b(su1Var.getInteger(12), ":");
            th4Var.f410762i = true;
            th4Var.f410764n = false;
            th4Var.f410759f = su1Var.getString(4);
            th4Var.f410763m = true;
            th4Var.f410767q = true;
            th4Var.f410768r = R.raw.finder_live_music_info_arrow_right;
            th4Var.f410769s = R.color.abx;
            MusicView musicView = this.f317858n;
            if (musicView == null) {
                o.o("musicView");
                throw null;
            }
            musicView.c(th4Var);
            MusicView musicView2 = this.f317858n;
            if (musicView2 == null) {
                o.o("musicView");
                throw null;
            }
            musicView2.setOnClickListener(new i(su1Var, this));
        }
        su1 su1Var2 = this.f317855h;
        if (!(su1Var2 != null && qb2.q.b(su1Var2))) {
            LinearLayout linearLayout = this.f317859o;
            if (linearLayout == null) {
                o.o("llQQMusicView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(linearLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveMusicInfoPanel", "fillMusicPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            linearLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(linearLayout, "com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveMusicInfoPanel", "fillMusicPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        LinearLayout linearLayout2 = this.f317859o;
        if (linearLayout2 == null) {
            o.o("llQQMusicView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(linearLayout2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveMusicInfoPanel", "fillMusicPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        linearLayout2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(linearLayout2, "com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveMusicInfoPanel", "fillMusicPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LinearLayout linearLayout3 = this.f317859o;
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(new j(this));
        } else {
            o.o("llQQMusicView");
            throw null;
        }
    }
}

package rv2;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GamePBCacheEvent;
import com.tencent.mm.plugin.game.media.GamePublishGalleryUI;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import dl.ve;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes6.dex */
public class a2 extends FrameLayout implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public View f349737d;

    /* renamed from: e, reason: collision with root package name */
    public View f349738e;

    /* renamed from: f, reason: collision with root package name */
    public View f349739f;

    /* renamed from: g, reason: collision with root package name */
    public View f349740g;

    /* renamed from: h, reason: collision with root package name */
    public n0 f349741h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f349742i;

    /* renamed from: m, reason: collision with root package name */
    public View f349743m;

    /* renamed from: n, reason: collision with root package name */
    public View f349744n;

    /* renamed from: o, reason: collision with root package name */
    public t f349745o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f349746p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f349747q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f349748r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f349749s;

    /* renamed from: t, reason: collision with root package name */
    public int f349750t;

    /* renamed from: u, reason: collision with root package name */
    public yt2.l f349751u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.e4 f349752v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f349753w;

    /* renamed from: x, reason: collision with root package name */
    public final Context f349754x;

    /* renamed from: y, reason: collision with root package name */
    public ViewPager f349755y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f349756z;

    public a2(Context context) {
        super(context);
        this.f349748r = false;
        this.f349749s = false;
        this.f349750t = 0;
        this.f349754x = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getDataFromNet() {
        System.currentTimeMillis();
        this.f349745o.d(new y1(this));
    }

    public final void b(View view, int i16, int i17) {
        ((ViewGroup) this.f349737d.findViewById(R.id.ghu)).addView(view, i16, i17);
    }

    public final void c() {
        View view = this.f349740g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "hideLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "hideLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void d() {
        if (this.f349753w) {
            return;
        }
        this.f349746p.show();
        getDataFromNet();
        com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(new t1(this), false);
        this.f349752v = e4Var;
        e4Var.c(10000L, 10000L);
    }

    public final void e(yt2.o oVar) throws Resources.NotFoundException {
        if (x8.L0(oVar.f439465g)) {
            this.f349756z.setVisibility(8);
            this.f349755y.setVisibility(8);
            return;
        }
        this.f349755y.setAdapter(new z1(this, ((FragmentActivity) this.f349754x).getSupportFragmentManager(), oVar.f439465g));
        this.f349755y.setOffscreenPageLimit(3);
        this.f349755y.setPageMargin(s65.x.a(getContext(), 8.0f));
        pg pgVarA = qg.a(getContext());
        ((LinearLayout.LayoutParams) this.f349755y.getLayoutParams()).height = ((int) ((pgVarA.f196354a - s65.x.a(getContext(), 40.0f)) * 0.5625f)) + s65.x.a(getContext(), 73.0f);
        this.f349756z.setVisibility(0);
        this.f349755y.setVisibility(0);
    }

    public final void f(int i16, int i17, Map map) {
        if (map == null) {
            map = new HashMap();
        }
        com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 87, 8762, i16, i17, this.f349750t, vd0.a.a(7, map));
    }

    public final void g(LinkedList linkedList, boolean z16, boolean z17) throws Resources.NotFoundException {
        if (!z17) {
            this.f349746p.dismiss();
        }
        View view = this.f349739f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "hideWeakNetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "hideWeakNetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        c();
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f349752v;
        if (e4Var != null) {
            e4Var.d();
        }
        if (x8.L0(linkedList)) {
            View view2 = this.f349738e;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            f(502, 1, null);
            GamePublishGalleryUI gamePublishGalleryUI = (GamePublishGalleryUI) getContext();
            gamePublishGalleryUI.getClass();
            if (r4.H(t.b("game_haowan_mmkv_key")).getInt("game_last_choose_gallery", 0) == 0 && gamePublishGalleryUI.f131628g.getCurrentItem() % 2 == 0) {
                gamePublishGalleryUI.L6(1, false);
            }
        } else {
            View view3 = this.f349738e;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "hideEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "hideEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (this.f349742i) {
                String str = ((yt2.l) linkedList.get(0)).f439452s;
                r4.H(t.b("game_haowan_mmkv_key")).putBoolean("game_publish_gallery_first_enter", false);
            }
        }
        this.f349741h.f1(linkedList, z16, z17);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() throws IOException {
        super.onDetachedFromWindow();
        this.f349745o.a();
        rg0.j1.d().s(9911, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Resources.NotFoundException {
        if (n1Var != null && n1Var.getType() == 9911 && i16 == 0 && i17 == 0) {
            Object value = ((au2.h) n1Var).f9307e.getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) value).f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.ugc.GetRecommendVideoListResponse");
            yt2.o oVar = (yt2.o) fVar;
            GamePBCacheEvent gamePBCacheEvent = new GamePBCacheEvent();
            ve veVar = gamePBCacheEvent.f51714g;
            veVar.f214351a = 2;
            veVar.f214352b = "cache_video_recommend";
            try {
                veVar.f214353c = oVar.toByteArray();
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameHaoWanGalleryView", e16.getMessage(), null);
            }
            gamePBCacheEvent.e();
            e(oVar);
        }
    }

    public void setLocalAlbumInfos(JSONArray jSONArray) throws Resources.NotFoundException, IOException {
        t tVar = new t();
        this.f349745o = tVar;
        t.f349950p = tVar;
        tVar.h(jSONArray);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.bg8, (ViewGroup) this, true);
        this.f349737d = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.gla);
        this.f349744n = viewFindViewById;
        if (this.f349748r) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "initRootView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "initRootView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "initRootView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "initRootView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f349737d.findViewById(R.id.gn9).setOnClickListener(new w1(this));
        this.f349753w = false;
        n0 n0Var = new n0(getContext(), 8762, this.f349750t);
        this.f349741h = n0Var;
        n0Var.setBackgroundColor(getResources().getColor(R.color.aaw));
        this.f349741h.f(new r1(this));
        Context context = this.f349754x;
        this.f349746p = com.tencent.mm.ui.widget.dialog.r3.d(context, context.getString(R.string.ggd), false, 3, null);
        this.f349741h.setOnItemClickListener(new s1(this));
        b(this.f349741h, -1, -1);
        View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.bdr, (ViewGroup) this, false);
        this.f349738e = viewInflate2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewInflate2, arrayList3.toArray(), "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "createEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewInflate2, "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "createEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        b(this.f349738e, -1, -1);
        View viewInflate3 = LayoutInflater.from(getContext()).inflate(R.layout.bdv, (ViewGroup) this, false);
        this.f349739f = viewInflate3;
        ((Button) viewInflate3.findViewById(R.id.gpm)).setOnClickListener(new u1(this));
        View view = this.f349739f;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "createWeakNetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "createWeakNetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        b(this.f349739f, -1, -1);
        boolean z16 = r4.H(t.b("game_haowan_mmkv_key")).getBoolean("game_publish_gallery_first_enter", true);
        this.f349742i = z16;
        if (z16) {
            View viewInflate4 = LayoutInflater.from(getContext()).inflate(R.layout.bds, (ViewGroup) this.f349741h, false);
            this.f349743m = viewInflate4;
            ((ImageView) viewInflate4.findViewById(R.id.glp)).setOnClickListener(new v1(this));
            n0 n0Var2 = this.f349741h;
            n0Var2.X1.f349866g.add(this.f349743m);
            f(503, 1, null);
        }
        View viewInflate5 = LayoutInflater.from(getContext()).inflate(R.layout.bhz, (ViewGroup) null);
        this.f349755y = (ViewPager) viewInflate5.findViewById(R.id.p16);
        this.f349756z = (TextView) viewInflate5.findViewById(R.id.ond);
        this.f349741h.X1.f349866g.add(viewInflate5);
        View viewInflate6 = LayoutInflater.from(getContext()).inflate(R.layout.bdt, (ViewGroup) this, false);
        this.f349740g = viewInflate6;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(viewInflate6, arrayList5.toArray(), "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "createLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate6.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewInflate6, "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "createLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        b(this.f349740g, -1, -1);
        LinkedList linkedListC = this.f349745o.c();
        if (x8.L0(linkedListC)) {
            View view2 = this.f349740g;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view2, arrayList6.toArray(), "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            g(linkedListC, false, true);
        }
        GamePBCacheEvent gamePBCacheEvent = new GamePBCacheEvent();
        ve veVar = gamePBCacheEvent.f51714g;
        veVar.f214351a = 1;
        veVar.f214352b = "cache_video_recommend";
        gamePBCacheEvent.e();
        byte[] bArr = veVar.f214353c;
        if (!x8.M0(bArr)) {
            yt2.o oVar = new yt2.o();
            try {
                oVar.parseFrom(bArr);
                e(oVar);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameHaoWanGalleryView", e16.getMessage(), null);
            }
        }
        rg0.j1.d().a(9911, this);
        rg0.j1.d().g(new au2.h());
        getDataFromNet();
    }
}

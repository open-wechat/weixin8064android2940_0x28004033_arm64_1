package rv2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.ThreeDotsLoadingView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes6.dex */
public class w2 extends FrameLayout {

    /* renamed from: d */
    public t f350004d;

    /* renamed from: e */
    public View f350005e;

    /* renamed from: f */
    public View f350006f;

    /* renamed from: g */
    public n0 f350007g;

    /* renamed from: h */
    public d2 f350008h;

    /* renamed from: i */
    public ThreeDotsLoadingView f350009i;

    /* renamed from: m */
    public final int f350010m;

    /* renamed from: n */
    public long f350011n;

    /* renamed from: o */
    public boolean f350012o;

    /* renamed from: p */
    public int f350013p;

    public w2(Context context, int i16) {
        super(context);
        this.f350012o = true;
        this.f350010m = i16;
        b(0, 1, null);
    }

    public void getDataFromNet() {
        this.f350004d.d(new u2(this));
    }

    public final void b(int i16, int i17, Map map) {
        if (map == null) {
            map = new HashMap();
        }
        com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 87, 8766, i16, i17, this.f350013p, vd0.a.a(6, map));
    }

    public final void c(LinkedList linkedList, boolean z16, boolean z17) {
        View view = this.f350006f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/media/GameTabGalleryView", "hideLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/media/GameTabGalleryView", "hideLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameTabGalleryView", "setData, data is null : %b", Boolean.valueOf(x8.L0(linkedList)));
        if (x8.L0(linkedList)) {
            View view2 = this.f350005e;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/media/GameTabGalleryView", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/game/media/GameTabGalleryView", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            b(502, 1, null);
        } else {
            View view3 = this.f350005e;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/game/media/GameTabGalleryView", "hideEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/game/media/GameTabGalleryView", "hideEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (r4.H(t.b("game_haowan_mmkv_key")).getBoolean("game_tab_gallery_first_enter", true)) {
                r4.H(t.b("game_haowan_mmkv_key")).putBoolean("game_tab_gallery_first_enter", false);
                com.tencent.mm.sdk.platformtools.x3.i(new v2(this), 500L);
            }
        }
        this.f350007g.f1(linkedList, z16, z17);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() throws IOException {
        super.onDetachedFromWindow();
        this.f350004d.a();
    }

    public void setLocalAlbumInfos(JSONArray jSONArray) throws IOException {
        t tVar = new t();
        this.f350004d = tVar;
        t.f349950p = tVar;
        tVar.h(jSONArray);
        n0 n0Var = new n0(getContext(), 8766, this.f350013p);
        this.f350007g = n0Var;
        n0Var.setBackgroundColor(-1);
        this.f350007g.f(new m2(this));
        this.f350007g.setOnItemClickListener(new n2(this));
        d2 d2Var = new d2(getContext());
        this.f350008h = d2Var;
        d2Var.setPullDownEnabled(true);
        this.f350008h.setNeedStay(true);
        this.f350008h.setOnPullDownListener(new p2(this));
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.bdu, (ViewGroup) this, false);
        this.f350009i = (ThreeDotsLoadingView) viewInflate.findViewById(R.id.gof);
        this.f350008h.f(viewInflate, this.f350007g);
        addView(this.f350008h, -1, -1);
        View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.bdr, (ViewGroup) this, false);
        this.f350005e = viewInflate2;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate2, arrayList.toArray(), "com/tencent/mm/plugin/game/media/GameTabGalleryView", "createEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate2, "com/tencent/mm/plugin/game/media/GameTabGalleryView", "createEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        addView(this.f350005e, -1, -1);
        View viewInflate3 = LayoutInflater.from(getContext()).inflate(R.layout.bdt, (ViewGroup) this, false);
        this.f350006f = viewInflate3;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewInflate3, arrayList2.toArray(), "com/tencent/mm/plugin/game/media/GameTabGalleryView", "createLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewInflate3, "com/tencent/mm/plugin/game/media/GameTabGalleryView", "createLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        addView(this.f350006f, -1, -1);
        LinkedList linkedListC = this.f350004d.c();
        if (x8.L0(linkedListC)) {
            View view = this.f350006f;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/game/media/GameTabGalleryView", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/media/GameTabGalleryView", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((ThreeDotsLoadingView) this.f350006f.findViewById(R.id.gn5)).e();
        } else {
            c(linkedListC, false, true);
            postDelayed(new q2(this), 0L);
        }
        getDataFromNet();
    }
}

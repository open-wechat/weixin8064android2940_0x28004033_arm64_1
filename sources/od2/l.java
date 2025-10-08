package od2;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import qb2.be;
import wq4.su1;

/* loaded from: classes3.dex */
public final class l extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final tb2.e f318342d;

    /* renamed from: e */
    public final String f318343e;

    /* renamed from: f */
    public final String f318344f;

    /* renamed from: g */
    public final ArrayList f318345g;

    /* renamed from: h */
    public final ArrayList f318346h;

    /* renamed from: i */
    public final be f318347i;

    /* renamed from: m */
    public final ArrayList f318348m;

    /* renamed from: n */
    public di5.q f318349n;

    /* renamed from: o */
    public di5.q f318350o;

    /* renamed from: p */
    public final boolean f318351p;

    public l(tb2.e liveData) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f318342d = liveData;
        this.f318343e = "FinderLiveAnchorMusicAdapter";
        this.f318344f = "finder_live_music_play.pag";
        ArrayList arrayList = new ArrayList();
        this.f318345g = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f318346h = arrayList2;
        be beVar = new be(new su1(), 0, 0, 1, false, 16, null);
        this.f318347i = beVar;
        ArrayList arrayList3 = new ArrayList();
        this.f318348m = arrayList3;
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ze();
        this.f318351p = true;
        md2.j4.f304079a.P("FinderLiveAnchorMusicAdapter");
        arrayList2.add(beVar);
        arrayList3.addAll(((zd2.v0) liveData.a(zd2.v0.class)).N3().f334755f);
        arrayList.addAll(arrayList2);
        arrayList.addAll(arrayList3);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318345g.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((be) this.f318345g.get(i16)).f334209d;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) throws Resources.NotFoundException {
        int i17;
        g holder = (g) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (!(holder instanceof i)) {
            if (holder instanceof h) {
                int size = this.f318348m.size();
                TextView textView = ((h) holder).f318208d;
                kotlin.jvm.internal.o.f(textView, "<get-musicCount>(...)");
                sj.a(textView);
                textView.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d4q, Integer.valueOf(size)));
                return;
            }
            return;
        }
        i iVar = (i) holder;
        Object obj = this.f318345g.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        be beVar = (be) obj;
        Resources resources = iVar.itemView.getContext().getResources();
        String string = beVar.f334206a.getString(2);
        xi0.l lVar = xi0.m.f423963a;
        su1 su1Var = beVar.f334206a;
        String string2 = resources.getString(R.string.d4r, string, lVar.b(su1Var.getInteger(12), ":"));
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
        oe2.z3 z3Var = new oe2.z3(su1Var.getString(4), f40.f119622f);
        ij0.f fVar = new ij0.f();
        fVar.f270473g = R.drawable.co_;
        gj0.c cVarB = m1Var.b(z3Var, fVar.a());
        MMRoundCornerImageView mMRoundCornerImageView = iVar.f318242e;
        kotlin.jvm.internal.o.f(mMRoundCornerImageView, "<get-musicCover>(...)");
        ((gj0.b) cVarB).b(mMRoundCornerImageView, true);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String string3 = su1Var.getString(1);
        TextView textView2 = iVar.f318243f;
        float textSize = textView2.getTextSize();
        ((w90.e) xVar).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string3, textSize));
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        TextView textView3 = iVar.f318244g;
        float textSize2 = textView3.getTextSize();
        ((w90.e) xVar2).getClass();
        textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, string2, textSize2));
        MMPAGView mMPAGView = iVar.f318241d;
        kotlin.jvm.internal.o.f(mMPAGView, "<get-musicIcon>(...)");
        View view = iVar.f318246i;
        kotlin.jvm.internal.o.f(view, "<get-playingBg>(...)");
        int i18 = beVar.f334207b;
        boolean z16 = this.f318351p;
        if (i18 == 1) {
            i17 = 0;
            if (z16) {
                mMPAGView.setVisibility(0);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (!mMPAGView.f()) {
                    mMPAGView.g();
                }
            } else {
                mMPAGView.setVisibility(8);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else if (i18 != 2) {
            if (z16) {
                mMPAGView.n();
            }
            mMPAGView.setVisibility(8);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            i17 = 0;
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            i17 = 0;
            if (z16) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                mMPAGView.n();
                mMPAGView.setProgress(0.0d);
                mMPAGView.setVisibility(0);
            } else {
                mMPAGView.setVisibility(8);
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        int i19 = beVar.f334207b;
        WeImageView weImageView = iVar.f318245h;
        if (i19 == 1) {
            weImageView.setVisibility(i17);
            weImageView.setImageResource(R.raw.icons_filled_pause);
        } else if (i19 != 2) {
            weImageView.setVisibility(8);
        } else {
            weImageView.setVisibility(i17);
            weImageView.setImageResource(R.raw.icons_filled_play);
        }
        iVar.itemView.setOnClickListener(new j(this, i16, beVar));
        iVar.itemView.setOnLongClickListener(new k(this, i16, beVar));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.amc, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new h(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.amj, parent, false);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new i(this, viewInflate2);
    }

    public final void v(boolean z16) {
        ArrayList arrayList = this.f318346h;
        arrayList.clear();
        arrayList.add(this.f318347i);
        ArrayList arrayList2 = this.f318348m;
        arrayList2.clear();
        arrayList2.addAll(((zd2.v0) this.f318342d.a(zd2.v0.class)).N3().f334755f);
        ArrayList arrayList3 = this.f318345g;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        if (z16) {
            notifyDataSetChanged();
        }
    }
}

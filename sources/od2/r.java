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
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import qb2.be;
import wq4.su1;

/* loaded from: classes3.dex */
public final class r extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final String f318502d = "FinderLiveAnchorMusicEditAdapter";

    /* renamed from: e */
    public final String f318503e = "finder_live_music_play.pag";

    /* renamed from: f */
    public final List f318504f = new ArrayList();

    /* renamed from: g */
    public final ArrayList f318505g;

    /* renamed from: h */
    public final ArrayList f318506h;

    /* renamed from: i */
    public final be f318507i;

    /* renamed from: m */
    public be f318508m;

    /* renamed from: n */
    public be f318509n;

    /* renamed from: o */
    public di5.q f318510o;

    /* renamed from: p */
    public final boolean f318511p;

    public r() {
        ArrayList arrayList = new ArrayList();
        this.f318505g = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f318506h = arrayList2;
        be beVar = new be(new su1(), 0, 0, 1, false, 16, null);
        this.f318507i = beVar;
        this.f318509n = this.f318508m;
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ze();
        this.f318511p = true;
        md2.j4.f304079a.P("FinderLiveAnchorMusicEditAdapter");
        arrayList2.add(beVar);
        arrayList.addAll(arrayList2);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        int size = this.f318505g.size();
        md2.k4.f304092a.M2(this.f318502d, "getItemCount " + size);
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((be) this.f318505g.get(i16)).f334209d;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) throws Resources.NotFoundException {
        m holder = (m) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (!(holder instanceof o)) {
            if (holder instanceof n) {
                n nVar = (n) holder;
                int size = ((ArrayList) this.f318504f).size();
                TextView textView = nVar.f318391d;
                kotlin.jvm.internal.o.f(textView, "<get-musicCount>(...)");
                sj.a(textView);
                textView.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d4q, Integer.valueOf(size)));
                View view = nVar.f318392e;
                kotlin.jvm.internal.o.f(view, "<get-divider>(...)");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.leftMargin = (int) view.getResources().getDimension(R.dimen.db);
                }
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        o oVar = (o) holder;
        Object obj = this.f318505g.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        be beVar = (be) obj;
        oVar.f318411d.setChecked(beVar.f334210e);
        Resources resources = oVar.itemView.getContext().getResources();
        su1 su1Var = beVar.f334206a;
        String string = resources.getString(R.string.d4r, su1Var.getString(2), xi0.m.f423963a.b(su1Var.getInteger(12), ":"));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
        oe2.z3 z3Var = new oe2.z3(su1Var.getString(4), f40.f119622f);
        ij0.f fVar = new ij0.f();
        fVar.f270473g = R.drawable.co_;
        gj0.c cVarB = m1Var.b(z3Var, fVar.a());
        MMRoundCornerImageView mMRoundCornerImageView = oVar.f318413f;
        kotlin.jvm.internal.o.f(mMRoundCornerImageView, "<get-musicCover>(...)");
        ((gj0.b) cVarB).b(mMRoundCornerImageView, true);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String string2 = su1Var.getString(1);
        TextView textView2 = oVar.f318414g;
        float textSize = textView2.getTextSize();
        ((w90.e) xVar).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string2, textSize));
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        TextView textView3 = oVar.f318415h;
        float textSize2 = textView3.getTextSize();
        ((w90.e) xVar2).getClass();
        textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, string, textSize2));
        MMPAGView mMPAGView = oVar.f318412e;
        kotlin.jvm.internal.o.f(mMPAGView, "<get-musicIcon>(...)");
        View view2 = oVar.f318416i;
        kotlin.jvm.internal.o.f(view2, "<get-playingBg>(...)");
        int i17 = beVar.f334207b;
        boolean z16 = this.f318511p;
        if (i17 != 1) {
            if (i17 != 2) {
                if (z16) {
                    mMPAGView.n();
                }
                mMPAGView.setVisibility(8);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicEditAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicEditAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (z16) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicEditAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicEditAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                mMPAGView.n();
                mMPAGView.setProgress(0.0d);
                mMPAGView.setVisibility(0);
            } else {
                mMPAGView.setVisibility(8);
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicEditAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicEditAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else if (z16) {
            mMPAGView.setVisibility(0);
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicEditAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicEditAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (!mMPAGView.f()) {
                mMPAGView.g();
            }
        } else {
            mMPAGView.setVisibility(8);
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicEditAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicEditAdapter", "setPagViewState", "(Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        oVar.itemView.setOnClickListener(new q(this, oVar, i16, beVar));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.amc, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new n(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.amf, parent, false);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new o(this, viewInflate2);
    }

    public final void v(ArrayList arrayList, String str) {
        if (md2.j4.f304079a.E()) {
            StringBuilder sb6 = new StringBuilder(str + "(MusicList):");
            if (arrayList != null) {
                int i16 = 0;
                for (Object obj : arrayList) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    sb6.append("[" + i16 + ',' + ((be) obj) + ']');
                    i16 = i17;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.f318502d, sb6.toString(), null);
        }
    }
}

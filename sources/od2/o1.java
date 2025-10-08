package od2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import qb2.ee;

/* loaded from: classes3.dex */
public final class o1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final tb2.e f318418d;

    /* renamed from: e */
    public final Context f318419e;

    /* renamed from: f */
    public final String f318420f;

    /* renamed from: g */
    public final String f318421g;

    /* renamed from: h */
    public final ArrayList f318422h;

    /* renamed from: i */
    public di5.p f318423i;

    /* renamed from: m */
    public di5.q f318424m;

    /* renamed from: n */
    public di5.p f318425n;

    /* renamed from: o */
    public di5.l f318426o;

    /* renamed from: p */
    public final boolean f318427p;

    /* renamed from: q */
    public final String f318428q;

    /* renamed from: r */
    public int f318429r;

    /* renamed from: s */
    public final int f318430s;

    public o1(tb2.e liveData, Context context) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(context, "context");
        this.f318418d = liveData;
        this.f318419e = context;
        this.f318420f = "FinderLiveAnchorSingSongListAdapter";
        this.f318421g = "finder_live_sing_song_play.pag";
        ArrayList arrayList = new ArrayList();
        this.f318422h = arrayList;
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ze();
        this.f318427p = true;
        this.f318428q = "-";
        this.f318430s = 8;
        md2.j4.f304079a.P("FinderLiveAnchorSingSongListAdapter");
        arrayList.addAll(((zd2.e6) liveData.a(zd2.e6.class)).f443751f.f334879b);
    }

    public final void A(boolean z16) {
        di5.l lVar;
        ArrayList arrayList = this.f318422h;
        arrayList.clear();
        tb2.e eVar = this.f318418d;
        arrayList.addAll(((zd2.e6) eVar.a(zd2.e6.class)).f443751f.f334879b);
        if (z16) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ee) it.next()).f334316f = false;
            }
        }
        CharSequence charSequence = (CharSequence) ((zd2.e6) eVar.a(zd2.e6.class)).f443753h.getValue();
        if (!(charSequence == null || charSequence.length() == 0)) {
            String str = (String) ((zd2.e6) eVar.a(zd2.e6.class)).f443753h.getValue();
            if (str == null) {
                str = "";
            }
            int i16 = 0;
            for (Object obj : arrayList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                if (kotlin.jvm.internal.o.b(((ee) obj).f334311a, str) && (lVar = this.f318426o) != null) {
                    lVar.invoke(Integer.valueOf(i16));
                }
                i16 = i17;
            }
        }
        Boolean bool = (Boolean) ((zd2.e6) eVar.a(zd2.e6.class)).f443754i.getValue();
        y(bool != null ? bool.booleanValue() : false);
        LinkedList linkedList = ((zd2.e6) eVar.a(zd2.e6.class)).f443756n;
        Iterator it5 = arrayList.iterator();
        int i18 = 0;
        while (it5.hasNext()) {
            Object next = it5.next();
            int i19 = i18 + 1;
            if (i18 < 0) {
                ph5.c0.p();
                throw null;
            }
            ee eeVar = (ee) next;
            if (linkedList.contains(eeVar.f334311a)) {
                eeVar.f334315e = false;
                eeVar.f334312b = 0L;
                eeVar.f334318h = "";
                if (eeVar.f334313c == 4) {
                    x(i18, eeVar);
                }
            }
            i18 = i19;
        }
        notifyDataSetChanged();
        ee eeVar2 = (ee) ph5.n0.X(arrayList);
        if (eeVar2 != null && eeVar2.f334313c == 4) {
            this.f318429r = 1;
        } else {
            this.f318429r = 0;
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318422h.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((ee) this.f318422h.get(i16)).f334313c;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        k1 holder = (k1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        w(holder, i16);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.ana, null);
        kotlin.jvm.internal.o.d(viewInflate);
        return new k1(this, viewInflate);
    }

    public final void v(k1 holder, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = this.f318419e;
        TextView textView = holder.f318317i;
        if (z16) {
            textView.setText(context.getResources().getString(R.string.ef2));
            textView.setTextColor(context.getResources().getColor(R.color.an));
            textView.setBackground(textView.getContext().getResources().getDrawable(R.drawable.a06));
        } else {
            textView.setText(context.getResources().getString(R.string.ef_));
            textView.setTextColor(context.getResources().getColor(R.color.FG_0));
            textView.setBackground(textView.getContext().getResources().getDrawable(R.drawable.a07));
        }
    }

    public final void w(k1 k1Var, int i16) {
        CharSequence charSequenceJ;
        int i17;
        ArrayList arrayList = this.f318422h;
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        ee eeVar = (ee) obj;
        ee eeVar2 = (ee) arrayList.get(i16);
        if (eeVar2.f334315e && eeVar2.a()) {
            k1Var.f318314f.setAlpha(1.0f);
            k1Var.f318315g.setAlpha(1.0f);
            k1Var.f318316h.setAlpha(1.0f);
            k1Var.f318320o.setAlpha(1.0f);
        } else {
            k1Var.f318314f.setAlpha(0.3f);
            k1Var.f318315g.setAlpha(0.3f);
            k1Var.f318316h.setAlpha(0.3f);
            k1Var.f318320o.setAlpha(0.3f);
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String str = eeVar.f334311a;
        TextView textView = k1Var.f318315g;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        long j16 = eeVar.f334312b;
        String str2 = this.f318428q;
        TextView textView2 = k1Var.f318320o;
        if (j16 > 0) {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            String strValueOf = String.valueOf(eeVar.f334312b);
            float textSize2 = textView2.getTextSize();
            ((w90.e) xVar2).getClass();
            charSequenceJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context2, strValueOf, textSize2);
        } else {
            charSequenceJ = str2;
        }
        textView2.setText(charSequenceJ);
        String str3 = eeVar.f334318h;
        boolean z16 = str3 == null || str3.length() == 0;
        TextView textView3 = k1Var.f318316h;
        if (z16) {
            textView3.setVisibility(8);
        } else {
            x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
            Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            String str4 = eeVar.f334318h;
            float textSize3 = textView3.getTextSize();
            ((w90.e) xVar3).getClass();
            textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context3, str4, textSize3));
            textView3.setVisibility(0);
        }
        boolean zW4 = ((zd2.v0) this.f318418d.a(zd2.v0.class)).W4();
        FrameLayout frameLayout = k1Var.f318312d;
        ConstraintLayout constraintLayout = k1Var.f318319n;
        TextView textView4 = k1Var.f318314f;
        if (zW4) {
            frameLayout.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = is4.a.b(k1Var.itemView.getContext(), 8);
            TextView textView5 = k1Var.f318317i;
            if (textView5.getVisibility() == 8) {
                textView2.setVisibility(0);
            }
            MMPAGView mMPAGView = k1Var.f318313e;
            kotlin.jvm.internal.o.f(mMPAGView, "<get-singSongIcon>(...)");
            int i18 = eeVar.f334313c;
            boolean z17 = this.f318427p;
            if (i18 != 4) {
                if (z17) {
                    mMPAGView.n();
                }
                mMPAGView.setVisibility(8);
            } else if (z17) {
                mMPAGView.setVisibility(0);
                if (!mMPAGView.f()) {
                    mMPAGView.g();
                }
            } else {
                mMPAGView.setVisibility(8);
            }
            textView4.setText(String.valueOf((i16 + 1) - this.f318429r));
            if (((ee) arrayList.get(i16)).f334313c == 4) {
                v(k1Var, false);
            } else {
                v(k1Var, true);
            }
            if (eeVar.f334313c == 4) {
                mMPAGView.setVisibility(0);
                textView4.setVisibility(8);
                textView2.setVisibility(8);
                textView5.setVisibility(0);
                textView.setTextColor(k1Var.itemView.getResources().getColor(R.color.m));
                textView3.setTextColor(k1Var.itemView.getResources().getColor(R.color.Brand_Alpha_0_5));
            } else {
                mMPAGView.setVisibility(8);
                textView4.setVisibility(0);
                textView2.setVisibility(0);
                textView5.setVisibility(8);
                textView.setTextColor(k1Var.itemView.getResources().getColor(R.color.FG_0));
                textView3.setTextColor(k1Var.itemView.getResources().getColor(R.color.ta));
            }
            if (eeVar.f334316f) {
                textView4.setText(str2);
            }
            md2.k4 k4Var = md2.k4.f304092a;
            kotlin.jvm.internal.o.f(textView5, "<get-singSongClickBtn>(...)");
            md2.k4.b3(k4Var, textView5, 0, 0, 6, null);
            textView5.setOnClickListener(new l1(eeVar, this, i16));
            kotlin.jvm.internal.o.f(textView5, "<get-singSongClickBtn>(...)");
            sj.a(textView5);
            k1Var.itemView.setOnClickListener(new m1(this, eeVar, i16));
        } else {
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = is4.a.b(k1Var.itemView.getContext(), 16);
            frameLayout.setVisibility(8);
            textView3.setVisibility(8);
            textView2.setVisibility(8);
        }
        TextView textView6 = k1Var.f318321p;
        kotlin.jvm.internal.o.f(textView6, "<get-auditStatus>(...)");
        p1.a(textView6, eeVar);
        if (eeVar.a()) {
            i17 = 8;
        } else {
            kotlin.jvm.internal.o.f(textView2, "<get-singSongHeat>(...)");
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            i17 = 8;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(textView2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapter", "onBindSingSongHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapter$SingSongViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(textView2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapter", "onBindSingSongHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapter$SingSongViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            kotlin.jvm.internal.o.f(textView4, "<get-singSongRank>(...)");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(textView4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapter", "onBindSingSongHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapter$SingSongViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(textView4, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapter", "onBindSingSongHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapter$SingSongViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int i19 = this.f318430s;
        ConstraintLayout constraintLayout2 = k1Var.f318318m;
        if (i16 < i19 || i16 != arrayList.size() - 1) {
            constraintLayout2.setVisibility(i17);
        } else {
            constraintLayout2.setVisibility(0);
        }
        k1Var.itemView.setOnLongClickListener(new n1(this, i16, eeVar));
    }

    public final void x(int i16, ee songItem) {
        kotlin.jvm.internal.o.g(songItem, "songItem");
        com.tencent.mm.sdk.platformtools.m2.j(this.f318420f, ((ee) this.f318422h.get(i16)).f334311a + ", MUSIC_DEFAULT}", null);
        di5.p pVar = this.f318425n;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(i16), songItem);
        }
    }

    public final void y(boolean z16) {
        ArrayList<ee> arrayList = this.f318422h;
        if (z16) {
            zd2.e6 e6Var = (zd2.e6) this.f318418d.a(zd2.e6.class);
            for (ee eeVar : arrayList) {
                if (!e6Var.f443756n.contains(eeVar.f334311a)) {
                    eeVar.f334315e = true;
                }
            }
        } else {
            int i16 = 0;
            for (Object obj : arrayList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                ee eeVar2 = (ee) obj;
                eeVar2.f334315e = false;
                eeVar2.f334312b = 0L;
                eeVar2.f334318h = "";
                if (eeVar2.f334313c == 4) {
                    x(i16, eeVar2);
                }
                i16 = i17;
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16, List payloads) {
        k1 holder = (k1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        if (payloads.isEmpty()) {
            w(holder, i16);
            return;
        }
        if (((ee) this.f318422h.get(i16)).f334313c != 4) {
            for (Object obj : payloads) {
                boolean z16 = obj instanceof Boolean;
                TextView textView = holder.f318320o;
                TextView textView2 = holder.f318317i;
                if (z16 && kotlin.jvm.internal.o.b(obj, Boolean.TRUE)) {
                    textView2.setVisibility(0);
                    textView.setVisibility(8);
                } else if (z16 && kotlin.jvm.internal.o.b(obj, Boolean.FALSE)) {
                    textView2.setVisibility(8);
                    textView.setVisibility(0);
                }
            }
        }
    }
}

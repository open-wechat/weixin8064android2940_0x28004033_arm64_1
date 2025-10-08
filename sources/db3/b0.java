package db3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.music.ui.view.MusicMainSeekBar;
import com.tencent.mm.plugin.mv.ui.adapter.MusicLyricLayoutManager;
import com.tencent.mm.plugin.mv.ui.uic.m8;
import com.tencent.mm.plugin.mv.ui.uic.n0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.qa;
import f12.a1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import md2.k4;
import ph5.q1;
import rg0.j1;
import xa3.j0;

/* loaded from: classes9.dex */
public final class b0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final AppCompatActivity f209769e;

    /* renamed from: f, reason: collision with root package name */
    public final m8 f209770f;

    /* renamed from: g, reason: collision with root package name */
    public final Runnable f209771g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f209772h;

    public b0(AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f209769e = activity;
        this.f209770f = new m8();
        this.f209771g = new g(this);
    }

    public static final void n(b0 b0Var, s0 s0Var, e eVar, int i16) {
        AppCompatActivity activity = b0Var.f209769e;
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = d05.z.f207384a.a(activity).a(n0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        n0 n0Var = (n0) c1VarA;
        StringBuilder sb6 = new StringBuilder("likeMvClick ");
        sb6.append(eVar.f209781d.f421966c);
        sb6.append(' ');
        xa3.u uVar = eVar.f209781d;
        sb6.append(uVar.f421967d);
        sb6.append(' ');
        sb6.append(uVar.f421979p);
        m2.j("MicroMsg.Mv.MvItemConvert", sb6.toString(), null);
        int i17 = uVar.f421979p;
        j0 j0Var = j0.f421921a;
        if (i17 == 1) {
            boolean z16 = !uVar.f421977n;
            uVar.f421977n = z16;
            if (z16) {
                uVar.f421974k++;
            } else {
                uVar.f421974k--;
            }
            b0Var.s(s0Var, eVar);
            Long l16 = uVar.f421966c;
            String str = uVar.f421967d;
            if (l16 == null || str == null) {
                return;
            }
            long jLongValue = l16.longValue();
            j0Var.h(b0Var.f209769e, n0Var.f142495i, uVar, uVar.f421977n ? 1 : 2, i16);
            j1.d().g(new za3.h(jLongValue, str, uVar.f421977n));
            return;
        }
        if (i17 == 4) {
            boolean z17 = !uVar.f421977n;
            uVar.f421977n = z17;
            if (z17) {
                uVar.f421974k++;
            } else {
                uVar.f421974k--;
            }
            b0Var.s(s0Var, eVar);
            FinderObject finderObject = uVar.f421983t;
            Long lValueOf = finderObject != null ? Long.valueOf(finderObject.getId()) : null;
            FinderObject finderObject2 = uVar.f421983t;
            String objectNonceId = finderObject2 != null ? finderObject2.getObjectNonceId() : null;
            if (lValueOf == null || objectNonceId == null) {
                return;
            }
            j1.d().g(new za3.h(lValueOf.longValue(), objectNonceId, uVar.f421977n));
            j0Var.h(b0Var.f209769e, n0Var.f142495i, uVar, uVar.f421977n ? 1 : 2, i16);
        }
    }

    @Override // c75.r
    public int e() {
        return R.layout.f45339c51;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x095b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0c8b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r48, c75.c r49, int r50, int r51, boolean r52, java.util.List r53) {
        /*
            Method dump skipped, instructions count: 3231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: db3.b0.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        ((MusicMainSeekBar) holder.itemView.findViewById(R.id.j8z)).setOnSeekBarChange(new z(this, holder));
        RecyclerView recyclerView2 = (RecyclerView) holder.itemView.findViewById(R.id.j7o);
        if (recyclerView2 != null) {
            Context context = holder.itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            recyclerView2.setLayoutManager(new MusicLyricLayoutManager(context, 0, false, 6, null));
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) (recyclerView2 != null ? recyclerView2.getLayoutParams() : null);
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.topMargin = (int) ((this.f209769e.getResources().getDisplayMetrics().heightPixels * 0.37f) - is4.a.b(holder.itemView.getContext(), 15));
    }

    @Override // c75.r
    public void l(s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final String o(int i16) {
        long j16 = i16;
        ((a1) ((qa) bv4.n0.c(qa.class))).getClass();
        return k4.f304092a.T(j16, 4);
    }

    public final void p(s0 holder, e item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        AppCompatActivity activity = this.f209769e;
        kotlin.jvm.internal.o.g(activity, "activity");
        if (((n0) d05.z.f207384a.a(activity).a(n0.class)).f142503t) {
            View viewFindViewById = holder.itemView.findViewById(R.id.im7);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = holder.itemView.findViewById(R.id.f42087im3);
            if (viewFindViewById2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        int i16 = item.f209781d.f421979p;
        if (i16 == 1) {
            View viewFindViewById3 = holder.itemView.findViewById(R.id.im7);
            if (viewFindViewById3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById4 = holder.itemView.findViewById(R.id.f42087im3);
            if (viewFindViewById4 == null) {
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 == 2) {
            View viewFindViewById5 = holder.itemView.findViewById(R.id.im7);
            if (viewFindViewById5 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById6 = holder.itemView.findViewById(R.id.f42087im3);
            if (viewFindViewById6 == null) {
                return;
            }
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById6, arrayList6.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 != 3) {
            if (i16 != 4) {
                return;
            }
            View viewFindViewById7 = holder.itemView.findViewById(R.id.im7);
            if (viewFindViewById7 != null) {
                ArrayList arrayList7 = new ArrayList();
                ThreadLocal threadLocal7 = je0.c.f279565a;
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                ie0.a.d(viewFindViewById7, arrayList7.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById8 = holder.itemView.findViewById(R.id.f42087im3);
            if (viewFindViewById8 == null) {
                return;
            }
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal8 = je0.c.f279565a;
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(viewFindViewById8, arrayList8.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById9 = holder.itemView.findViewById(R.id.im7);
        if (viewFindViewById9 != null) {
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal9 = je0.c.f279565a;
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(viewFindViewById9, arrayList9.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(viewFindViewById9, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById10 = holder.itemView.findViewById(R.id.f42087im3);
        if (viewFindViewById10 != null) {
            ArrayList arrayList10 = new ArrayList();
            ThreadLocal threadLocal10 = je0.c.f279565a;
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(viewFindViewById10, arrayList10.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById10.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(viewFindViewById10, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/convert/MvConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById11 = holder.itemView.findViewById(R.id.f42087im3);
        if (viewFindViewById11 != null) {
            viewFindViewById11.setOnClickListener(new p(item));
        }
    }

    public final void q(s0 s0Var, e eVar) {
        TextView textView = (TextView) s0Var.itemView.findViewById(R.id.c6s);
        int i16 = eVar.f209781d.f421976m;
        if (i16 > 0) {
            textView.setText(o(i16));
        } else {
            textView.setText(this.f209769e.getResources().getString(R.string.cpb));
        }
    }

    public final void r(s0 holder, e item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        Integer numValueOf = Integer.valueOf(R.id.gbk);
        Set setY0 = ph5.z.y0(new Integer[]{Integer.valueOf(R.id.ndq), Integer.valueOf(R.id.bzk), numValueOf, Integer.valueOf(R.id.gcd)});
        AppCompatActivity activity = this.f209769e;
        kotlin.jvm.internal.o.g(activity, "activity");
        boolean z16 = ((n0) d05.z.f207384a.a(activity).a(n0.class)).f142503t;
        m8 m8Var = this.f209770f;
        if (z16) {
            m8Var.a(holder.itemView);
            m8Var.b(setY0);
            m8Var.f142488b.clear();
        } else {
            q1.f(setY0, numValueOf);
            m8Var.a(holder.itemView);
            m8Var.c(setY0);
            m8Var.f142488b.clear();
        }
    }

    public final void s(s0 s0Var, e eVar) {
        WeImageView weImageView = (WeImageView) s0Var.itemView.findViewById(R.id.h6i);
        if (eVar.f209781d.f421977n) {
            weImageView.setImageResource(R.raw.icons_filled_like);
            weImageView.setIconColor(s0Var.itemView.getResources().getColor(R.color.f35373ac));
        } else {
            weImageView.setImageResource(R.raw.icons_filled_like);
            weImageView.setIconColor(s0Var.itemView.getResources().getColor(R.color.f35393an));
        }
        TextView textView = (TextView) s0Var.itemView.findViewById(R.id.i1g);
        xa3.u uVar = eVar.f209781d;
        int i16 = uVar.f421974k;
        if (i16 > 0) {
            textView.setText(o(i16));
        } else {
            textView.setText(s0Var.itemView.getResources().getString(R.string.h3y));
        }
        m2.j("MicroMsg.Mv.MvItemConvert", "updateLikeStatus isLike:" + uVar.f421977n + " likeCount:" + uVar.f421974k, null);
    }
}

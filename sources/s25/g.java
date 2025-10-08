package s25;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.m;
import bw.g1;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import hl.j1;
import ia0.f1;
import ja0.k0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.f0;
import rt.b0;
import rt.z;
import wk5.n0;

/* loaded from: classes.dex */
public final class g extends r {

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f351524e = oh5.h.a(e.f351521d);

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f351525f = oh5.h.a(d.f351520d);

    @Override // c75.r
    public int e() {
        return is4.a.D(a3.f181960a) ? R.layout.c5q : R.layout.c5p;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        f0 f0Var;
        j item = (j) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        View view = holder.itemView;
        j1 j1Var = new j1(view);
        String str = item.f351530f;
        String str2 = n0.K(str) ^ true ? str : null;
        if (str2 != null) {
            ((w) ((z) bv4.n0.c(z.class))).ma(j1Var.a(), str2, 0.1f);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ImageView imageViewA = j1Var.a();
            m mVarC = bv4.n0.c(b0.class);
            o.f(mVarC, "getService(...)");
            imageViewA.setImageBitmap(b0.Z9((b0) mVarC, 0.0f, 1, null));
        }
        j1Var.a().setVisibility(item.D ? 8 : 0);
        if (item.f351536o) {
            j1Var.d().setVisibility(0);
            j1Var.c().setText(item.f351537p);
            if (item.f351539r) {
                oj.p0(j1Var.c().getPaint());
            }
        } else {
            j1Var.d().setVisibility(8);
        }
        if (item.f351538q != 0) {
            j1Var.d().setBackgroundColor(item.f351538q);
            j1Var.c().setBackgroundColor(item.f351538q);
        }
        if (item.f351545x) {
            if (item.f351543v) {
                j1Var.j().setChecked(true);
                j1Var.j().setEnabled(false);
                j1Var.j().setBackgroundResource(oj.C() ? R.raw.checkbox_selected_grey_dark : R.raw.checkbox_selected_grey);
            } else {
                j1Var.j().setChecked(item.f351544w);
                j1Var.j().setEnabled(true);
                j1Var.j().setBackgroundResource(R.drawable.aoe);
            }
            j1Var.j().setVisibility(0);
        } else {
            j1Var.j().setVisibility(8);
        }
        if (item.f351547z && j1Var.j().getVisibility() == 0) {
            j1Var.j().setVisibility(4);
        }
        if (j1Var.f262717e == null) {
            j1Var.f262717e = (WeImageView) view.findViewById(R.id.m38);
        }
        j1Var.f262717e.setVisibility(item.A ? 0 : 8);
        j1Var.e().setVisibility(item.C ? 0 : 8);
        if (item.f351540s) {
            if (oj.C()) {
                j1Var.b().setBackgroundResource(R.color.f36143vu);
            } else {
                j1Var.b().setBackgroundResource(R.color.f36142vt);
            }
            View viewB = j1Var.b();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewB, arrayList.toArray(), "com/tencent/mm/ui/mvvm/item/SelectContactItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/mvvm/item/SelectContactListItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewB, "com/tencent/mm/ui/mvvm/item/SelectContactItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/mvvm/item/SelectContactListItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewB2 = j1Var.b();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewB2, arrayList2.toArray(), "com/tencent/mm/ui/mvvm/item/SelectContactItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/mvvm/item/SelectContactListItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewB2, "com/tencent/mm/ui/mvvm/item/SelectContactItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/mvvm/item/SelectContactListItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (item.f351541t) {
            if (j1Var.f262730r == null) {
                j1Var.f262730r = (TextView) view.findViewById(R.id.n0e);
            }
            j1Var.f262730r.setVisibility(0);
        } else {
            if (j1Var.f262730r == null) {
                j1Var.f262730r = (TextView) view.findViewById(R.id.n0e);
            }
            j1Var.f262730r.setVisibility(8);
        }
        if (item.f351542u) {
            if (j1Var.f262721i == null) {
                j1Var.f262721i = (LinearLayout) view.findViewById(R.id.f43061tu1);
            }
            j1Var.f262721i.setVisibility(0);
        } else {
            if (j1Var.f262721i == null) {
                j1Var.f262721i = (LinearLayout) view.findViewById(R.id.f43061tu1);
            }
            j1Var.f262721i.setVisibility(8);
        }
        item.f351532h.e(j1Var, holder, item, i16, i17, z16, list);
        e3.a(item.f351531g, j1Var.g());
        j1Var.g().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        if (item.B) {
            if (j1Var.f262725m == null) {
                j1Var.f262725m = (ImageView) view.findViewById(R.id.tjt);
            }
            j1Var.f262725m.setVisibility(0);
        } else {
            if (j1Var.f262725m == null) {
                j1Var.f262725m = (ImageView) view.findViewById(R.id.tjt);
            }
            j1Var.f262725m.setVisibility(8);
            j1Var.g().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            ((f1) ((k0) bv4.n0.c(k0.class))).aa(j1Var.g(), str, is4.a.h(holder.f20431e, R.dimen.f36509cq));
        }
        if (item.E > 0) {
            j1Var.i().setVisibility(0);
            j1Var.i().setText(j1Var.i().getResources().getString(R.string.n6d, Integer.valueOf(item.E)));
        } else if (item.F != -1) {
            j1Var.i().setVisibility(0);
            j1Var.i().setText(j1Var.i().getResources().getString(R.string.n6c, Integer.valueOf(item.F)));
        } else {
            j1Var.i().setVisibility(8);
        }
        if (((bw.j) ((g1) bv4.n0.c(g1.class))).ga(str)) {
            if (j1Var.f262715c == null) {
                j1Var.f262715c = (WeImageView) view.findViewById(R.id.f40302sj1);
            }
            j1Var.f262715c.setVisibility(0);
        } else {
            if (j1Var.f262715c == null) {
                j1Var.f262715c = (WeImageView) view.findViewById(R.id.f40302sj1);
            }
            j1Var.f262715c.setVisibility(8);
        }
        e3.a(item.f351534m, j1Var.h());
        CharSequence charSequence = item.f351535n;
        if (j1Var.f262716d == null) {
            j1Var.f262716d = (TextView) view.findViewById(R.id.cut);
        }
        e3.a(charSequence, j1Var.f262716d);
        if (j1Var.h().getVisibility() == 0) {
            j1Var.f().getViewTreeObserver().addOnGlobalLayoutListener(new f(j1Var, this));
        }
    }
}

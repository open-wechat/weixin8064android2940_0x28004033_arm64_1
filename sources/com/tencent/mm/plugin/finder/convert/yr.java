package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes2.dex */
public final class yr extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f99339e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f99340f;

    /* renamed from: g, reason: collision with root package name */
    public final ViewOutlineProvider f99341g;

    public yr(boolean z16, HashSet hashSet) {
        this.f99339e = z16;
        this.f99340f = hashSet;
        this.f99341g = new wr();
    }

    @Override // c75.r
    public int e() {
        return R.layout.f45132di5;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String str;
        String str2;
        qi2.m item = (qi2.m) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        ((TextView) holder.n(R.id.qed)).setText(item.k());
        TextView textView = (TextView) holder.n(R.id.f40599qe4);
        StringBuilder sb6 = new StringBuilder();
        boolean zP = item.p();
        Context context = holder.f20431e;
        if (zP) {
            sb6.append(context.getString(R.string.f47239lq0));
            if (item.f() != 0) {
                sb6.append(" ");
                sb6.append(context.getString(R.string.f47240lq1, String.valueOf(item.f())));
            }
        } else {
            sb6.append(context.getString(R.string.mgv));
            if (item.f() != 0) {
                sb6.append(" ");
                sb6.append(context.getString(R.string.mgw, String.valueOf(item.f())));
            }
        }
        if (item.a() != 0) {
            sb6.append(" ");
            sb6.append(context.getString(R.string.lq5, String.valueOf(item.a())));
        }
        textView.setText(sb6.toString());
        ImageView imageView = (ImageView) holder.n(R.id.f40600qe5);
        imageView.setOutlineProvider(this.f99341g);
        imageView.setClipToOutline(true);
        int i18 = 0;
        if (item.c().length() == 0) {
            imageView.setImageResource(R.color.BW_0_Alpha_0_1);
        } else {
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.e().c(new oe2.z3(item.c(), f40.f119622f), imageView, p1Var.h(oe2.o1.f319035q));
        }
        if (item.g()) {
            ((TextView) holder.n(R.id.qee)).setText(context.getString(R.string.lqb, String.valueOf(item.i())));
        } else {
            ((TextView) holder.n(R.id.qee)).setText(context.getString(R.string.lqa, String.valueOf(item.i())));
        }
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.itemView, "paid_collection");
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        View view = holder.itemView;
        oh5.l[] lVarArr = new oh5.l[7];
        String str3 = "";
        if (jzVar == null || (str = jzVar.f126836q) == null) {
            str = "";
        }
        lVarArr[0] = new oh5.l("finder_tab_context_id", str);
        if (jzVar != null && (str2 = jzVar.f126832o) != null) {
            str3 = str2;
        }
        lVarArr[1] = new oh5.l("finder_context_id", str3);
        lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(jzVar != null ? jzVar.f126830m : 0));
        lVarArr[3] = new oh5.l("author_finder_username", item.o());
        lVarArr[4] = new oh5.l("collection_id", ah0.v.t(item.m()));
        if (item.p()) {
            i18 = 1;
        } else if (item.q()) {
            i18 = 2;
        }
        lVarArr[5] = new oh5.l("paid_collection_type", Integer.valueOf(i18));
        boolean z17 = this.f99339e;
        lVarArr[6] = new oh5.l("paid_collection_position", Integer.valueOf(z17 ? 1 : 2));
        ((kq1.a) vVar).Xd(view, ph5.c1.j(lVarArr));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(holder.itemView, 40, 25496);
        if (z17) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Cd(holder.itemView, 160, new xr(this, jzVar, item));
        }
    }

    public /* synthetic */ yr(boolean z16, HashSet hashSet, int i16, kotlin.jvm.internal.i iVar) {
        this(z16, (i16 & 2) != 0 ? null : hashSet);
    }
}

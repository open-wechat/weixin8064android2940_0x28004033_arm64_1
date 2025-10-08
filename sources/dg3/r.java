package dg3;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.profile.ui.newbizinfo.auth.NewBizInfoAuthMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.Arrays;
import java.util.LinkedList;
import r53.i3;
import rg0.j1;
import wq4.t05;

/* loaded from: classes3.dex */
public final class r extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f211191d;

    /* renamed from: e, reason: collision with root package name */
    public final z f211192e;

    public r(LinkedList dataList, z scopeUIC) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        kotlin.jvm.internal.o.g(scopeUIC, "scopeUIC");
        this.f211191d = dataList;
        this.f211192e = scopeUIC;
    }

    public static final boolean v(r rVar, int i16) throws Resources.NotFoundException {
        int i17;
        int i18;
        rVar.getClass();
        o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
        z zVar = rVar.f211192e;
        d3 d3VarN = o3VarFa.n(((NewBizInfoAuthMainUI) ((oh5.n) zVar.f211206h).getValue()).L6(), true);
        if (d3VarN == null) {
            m2.s("NewBizInfoAuthScopeUIC", "showNotifiedMenu:: get %s contact return null", ((NewBizInfoAuthMainUI) ((oh5.n) zVar.f211206h).getValue()).L6());
        }
        boolean z16 = false;
        if ((d3VarN != null && d3VarN.u2()) && d3VarN.p2()) {
            z16 = true;
        }
        if (z16) {
            i17 = R.string.n9y;
            i18 = R.string.n98;
        } else {
            i17 = R.string.bbx;
            i18 = R.string.f46918bc1;
        }
        Object obj = rVar.f211191d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        i1 i1Var = new i1((Context) zVar.getContext(), 1, true);
        String string = zVar.getContext().getResources().getString(i17);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{((t05) obj).f410362e}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        i1Var.q(str, 17, is4.a.b(zVar.getContext(), 12));
        i1Var.f198461i = new p(i18);
        i1Var.f198469q = new q(rVar, i16);
        i1Var.u();
        return true;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f211191d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (holder instanceof m) {
            if (i16 == 0) {
                ((m) holder).f211183g.setVisibility(0);
            } else {
                ((m) holder).f211183g.setVisibility(8);
            }
            Object obj = this.f211191d.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            t05 t05Var = (t05) obj;
            z zVar = this.f211192e;
            int i17 = zVar.f211204f;
            if (i17 == 1) {
                ImageView imageView = ((m) holder).f211180d;
                imageView.setVisibility(0);
                String str = oj.C() ? t05Var.f410365h : t05Var.f410364g;
                int iB = is4.a.b(zVar.getContext(), 24);
                wu0.f fVar = new wu0.f();
                fVar.f417281b = true;
                fVar.f417280a = true;
                fVar.f417289j = iB;
                fVar.f417290k = iB;
                vu0.a.b().h(str, imageView, fVar.a());
                imageView.setOnClickListener(null);
            } else if (i17 == 2) {
                ImageView imageView2 = ((m) holder).f211180d;
                imageView2.setImageResource(R.raw.app_brand_star_delete);
                imageView2.setOnClickListener(new n(this, i16));
            }
            m mVar = (m) holder;
            mVar.f211181e.setText(t05Var.f410362e);
            int i18 = t05Var.f410363f;
            TextView textView = mVar.f211182f;
            if (i18 == 7) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            if (zVar.f211204f == 2) {
                holder.itemView.setOnLongClickListener(null);
            } else {
                holder.itemView.setOnLongClickListener(new o(this, i16));
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.a1s, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new m(this, viewInflate);
    }
}

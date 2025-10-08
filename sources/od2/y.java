package od2;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import qb2.be;
import wq4.j47;
import wq4.su1;

/* loaded from: classes3.dex */
public final class y extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final Context f318701d;

    /* renamed from: e */
    public final k72.m f318702e;

    /* renamed from: f */
    public final List f318703f;

    /* renamed from: g */
    public final List f318704g;

    /* renamed from: h */
    public final int f318705h;

    public y(Context context, k72.m controller, j47 j47Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f318701d = context;
        this.f318702e = controller;
        this.f318703f = new ArrayList();
        this.f318704g = new ArrayList();
        this.f318705h = context.getResources().getColor(R.color.su);
    }

    public static final String v(y yVar, String str) {
        yVar.getClass();
        StringBuilder sb6 = new StringBuilder(str);
        for (int iIndexOf = sb6.indexOf("<em>"); iIndexOf >= 0; iIndexOf = sb6.indexOf("<em>")) {
            sb6.delete(iIndexOf, iIndexOf + 4);
            int iIndexOf2 = sb6.indexOf("</em>");
            if (iIndexOf2 < 0) {
                break;
            }
            sb6.delete(iIndexOf2, iIndexOf2 + 5);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f318703f).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((u) ((ArrayList) this.f318703f).get(i16)).f318591a.ordinal();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        List list = this.f318703f;
        if (((u) ((ArrayList) list).get(i16)).f318591a != t.f318555d) {
            return;
        }
        v vVar = (v) holder;
        be beVar = ((u) ((ArrayList) list).get(i16)).f318592b;
        if (beVar == null) {
            return;
        }
        su1 su1Var = beVar.f334206a;
        String string = su1Var.getString(2);
        CharSequence string2 = vVar.itemView.getContext().getResources().getString(R.string.d4r, string, xi0.m.f423963a.b(su1Var.getInteger(12), ":"));
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String string3 = su1Var.getString(1);
        TextView textView = vVar.f318623d;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context, string3, textSize);
        if (!(string == null || string.length() == 0)) {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            float textSize2 = textView.getTextSize();
            ((w90.e) xVar2).getClass();
            string2 = com.tencent.mm.pluginsdk.ui.span.a0.j(context2, string2, textSize2);
        }
        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
        oe2.z3 z3Var = new oe2.z3(su1Var.getString(4), f40.f119622f);
        ij0.f fVar = new ij0.f();
        fVar.f270473g = R.drawable.co_;
        gj0.c cVarB = m1Var.b(z3Var, fVar.a());
        MMRoundCornerImageView mMRoundCornerImageView = vVar.f318625f;
        kotlin.jvm.internal.o.f(mMRoundCornerImageView, "<get-musicCover>(...)");
        ((gj0.b) cVarB).b(mMRoundCornerImageView, true);
        String string4 = spannableStringJ.toString();
        kotlin.jvm.internal.o.f(string4, "toString(...)");
        x(textView, string4);
        TextView textView2 = vVar.f318624e;
        kotlin.jvm.internal.o.f(textView2, "<get-musicDuration>(...)");
        x(textView2, string2.toString());
        WeImageView weImageView = vVar.f318626g;
        kotlin.jvm.internal.o.f(weImageView, "<get-musicFavTips>(...)");
        w(weImageView, beVar.f334208c == 51);
        weImageView.setOnClickListener(new x(this, vVar, beVar));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        t tVar = t.f318555d;
        Context context = this.f318701d;
        if (i16 == 0) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.amm, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new v(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.ami, parent, false);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new s(this, viewInflate2);
    }

    public final void w(WeImageView weImageView, boolean z16) {
        if (z16) {
            lq.v.a(weImageView, R.raw.icon_finder_live_music_search_selected, weImageView.getResources().getColor(R.color.Brand_100));
        } else {
            lq.v.a(weImageView, R.raw.icon_finder_live_music_search_not_selected, weImageView.getResources().getColor(R.color.FG_1));
        }
    }

    public final void x(TextView textView, String str) {
        if (!(str.length() > 0)) {
            textView.setVisibility(8);
            return;
        }
        List list = this.f318704g;
        ArrayList arrayList = (ArrayList) list;
        arrayList.clear();
        StringBuilder sb6 = new StringBuilder(str);
        w wVar = new w(0, 0, 3, null);
        for (int iIndexOf = sb6.indexOf("<em>"); iIndexOf >= 0; iIndexOf = sb6.indexOf("<em>")) {
            wVar.f318648a = iIndexOf;
            sb6.delete(iIndexOf, iIndexOf + 4);
            int iIndexOf2 = sb6.indexOf("</em>");
            if (iIndexOf2 < 0) {
                break;
            }
            wVar.f318649b = iIndexOf2;
            sb6.delete(iIndexOf2, iIndexOf2 + 5);
            arrayList.add(wVar);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        SpannableString spannableString = new SpannableString(string);
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            w wVar2 = (w) it.next();
            int i16 = wVar2.f318648a;
            int i17 = wVar2.f318649b;
            if (i16 < i17) {
                spannableString.setSpan(new ForegroundColorSpan(this.f318705h), i16, i17, 33);
            }
        }
        textView.setText(spannableString);
        textView.setVisibility(0);
    }

    public final void y(List suggests, boolean z16) {
        int iNextIndex;
        kotlin.jvm.internal.o.g(suggests, "suggests");
        List list = this.f318703f;
        ArrayList arrayList = (ArrayList) list;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            } else {
                if (((u) listIterator.previous()).f318591a == t.f318556e) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
        }
        ((ArrayList) list).clear();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(suggests, 10));
        Iterator it = suggests.iterator();
        while (it.hasNext()) {
            arrayList2.add(new u(t.f318555d, (be) it.next()));
        }
        ((ArrayList) list).addAll(arrayList2);
        if ((!suggests.isEmpty()) && z16) {
            ((ArrayList) list).add(new u(t.f318556e, null));
        } else if (iNextIndex != -1) {
            notifyItemRemoved(iNextIndex);
        }
    }
}

package od2;

import android.content.Context;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import wq4.wl2;

/* loaded from: classes3.dex */
public final class b5 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final ArrayList f318014d = new ArrayList();

    /* renamed from: e */
    public HashMap f318015e = new HashMap();

    /* renamed from: f */
    public final HashMap f318016f = new HashMap();

    /* renamed from: g */
    public final ArrayList f318017g = new ArrayList();

    /* renamed from: h */
    public di5.p f318018h;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318014d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        SpannableString spannableStringN;
        Object next;
        oh5.f0 f0Var;
        y4 holder = (y4) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f318014d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        wl2 wl2Var = (wl2) obj;
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarA = p1Var.a();
        FinderContact finderContact = (FinderContact) wl2Var.getCustom(0);
        oe2.w wVar = new oe2.w(finderContact != null ? finderContact.getHeadUrl() : null, null, 2, null);
        ImageView imageView = holder.f318717f;
        kotlin.jvm.internal.o.f(imageView, "<get-avatar>(...)");
        dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
        TextView textView = holder.f318718g;
        String string = wl2Var.getString(1);
        if (string == null || string.length() == 0) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            FinderContact finderContact2 = (FinderContact) wl2Var.getCustom(0);
            String nickname = finderContact2 != null ? finderContact2.getNickname() : null;
            float textSize = holder.f318718g.getTextSize();
            ((w90.e) xVar).getClass();
            spannableStringN = com.tencent.mm.pluginsdk.ui.span.a0.n(context, nickname, textSize);
        } else {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            com.tencent.mm.plugin.finder.search.k4 k4Var = com.tencent.mm.plugin.finder.search.k4.f118307a;
            String string2 = wl2Var.getString(1);
            if (string2 == null) {
                string2 = "";
            }
            Spanned spannedC = k4Var.c(string2, "");
            float textSize2 = holder.f318718g.getTextSize();
            ((w90.e) xVar2).getClass();
            spannableStringN = com.tencent.mm.pluginsdk.ui.span.a0.n(context2, spannedC, textSize2);
        }
        textView.setText(spannableStringN);
        FinderContact finderContact3 = (FinderContact) wl2Var.getCustom(0);
        String signature = finderContact3 != null ? finderContact3.getSignature() : null;
        if (signature == null || signature.length() == 0) {
            holder.f318723o.setVisibility(8);
        } else {
            holder.f318723o.setVisibility(0);
            TextView textView2 = holder.f318723o;
            x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
            Context context3 = holder.f318723o.getContext();
            FinderContact finderContact4 = (FinderContact) wl2Var.getCustom(0);
            String signature2 = finderContact4 != null ? finderContact4.getSignature() : null;
            float textSize3 = holder.f318723o.getTextSize();
            ((w90.e) xVar3).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context3, signature2, textSize3));
        }
        holder.f318715d.setVisibility(0);
        holder.f318722n.setVisibility(8);
        holder.f318716e.setVisibility(8);
        FinderContact finderContact5 = (FinderContact) wl2Var.getCustom(0);
        String username = finderContact5 != null ? finderContact5.getUsername() : null;
        ArrayList arrayList = this.f318017g;
        synchronized (arrayList) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422721c, username)) {
                        break;
                    }
                }
            }
        }
        if (next != null) {
            TextView textView3 = holder.f318721m;
            textView3.setText(textView3.getContext().getResources().getString(R.string.dmu));
        } else {
            HashMap map = this.f318015e;
            FinderContact finderContact6 = (FinderContact) wl2Var.getCustom(0);
            if (map.get(finderContact6 != null ? finderContact6.getUsername() : null) != null) {
                holder.f318716e.setVisibility(0);
                holder.f318715d.setVisibility(8);
            } else {
                HashMap map2 = this.f318016f;
                FinderContact finderContact7 = (FinderContact) wl2Var.getCustom(0);
                xd2.p pVar = (xd2.p) map2.get(finderContact7 != null ? finderContact7.getUsername() : null);
                if (pVar != null) {
                    if (pVar.l()) {
                        holder.f318721m.setText(holder.itemView.getContext().getString(R.string.dmw));
                    } else if (pVar.n()) {
                        holder.f318722n.setVisibility(0);
                        holder.f318715d.setVisibility(8);
                    } else {
                        holder.f318721m.setText(holder.itemView.getContext().getString(R.string.dmv));
                    }
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    holder.f318721m.setText(holder.itemView.getContext().getString(R.string.dmv));
                }
            }
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.g1 g1Var = b32.g1.f11555a;
        ImageView imageView2 = holder.f318719h;
        kotlin.jvm.internal.o.f(imageView2, "<get-typeIcon>(...)");
        FinderContact finderContact8 = (FinderContact) wl2Var.getCustom(0);
        g1Var.b(imageView2, finderContact8 != null ? finderContact8.getAuthInfo() : null, 0);
        holder.f318720i.setOnClickListener(new z4(this, i16));
        holder.f318716e.setOnClickListener(new a5(this, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.ata, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new y4(viewInflate);
    }

    public final void v(List data) {
        Object obj;
        kotlin.jvm.internal.o.g(data, "data");
        this.f318014d.clear();
        ArrayList arrayList = this.f318014d;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : data) {
            wl2 wl2Var = (wl2) obj2;
            ArrayList arrayList3 = this.f318017g;
            synchronized (arrayList3) {
                Iterator it = arrayList3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String str = ((xd2.p) next).f422721c;
                    FinderContact finderContact = (FinderContact) wl2Var.getCustom(0);
                    if (kotlin.jvm.internal.o.b(str, finderContact != null ? finderContact.getUsername() : null)) {
                        obj = next;
                        break;
                    }
                }
            }
            if (obj == null) {
                arrayList2.add(obj2);
            }
        }
        arrayList.addAll(arrayList2);
    }

    public final void w(List localRecommApplyMicList) {
        kotlin.jvm.internal.o.g(localRecommApplyMicList, "localRecommApplyMicList");
        HashMap map = this.f318016f;
        map.clear();
        Iterator it = localRecommApplyMicList.iterator();
        while (it.hasNext()) {
            xd2.p pVar = (xd2.p) it.next();
            String str = pVar.f422721c;
            if (str != null) {
                map.put(str, pVar);
            }
        }
    }
}

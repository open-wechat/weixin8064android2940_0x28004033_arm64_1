package od2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.kr1;

/* loaded from: classes3.dex */
public final class p2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public di5.l f318454d;

    /* renamed from: e, reason: collision with root package name */
    public di5.a f318455e;

    /* renamed from: f, reason: collision with root package name */
    public di5.a f318456f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f318457g = new ArrayList();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318457g.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        j2 holder = (j2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        Object obj = this.f318457g.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        h0Var.f292782d = obj;
        int integer = ((kr1) obj).getInteger(3);
        boolean z16 = true;
        ImageView imageView = holder.f318287d;
        TextView textView = holder.f318288e;
        if (integer != 0) {
            if (integer == 1) {
                textView.setVisibility(4);
                imageView.setImageResource(R.drawable.f37760g8);
                holder.itemView.setOnClickListener(new n2(this));
                return;
            } else {
                if (integer != 2) {
                    return;
                }
                textView.setVisibility(4);
                imageView.setImageResource(R.drawable.f37761g9);
                holder.itemView.setOnClickListener(new o2(this));
                return;
            }
        }
        textView.setVisibility(0);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String string = ((kr1) h0Var.f292782d).getString(1);
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string, textSize));
        String string2 = ((kr1) h0Var.f292782d).getString(4);
        if (string2 != null && string2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            imageView.setImageResource(R.drawable.bhm);
        } else {
            oe2.p1 p1Var = oe2.p1.f319052a;
            gj0.c cVarB = p1Var.l().b(new oe2.w(((kr1) h0Var.f292782d).getString(4), null, 2, null), p1Var.h(oe2.o1.f319033o));
            l2 l2Var = new l2(h0Var, holder);
            cVarB.getClass();
            cVarB.f247285d = l2Var;
            cVarB.f();
        }
        holder.itemView.setOnClickListener(new m2(this, h0Var));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.apd, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new j2(this, viewInflate);
    }

    public final List v() {
        ArrayList arrayList = this.f318457g;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((kr1) next).getInteger(2) != 0) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            String string = ((kr1) it5.next()).getString(0);
            if (string == null) {
                string = "";
            }
            arrayList3.add(string);
        }
        return arrayList3;
    }

    public final void w(LinkedList linkedList) {
        Object next;
        ArrayList arrayList = this.f318457g;
        if (linkedList != null) {
            arrayList.clear();
            arrayList.addAll(linkedList);
        }
        Object obj = null;
        if (arrayList.size() < 5) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((kr1) next).getInteger(3) == 1) {
                        break;
                    }
                }
            }
            if (next == null) {
                kr1 kr1Var = new kr1();
                kr1Var.set(3, 1);
                arrayList.add(kr1Var);
            }
        }
        if (arrayList.size() > 1) {
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                if (((kr1) next2).getInteger(3) == 2) {
                    obj = next2;
                    break;
                }
            }
            if (obj == null) {
                kr1 kr1Var2 = new kr1();
                kr1Var2.set(3, 2);
                arrayList.add(kr1Var2);
            }
        }
        notifyDataSetChanged();
    }
}

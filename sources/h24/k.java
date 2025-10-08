package h24;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.storage.w6;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.LinkedList;
import rg0.j1;
import v14.v;
import v14.w;
import wq4.l26;
import wq4.x16;

/* loaded from: classes4.dex */
public final class k extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f258558d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public di5.l f258559e;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f258558d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        i holder = (i) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        k kVar = holder.f258556g;
        Object obj = kVar.f258558d.get(i16);
        ImageView imageView = holder.f258553d;
        imageView.setTag(obj);
        ArrayList arrayList = kVar.f258558d;
        l26 l26VarG0 = ((e24.h) arrayList.get(i16)).f218047p.G0();
        LinkedList linkedList = l26VarG0.f403696h.f406187e;
        if (!linkedList.isEmpty()) {
            v vVar = w.f377876t;
            fj0.d dVarM = vVar.m();
            Object obj2 = linkedList.get(0);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            y14.e eVar = new y14.e((x16) obj2, l26VarG0.f403693e, w6.f183869o);
            y14.a[] aVarArr = y14.a.f428739d;
            j1.b().c();
            if (vVar.c().f377887o == null) {
                vVar.c().f377887o = new y14.f();
            }
            y14.f fVar = vVar.c().f377887o;
            kotlin.jvm.internal.o.d(fVar);
            dVarM.c(eVar, imageView, fVar.f428747b);
        }
        int i17 = ((e24.h) arrayList.get(i16)).field_count;
        TextView textView = holder.f258555f;
        ImageView imageView2 = holder.f258554e;
        if (i17 <= 1) {
            imageView2.setVisibility(8);
            textView.setVisibility(8);
        } else {
            imageView2.setImageDrawable(gk.e(imageView2.getContext(), R.raw.icons_filled_photo_wall, Color.parseColor("#FFFFFF")));
            imageView2.setVisibility(8);
            textView.setText(String.valueOf(((e24.h) arrayList.get(i16)).field_count));
            textView.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f45538cw4, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        i iVar = new i(this, viewInflate);
        iVar.f258553d.setOnClickListener(new j(this));
        return iVar;
    }
}

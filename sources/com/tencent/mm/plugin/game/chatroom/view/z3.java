package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.Panel;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class z3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f130967d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f130968e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PanelGridView f130969f;

    public z3(PanelGridView panelGridView, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f130969f = panelGridView;
        this.f130968e = new ArrayList();
        this.f130967d = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f130968e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        c4 holder = (c4) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        ArrayList arrayList = this.f130968e;
        if (i16 >= arrayList.size()) {
            return;
        }
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        Panel panel = (Panel) obj;
        holder.f130653d = panel;
        aw2.y.a().e(holder.f130654e, panel.icon, null, null);
        holder.f130655f.setText(panel.desc);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f130967d).inflate(R.layout.f45192bf1, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new c4(this.f130969f, viewInflate);
    }
}

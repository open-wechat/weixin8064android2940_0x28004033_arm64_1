package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class d1 {

    /* renamed from: a */
    public com.tencent.mm.ui.widget.dialog.o3 f174018a;

    /* renamed from: b */
    public final Context f174019b;

    /* renamed from: c */
    public c1 f174020c;

    /* renamed from: d */
    public RecyclerView f174021d;

    /* renamed from: e */
    public View f174022e;

    /* renamed from: f */
    public final LinkedList f174023f;

    /* renamed from: g */
    public final LinkedList f174024g;

    /* renamed from: h */
    public final androidx.lifecycle.j0 f174025h = new androidx.lifecycle.j0();

    /* renamed from: i */
    public int f174026i = 0;

    public d1(Context context, LinkedList linkedList, LinkedList linkedList2) {
        this.f174019b = context;
        this.f174018a = new com.tencent.mm.ui.widget.dialog.o3(context, 0, 3);
        this.f174023f = linkedList;
        this.f174024g = linkedList2;
        a(context);
    }

    public final void a(Context context) {
        Context context2 = this.f174019b;
        this.f174021d = new RecyclerView(context2, null);
        this.f174021d.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f174021d.setLayoutManager(new LinearLayoutManager(context2));
        this.f174021d.setPadding(0, 0, 0, is4.a.b(context2, 98));
        c1 c1Var = new c1(this);
        this.f174020c = c1Var;
        this.f174021d.setAdapter(c1Var);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f174018a;
        if (o3Var != null) {
            o3Var.j(this.f174021d);
        }
    }
}

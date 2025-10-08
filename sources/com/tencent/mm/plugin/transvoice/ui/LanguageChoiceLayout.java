package com.tencent.mm.plugin.transvoice.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.zero.a;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.ui.nk;
import eo4.e;
import ia4.f;
import ia4.g;
import ia4.h;
import ia4.k;
import ia4.l;
import ja4.b;
import ja4.d;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes7.dex */
public class LanguageChoiceLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public Button f165429d;

    /* renamed from: e, reason: collision with root package name */
    public Button f165430e;

    /* renamed from: f, reason: collision with root package name */
    public View f165431f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f165432g;

    /* renamed from: h, reason: collision with root package name */
    public RecyclerView f165433h;

    /* renamed from: i, reason: collision with root package name */
    public d f165434i;

    /* renamed from: m, reason: collision with root package name */
    public l f165435m;

    public LanguageChoiceLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f165429d = null;
        this.f165430e = null;
        this.f165431f = null;
        this.f165432g = null;
        this.f165433h = null;
        this.f165434i = null;
        this.f165435m = null;
        b();
    }

    public void a() {
        this.f165432g.animate().translationY(nk.b(getContext()).y).setDuration(200L).setListener(new k(this)).start();
    }

    public final void b() {
        View.inflate(getContext(), R.layout.c7w, this);
        this.f165432g = (ViewGroup) findViewById(R.id.k_u);
        this.f165429d = (Button) findViewById(R.id.k_t);
        this.f165430e = (Button) findViewById(R.id.k_x);
        this.f165431f = findViewById(R.id.k_s);
        this.f165433h = (RecyclerView) findViewById(R.id.k_w);
        this.f165434i = new d();
        this.f165433h.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f165433h.setAdapter(this.f165434i);
        ArrayList arrayList = new ArrayList();
        int iB = ((a) ((e) j1.s(e.class))).b().b("VoiceInputLanguageSupportType", 1);
        if (k2.j()) {
            arrayList.add(new b(getContext().getString(R.string.g_2), 1));
            if ((iB & 2) != 0) {
                arrayList.add(new b(getContext().getString(R.string.g_0), 2));
            }
            if ((iB & 4) != 0) {
                arrayList.add(new b(getContext().getString(R.string.g_1), 4));
            }
            if ((iB & 8) != 0) {
                arrayList.add(new b(getContext().getString(R.string.g_3), 8));
            }
        } else if (k2.d().equals("en")) {
            arrayList.add(new b(getContext().getString(R.string.g_1), 4));
            arrayList.add(new b(getContext().getString(R.string.g_2), 1));
            if ((iB & 2) != 0) {
                arrayList.add(new b(getContext().getString(R.string.g_0), 2));
            }
        }
        ArrayList arrayList2 = (ArrayList) this.f165434i.f279004d;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        this.f165434i.notifyDataSetChanged();
        this.f165432g.setTranslationY(nk.b(getContext()).y);
        this.f165431f.setOnClickListener(new f(this));
        this.f165429d.setOnClickListener(new g(this));
        this.f165430e.setOnClickListener(new h(this));
    }

    public void setSelectLanguageListener(l lVar) {
        this.f165435m = lVar;
    }

    public void setSelectedLang(int i16) {
        d dVar = this.f165434i;
        if (dVar != null) {
            dVar.f279005e = i16;
            dVar.notifyDataSetChanged();
        }
    }

    public LanguageChoiceLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f165429d = null;
        this.f165430e = null;
        this.f165431f = null;
        this.f165432g = null;
        this.f165433h = null;
        this.f165434i = null;
        this.f165435m = null;
        b();
    }
}

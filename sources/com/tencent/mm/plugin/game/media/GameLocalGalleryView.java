package com.tencent.mm.plugin.game.media;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.game.report.l;
import com.tencent.mm.plugin.game.widget.GameGridLayoutManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x3;
import ft2.l1;
import ft2.p0;
import ft2.w1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import rv2.a1;
import rv2.b1;
import rv2.e1;
import rv2.f1;
import rv2.i1;
import rv2.x0;
import rv2.y0;
import rv2.z0;
import vd0.a;
import x10.y;
import y10.k0;

/* loaded from: classes6.dex */
public class GameLocalGalleryView extends FrameLayout implements l1 {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f131615q = 0;

    /* renamed from: d, reason: collision with root package name */
    public RecyclerView f131616d;

    /* renamed from: e, reason: collision with root package name */
    public i1 f131617e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f131618f;

    /* renamed from: g, reason: collision with root package name */
    public Button f131619g;

    /* renamed from: h, reason: collision with root package name */
    public int f131620h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f131621i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f131622m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f131623n;

    /* renamed from: o, reason: collision with root package name */
    public int f131624o;

    /* renamed from: p, reason: collision with root package name */
    public long f131625p;

    public GameLocalGalleryView(Context context) {
        super(context);
        this.f131622m = false;
        this.f131623n = false;
        this.f131624o = 0;
        this.f131625p = 0L;
        b();
    }

    public void a() {
        i1 i1Var = this.f131617e;
        ArrayList arrayList = i1Var.f349836e;
        arrayList.clear();
        b1 b1Var = i1Var.f349840i;
        if (b1Var != null) {
            ((z0) b1Var).a(arrayList.size());
        }
        i1Var.f349842n.postDelayed(new f1(i1Var), 500L);
    }

    public final void b() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.bhg, (ViewGroup) this, false);
        this.f131616d = (RecyclerView) viewInflate.findViewById(R.id.gn6);
        this.f131616d.setLayoutManager(new GameGridLayoutManager(getContext(), 4));
        this.f131616d.N(new a1(this));
        i1 i1Var = new i1(this, getContext());
        this.f131617e = i1Var;
        this.f131616d.setAdapter(i1Var);
        TextView textView = (TextView) viewInflate.findViewById(R.id.gn_);
        this.f131618f = textView;
        textView.setOnClickListener(new x0(this));
        Button button = (Button) viewInflate.findViewById(R.id.gn8);
        this.f131619g = button;
        button.setOnClickListener(new y0(this));
        this.f131617e.f349840i = new z0(this);
        addView(viewInflate, -1, -1);
    }

    public final void c(int i16, int i17, Map map) {
        if (map == null) {
            map = new HashMap();
        }
        l.c(a3.f181960a, 87, 8767, i16, i17, this.f131624o, a.a(7, map));
    }

    @Override // ft2.l1
    public void p5(LinkedList linkedList, long j16, boolean z16) {
        if (this.f131625p == j16) {
            ArrayList arrayList = new ArrayList();
            if (linkedList != null) {
                arrayList.addAll(linkedList);
            }
            i1 i1Var = this.f131617e;
            if (i1Var != null) {
                i1Var.getClass();
                x3.h(new e1(i1Var, arrayList));
            }
        }
    }

    public void setQueryType(int i16) {
        this.f131617e.f349838g = i16;
        ((y) ((k0) n0.c(k0.class))).getClass();
        p0.j().g(i16);
        ((y) ((k0) n0.c(k0.class))).getClass();
        p0.j().f233543f = 15;
        ((y) ((k0) n0.c(k0.class))).getClass();
        p0.j().b(this);
        this.f131625p = System.currentTimeMillis();
        ((y) ((k0) n0.c(k0.class))).getClass();
        w1 w1VarJ = p0.j();
        w1VarJ.e("", w1VarJ.f233544g, this.f131625p);
    }

    public void setSelectLimitCount(int i16) {
        this.f131617e.f349839h = i16;
        this.f131620h = i16;
    }

    public GameLocalGalleryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f131622m = false;
        this.f131623n = false;
        this.f131624o = 0;
        this.f131625p = 0L;
        b();
    }

    public GameLocalGalleryView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f131622m = false;
        this.f131623n = false;
        this.f131624o = 0;
        this.f131625p = 0L;
        b();
    }
}

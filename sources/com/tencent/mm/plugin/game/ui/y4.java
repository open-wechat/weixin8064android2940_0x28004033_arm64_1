package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.widget.TextProgressBar;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public abstract class y4 extends d {

    /* renamed from: m, reason: collision with root package name */
    public int f133424m;

    /* renamed from: n, reason: collision with root package name */
    public final Context f133425n;

    /* renamed from: o, reason: collision with root package name */
    public final int f133426o;

    /* renamed from: p, reason: collision with root package name */
    public int f133427p;

    /* renamed from: q, reason: collision with root package name */
    public final ConcurrentHashMap f133428q;

    /* renamed from: r, reason: collision with root package name */
    public SparseArray f133429r;

    /* renamed from: s, reason: collision with root package name */
    public final s f133430s;

    /* renamed from: t, reason: collision with root package name */
    public w4 f133431t;

    /* renamed from: u, reason: collision with root package name */
    public final com.tencent.mm.plugin.game.model.z f133432u;

    /* renamed from: v, reason: collision with root package name */
    public final View.OnClickListener f133433v;

    public y4(Context context) {
        super(context);
        this.f133426o = 14;
        this.f133427p = 0;
        t4 t4Var = new t4(this);
        this.f133432u = t4Var;
        this.f133433v = new u4(this);
        v4 v4Var = new v4(this);
        this.f133425n = context;
        this.f133428q = new ConcurrentHashMap();
        Set set = com.tencent.mm.plugin.game.model.b0.f131795b;
        synchronized (set) {
            set.add(t4Var);
        }
        this.f133429r = new SparseArray();
        s sVar = new s(context);
        this.f133430s = sVar;
        sVar.f133291f = v4Var;
    }

    public static void d(y4 y4Var, LinkedList linkedList) {
        y4Var.getClass();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.game.model.b bVar = (com.tencent.mm.plugin.game.model.b) it.next();
            ConcurrentHashMap concurrentHashMap = y4Var.f133428q;
            if (!concurrentHashMap.containsKey(bVar.field_appId) && bVar.f131772a2 != 1) {
                com.tencent.mm.plugin.game.model.c0 c0Var = (com.tencent.mm.plugin.game.model.c0) concurrentHashMap.get(bVar.field_appId);
                if (c0Var == null) {
                    c0Var = new com.tencent.mm.plugin.game.model.c0(bVar);
                    concurrentHashMap.put(bVar.field_appId, c0Var);
                }
                c0Var.a(y4Var.f133425n);
                c0Var.b();
            }
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return ((com.tencent.mm.plugin.game.model.b) getItem(i16)).f131772a2;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        x4 x4Var;
        Bitmap bitmapGa;
        com.tencent.mm.plugin.game.model.b bVar = (com.tencent.mm.plugin.game.model.b) getItem(i16);
        if (view == null) {
            int i17 = bVar.f131772a2;
            view = View.inflate(this.f133425n, i17 != 0 ? i17 != 1 ? 0 : R.layout.bdq : this.f133424m, null);
            x4Var = new x4();
            x4Var.f133395a = (TextView) view.findViewById(R.id.gnz);
            x4Var.f133396b = (ImageView) view.findViewById(R.id.glm);
            x4Var.f133397c = (TextView) view.findViewById(R.id.gnr);
            x4Var.f133398d = (TextView) view.findViewById(R.id.k9i);
            x4Var.f133399e = (TextView) view.findViewById(R.id.glt);
            x4Var.f133400f = (TextView) view.findViewById(R.id.gjd);
            x4Var.f133401g = (Button) view.findViewById(R.id.gkz);
            x4Var.f133402h = (TextProgressBar) view.findViewById(R.id.f41604gl1);
            x4Var.f133405k = (LinearLayout) view.findViewById(R.id.gin);
            x4Var.f133403i = (GameListSocialView) view.findViewById(R.id.gov);
            x4Var.f133404j = (ViewGroup) view.findViewById(R.id.cpm);
            view.setTag(x4Var);
        } else {
            x4Var = (x4) view.getTag();
        }
        int i18 = bVar.f131772a2;
        if (i18 == 0) {
            d4 d4Var = (d4) this;
            Context context = d4Var.f133425n;
            x4Var.f133395a.setText(bVar.f131781j2 + "");
            x4Var.f133395a.setVisibility(8);
            String str = bVar.field_appId;
            if (x8.K0(str)) {
                bitmapGa = null;
            } else if (!((on0.f) d4Var.f132914f).k(str) || (bitmapGa = (Bitmap) ((mn0.h) d4Var.f132914f).get(str)) == null || bitmapGa.isRecycled()) {
                bitmapGa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ga(str, 1, is4.a.g(d4Var.f132912d));
                if (bitmapGa != null && !bitmapGa.isRecycled()) {
                    ((mn0.h) d4Var.f132914f).j(str, bitmapGa);
                }
            }
            if (bitmapGa == null || bitmapGa.isRecycled()) {
                x4Var.f133396b.setImageResource(R.drawable.bij);
            } else {
                x4Var.f133396b.setImageBitmap(bitmapGa);
            }
            x4Var.f133397c.setText(bVar.field_appName);
            if (x8.K0(bVar.f131773b2)) {
                x4Var.f133399e.setVisibility(8);
            } else {
                x4Var.f133399e.setVisibility(0);
                x4Var.f133399e.setText(bVar.f131773b2);
            }
            if (x8.K0(bVar.f131774c2)) {
                x4Var.f133400f.setVisibility(8);
            } else {
                x4Var.f133400f.setVisibility(0);
                x4Var.f133400f.setText(bVar.f131774c2);
            }
            if (x8.L0(bVar.f131784m2)) {
                String str2 = bVar.f131786o2;
                if (x8.K0(str2)) {
                    x4Var.f133398d.setVisibility(8);
                } else {
                    x4Var.f133398d.setVisibility(0);
                    x4Var.f133398d.setText(str2);
                    try {
                        x4Var.f133398d.setBackgroundDrawable(com.tencent.mm.plugin.game.model.f.f(context, Color.parseColor(bVar.f131787p2), is4.a.b(context, 10)));
                    } catch (IllegalArgumentException e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameLibraryListAdapter", e16.getMessage(), null);
                        x4Var.f133398d.setVisibility(8);
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameLibraryListAdapter", e17.getMessage(), null);
                        x4Var.f133398d.setVisibility(8);
                    }
                }
            } else {
                x4Var.f133398d.setVisibility(0);
                x4Var.f133398d.setText((CharSequence) bVar.f131784m2.get(0));
            }
            x4Var.f133402h.setTextSize(d4Var.f133426o);
            Button button = x4Var.f133401g;
            View.OnClickListener onClickListener = d4Var.f133433v;
            button.setOnClickListener(onClickListener);
            x4Var.f133402h.setOnClickListener(onClickListener);
            x4Var.f133401g.setTag(bVar);
            x4Var.f133402h.setTag(bVar);
            d4Var.f133430s.b(x4Var.f133402h, x4Var.f133401g, bVar, (com.tencent.mm.plugin.game.model.c0) d4Var.f133428q.get(bVar.field_appId));
            x4Var.f133403i.setData(bVar.f131783l2);
            x4Var.f133404j.removeAllViews();
            View view2 = (View) d4Var.f133429r.get(i16);
            if (view2 != null) {
                if (view2.getParent() instanceof ViewGroup) {
                    ((ViewGroup) view2.getParent()).removeAllViews();
                }
                x4Var.f133404j.addView(view2);
            }
        } else if (i18 == 1) {
            d4 d4Var2 = (d4) this;
            x4Var.f133405k.removeAllViews();
            if (!x8.K0(bVar.f131776e2)) {
                Context context2 = d4Var2.f133425n;
                View viewInflate = View.inflate(context2, R.layout.bgd, null);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.gll);
                vu0.a aVarB = vu0.a.b();
                String str3 = bVar.f131776e2;
                wu0.f fVar = new wu0.f();
                fVar.f417282c = true;
                aVarB.h(str3, imageView, fVar.a());
                x4Var.f133405k.addView(viewInflate, new ViewGroup.LayoutParams(-1, is4.a.b(context2, 100)));
            }
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    public void h() {
        LinkedList linkedList = this.f132913e;
        if (linkedList != null) {
            linkedList.clear();
        }
        rj.j jVar = this.f132914f;
        if (jVar != null) {
            ((on0.f) jVar).e(new a(this));
        }
        this.f132914f = null;
        ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).getClass();
        qd3.p.sa().remove(this.f132916h);
        com.tencent.mm.plugin.game.model.z zVar = this.f133432u;
        Set set = com.tencent.mm.plugin.game.model.b0.f131795b;
        synchronized (set) {
            set.remove(zVar);
            set.size();
        }
    }

    public void j(View view, int i16) {
        x4 x4Var = (x4) view.getTag();
        com.tencent.mm.plugin.game.model.b bVar = (com.tencent.mm.plugin.game.model.b) this.f132913e.get(i16);
        if (x4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameListAdapter", "holder should not be null, %d", Integer.valueOf(i16));
            return;
        }
        this.f133430s.b(x4Var.f133402h, x4Var.f133401g, bVar, (com.tencent.mm.plugin.game.model.c0) this.f133428q.get(bVar.field_appId));
    }
}

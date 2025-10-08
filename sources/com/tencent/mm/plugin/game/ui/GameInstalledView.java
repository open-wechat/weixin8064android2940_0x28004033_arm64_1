package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public class GameInstalledView extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: t, reason: collision with root package name */
    public static Map f132447t = new HashMap();

    /* renamed from: u, reason: collision with root package name */
    public static int f132448u = 6;

    /* renamed from: v, reason: collision with root package name */
    public static int f132449v = 7;

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f132450d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f132451e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f132452f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f132453g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f132454h;

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f132455i;

    /* renamed from: m, reason: collision with root package name */
    public final DisplayMetrics f132456m;

    /* renamed from: n, reason: collision with root package name */
    public int f132457n;

    /* renamed from: o, reason: collision with root package name */
    public int f132458o;

    /* renamed from: p, reason: collision with root package name */
    public final int f132459p;

    /* renamed from: q, reason: collision with root package name */
    public LinkedList f132460q;

    /* renamed from: r, reason: collision with root package name */
    public final LinearLayout.LayoutParams f132461r;

    /* renamed from: s, reason: collision with root package name */
    public final com.tencent.mm.plugin.game.model.z f132462s;

    public GameInstalledView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f132455i = new LinkedList();
        this.f132456m = new DisplayMetrics();
        this.f132457n = 4;
        this.f132458o = 0;
        this.f132459p = 1;
        this.f132461r = new LinearLayout.LayoutParams(-1, -2);
        this.f132462s = new z3(this);
        this.f132454h = context;
    }

    public final void a(com.tencent.mm.pluginsdk.model.app.m mVar) {
        String str = mVar.f250658J;
        String str2 = mVar.P;
        String str3 = mVar.field_appId;
        com.tencent.mm.plugin.game.model.b0 b0Var = com.tencent.mm.plugin.game.model.b0.f131794a;
        if (!x8.K0(str)) {
            com.tencent.mm.plugin.game.model.b0.f131796c.put(str, new com.tencent.mm.plugin.game.model.a0(str2, 1002, str3, "", ""));
        }
        com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
        t0Var.f91787a = mVar.f250658J;
        t0Var.f91790d = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ya(this.f132454h, mVar);
        t0Var.f91793g = mVar.field_appId;
        t0Var.f91791e = mVar.P;
        t0Var.f91795i = true;
        t0Var.f91792f = 1;
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.r0.i().b(t0Var);
    }

    public void b(boolean z16) {
        if (x8.L0(this.f132460q)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        Context context = this.f132454h;
        if (z16) {
            this.f132455i = com.tencent.mm.plugin.game.model.f.h(context);
            if (!x8.L0(this.f132460q) && !x8.L0(this.f132455i)) {
                Iterator it = this.f132460q.iterator();
                while (it.hasNext()) {
                    com.tencent.mm.plugin.game.model.b bVar = (com.tencent.mm.plugin.game.model.b) it.next();
                    if (this.f132455i.contains(bVar)) {
                        this.f132455i.remove(bVar);
                        this.f132455i.addFirst(bVar);
                    }
                }
            }
        } else {
            LinkedList linkedList = new LinkedList();
            linkedList.addAll(this.f132455i);
            LinkedList linkedList2 = new LinkedList();
            linkedList2.addAll(com.tencent.mm.plugin.game.model.f.h(context));
            LinkedList linkedList3 = new LinkedList();
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                com.tencent.mm.pluginsdk.model.app.m mVar = (com.tencent.mm.pluginsdk.model.app.m) it5.next();
                if (!linkedList2.contains(mVar) && !linkedList3.contains(mVar)) {
                    linkedList3.add(mVar);
                }
            }
            Iterator it6 = linkedList.iterator();
            while (it6.hasNext()) {
                com.tencent.mm.pluginsdk.model.app.m mVar2 = (com.tencent.mm.pluginsdk.model.app.m) it6.next();
                if (linkedList2.contains(mVar2)) {
                    linkedList2.remove(mVar2);
                } else {
                    ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                    if (!com.tencent.mm.pluginsdk.model.app.w.p(context, mVar2)) {
                        linkedList3.add(mVar2);
                    }
                }
            }
            if (linkedList2.size() > 0) {
                Iterator it7 = linkedList2.iterator();
                while (it7.hasNext()) {
                    com.tencent.mm.pluginsdk.model.app.m mVar3 = (com.tencent.mm.pluginsdk.model.app.m) it7.next();
                    if (!linkedList.contains(mVar3)) {
                        linkedList.addFirst(mVar3);
                    }
                }
            }
            if (linkedList3.size() > 0) {
                linkedList.removeAll(linkedList3);
            }
            LinkedList linkedList4 = new LinkedList();
            Iterator it8 = linkedList.iterator();
            while (it8.hasNext()) {
                com.tencent.mm.pluginsdk.model.app.m mVar4 = (com.tencent.mm.pluginsdk.model.app.m) it8.next();
                ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                String str = mVar4.field_appId;
                ((cs.c) i0Var).getClass();
                linkedList4.add(com.tencent.mm.pluginsdk.model.app.w.g(str));
            }
            this.f132455i = linkedList4;
        }
        if (x8.L0(this.f132455i)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.f132450d.removeAllViews();
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        if (this.f132455i.size() >= this.f132457n - 1) {
            f132449v = 7;
            f132448u = 6;
            int iD = com.tencent.mm.sdk.platformtools.j.d(context, 96);
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = this.f132456m;
            defaultDisplay.getMetrics(displayMetrics);
            int i16 = displayMetrics.widthPixels;
            int i17 = (int) ((i16 * 160) / displayMetrics.densityDpi);
            int i18 = ((i16 - 1) / iD) + 1;
            this.f132457n = i18;
            if (i18 == 3) {
                f132449v = 3;
            }
            int i19 = f132448u;
            int i26 = (i19 << 1) + 84;
            int i27 = i19 + 6 + f132449v;
            int i28 = (i17 - 16) % i26;
            if (i28 < i27) {
                f132448u = i19 - 2;
                com.tencent.mm.sdk.platformtools.j.d(context, (r1 << 1) + 84);
            } else if (i28 > i26 - i27) {
                f132448u = i19 + ((i28 - (i26 >> 1)) / i18);
                com.tencent.mm.sdk.platformtools.j.d(context, (r1 << 1) + 84);
            }
        }
        LinearLayout.LayoutParams layoutParams = this.f132461r;
        layoutParams.setMargins(com.tencent.mm.sdk.platformtools.j.d(context, f132448u), 0, com.tencent.mm.sdk.platformtools.j.d(context, f132448u), 0);
        Iterator it9 = this.f132455i.iterator();
        while (it9.hasNext()) {
            com.tencent.mm.pluginsdk.model.app.m mVar5 = (com.tencent.mm.pluginsdk.model.app.m) it9.next();
            View viewInflate = layoutInflater.inflate(R.layout.bla, (ViewGroup) null);
            this.f132451e = (ImageView) viewInflate.findViewById(R.id.glm);
            this.f132452f = (TextView) viewInflate.findViewById(R.id.gnr);
            this.f132453g = (TextView) viewInflate.findViewById(R.id.gou);
            Bitmap bitmapGa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ga(mVar5.field_appId, 1, is4.a.g(context));
            if (bitmapGa != null) {
                this.f132451e.setImageBitmap(bitmapGa);
            } else {
                this.f132451e.setImageResource(R.drawable.f37654bg4);
            }
            this.f132452f.setText(((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ya(context, mVar5));
            ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
            if (com.tencent.mm.pluginsdk.model.app.w.p(context, mVar5)) {
                int iJ = aw2.f.j(mVar5.field_packageName);
                if (f132447t.containsKey(mVar5.field_appId) && ((Integer) f132447t.get(mVar5.field_appId)).intValue() > iJ) {
                    ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                    FileDownloadTaskInfo fileDownloadTaskInfoQ = com.tencent.mm.plugin.downloader.model.r0.i().q(mVar5.field_appId);
                    this.f132453g.setTextColor(context.getResources().getColor(R.color.f36025sj));
                    if (fileDownloadTaskInfoQ.f91602f == 1) {
                        this.f132453g.setText(R.string.fkc);
                    } else {
                        this.f132453g.setText(R.string.fkb);
                    }
                } else if (x8.K0(mVar5.N)) {
                    this.f132453g.setText("");
                } else {
                    this.f132453g.setText(mVar5.N);
                    this.f132453g.setTextColor(context.getResources().getColor(R.color.f36033sr));
                }
            } else {
                this.f132453g.setTextColor(context.getResources().getColor(R.color.f36025sj));
                this.f132453g.setText(R.string.f48063fn5);
            }
            viewInflate.setTag(mVar5);
            viewInflate.setOnClickListener(this);
            this.f132450d.addView(viewInflate, layoutParams);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws PackageManager.NameNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameInstalledView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameInstalledView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getTag() instanceof com.tencent.mm.pluginsdk.model.app.m) {
            com.tencent.mm.pluginsdk.model.app.m mVar = (com.tencent.mm.pluginsdk.model.app.m) view.getTag();
            if (mVar == null || x8.K0(mVar.field_appId)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameInstalledView", "appinfo is null or appid is null", null);
                ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameInstalledView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
            Context context = this.f132454h;
            if (com.tencent.mm.pluginsdk.model.app.w.p(context, mVar)) {
                int iJ = aw2.f.j(mVar.field_packageName);
                if (!f132447t.containsKey(mVar.field_appId) || ((Integer) f132447t.get(mVar.field_appId)).intValue() <= iJ) {
                    com.tencent.mm.plugin.game.model.f.j(context, mVar.field_appId);
                    com.tencent.mm.game.report.l.d(this.f132454h, 10, 1002, this.f132459p, 3, 0, mVar.field_appId, this.f132458o, 0, null, null, null);
                    this.f132455i.remove(mVar);
                    this.f132455i.addFirst(mVar);
                } else {
                    ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                    FileDownloadTaskInfo fileDownloadTaskInfoQ = com.tencent.mm.plugin.downloader.model.r0.i().q(mVar.field_appId);
                    int i16 = fileDownloadTaskInfoQ.f91602f;
                    if (i16 == 1) {
                        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                        com.tencent.mm.plugin.downloader.model.r0.i().t(fileDownloadTaskInfoQ.f91600d);
                    } else if (i16 != 3) {
                        a(mVar);
                    } else if (!com.tencent.mm.vfs.w6.k(fileDownloadTaskInfoQ.f91603g) || aw2.f.i(fileDownloadTaskInfoQ.f91603g) <= iJ) {
                        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                        com.tencent.mm.plugin.downloader.model.r0.i().t(fileDownloadTaskInfoQ.f91600d);
                        a(mVar);
                    } else {
                        n70.y yVar = (n70.y) bv4.n0.c(n70.y.class);
                        String str = fileDownloadTaskInfoQ.f91603g;
                        ((m70.c) yVar).getClass();
                        com.tencent.mm.pluginsdk.model.app.o1.d(context, str, null, false);
                    }
                }
                b(false);
                ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameInstalledView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            FileDownloadTaskInfo fileDownloadTaskInfoQ2 = com.tencent.mm.plugin.downloader.model.r0.i().q(mVar.field_appId);
            if (fileDownloadTaskInfoQ2 != null && fileDownloadTaskInfoQ2.f91602f == 3) {
                if (x8.K0(fileDownloadTaskInfoQ2.f91603g) || !com.tencent.mm.vfs.w6.k(fileDownloadTaskInfoQ2.f91603g)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameInstalledView", "file status is success, while the download file not exsit:[%s]", fileDownloadTaskInfoQ2.f91603g);
                    ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                    com.tencent.mm.plugin.downloader.model.r0.i().t(fileDownloadTaskInfoQ2.f91600d);
                    b(false);
                } else {
                    n70.y yVar2 = (n70.y) bv4.n0.c(n70.y.class);
                    String str2 = fileDownloadTaskInfoQ2.f91603g;
                    ((m70.c) yVar2).getClass();
                    com.tencent.mm.pluginsdk.model.app.o1.d(context, str2, null, false);
                }
                ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameInstalledView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameInstalledView", "app not installed or download sucess : [%s]", mVar.field_appName);
            b(false);
        } else {
            view.getTag();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameInstalledView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132450d = (LinearLayout) findViewById(R.id.f41614gm5);
        com.tencent.mm.plugin.game.model.z zVar = this.f132462s;
        Set set = com.tencent.mm.plugin.game.model.b0.f131795b;
        synchronized (set) {
            set.add(zVar);
        }
    }

    public void setInstalledGameInfo(LinkedList<com.tencent.mm.plugin.game.model.b> linkedList) {
        this.f132460q = linkedList;
    }

    public void setMoreGameInfo(a4 a4Var) {
    }

    public void setSourceScene(int i16) {
        this.f132458o = i16;
    }

    public void setVersionCodes(Map<String, Integer> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        f132447t = map;
    }
}

package com.tencent.mm.plugin.appbrand.ui.recents;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.plugin.appbrand.appusage.q6;
import com.tencent.mm.plugin.appbrand.appusage.t6;
import com.tencent.mm.plugin.appbrand.appusage.u6;
import com.tencent.mm.plugin.appbrand.appusage.x2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import wq4.dj3;
import wq4.ej3;

/* loaded from: classes8.dex */
public class j1 extends c implements b {

    /* renamed from: e */
    public final List f84870e;

    /* renamed from: f */
    public final List f84871f;

    /* renamed from: g */
    public final ViewGroup f84872g;

    /* renamed from: h */
    public final boolean f84873h;

    /* renamed from: i */
    public final int f84874i;

    /* renamed from: m */
    public final u6 f84875m;

    /* renamed from: n */
    public final i1 f84876n;

    public j1(FragmentActivity fragmentActivity, ViewGroup viewGroup, boolean z16, boolean z17) throws Resources.NotFoundException {
        i1 i1Var;
        super(fragmentActivity, viewGroup);
        this.f84871f = new LinkedList();
        this.f84874i = 2;
        if (fragmentActivity == null || viewGroup == null) {
            throw new IllegalStateException("Unexpected parameters");
        }
        this.f84876n = new i1(this, fragmentActivity, null);
        this.f84873h = z17;
        LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
        linearLayout.setOrientation(1);
        this.f84872g = linearLayout;
        ArrayList arrayList = new ArrayList(2);
        e eVar = new e(fragmentActivity, linearLayout);
        eVar.f84813d = this;
        arrayList.add(eVar);
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        m2.j("AppBrandLauncherRecentsListHeaderController", "isTeenMode: %s", Boolean.valueOf(zIsTeenMode));
        if (!zIsTeenMode) {
            l1 l1Var = new l1(fragmentActivity, linearLayout);
            l1Var.f84813d = this;
            arrayList.add(l1Var);
        }
        Integer num = x2.f72236d;
        d dVar = new d(fragmentActivity, linearLayout);
        dVar.f84813d = this;
        arrayList.add(dVar);
        this.f84870e = arrayList;
        if (arrayList.size() != 0) {
            int i16 = 0;
            while (true) {
                int size = arrayList.size();
                boolean z18 = this.f84873h;
                i1Var = this.f84876n;
                if (i16 >= size) {
                    break;
                }
                c cVar = (c) arrayList.get(i16);
                linearLayout.addView(cVar.c());
                if (i16 == this.f84874i && arrayList.size() > 3) {
                    linearLayout.addView(new h1(linearLayout.getContext()), -1, i1Var.f84865c);
                } else if (i16 != arrayList.size() - 1) {
                    if (i16 != 0) {
                    }
                    c cVar2 = (c) arrayList.get(i16 + 1);
                    Class<?> cls = cVar.getClass();
                    LinkedList linkedList = (LinkedList) this.f84871f;
                    if (linkedList.contains(cls) || linkedList.contains(cVar2.getClass())) {
                        LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
                        linearLayout2.setOrientation(1);
                        m(linearLayout2);
                        linearLayout.addView(linearLayout2, -1, -2);
                    } else if (z18) {
                        int dimensionPixelOffset = linearLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.nt);
                        int dimensionPixelOffset2 = linearLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.no);
                        LinearLayout linearLayout3 = new LinearLayout(linearLayout.getContext());
                        linearLayout3.setOrientation(0);
                        linearLayout.addView(linearLayout3, -1, -2);
                        Context context = linearLayout.getContext();
                        View view = new View(context);
                        view.setBackgroundColor(context.getResources().getColor(R.color.c));
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelOffset2, dimensionPixelOffset);
                        layoutParams.gravity = 3;
                        linearLayout3.addView(view, layoutParams);
                        View view2 = new View(context);
                        view2.setBackgroundColor(linearLayout.getResources().getColor(R.color.dj));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, dimensionPixelOffset, 1.0f);
                        layoutParams2.gravity = 17;
                        linearLayout3.addView(view2, layoutParams2);
                        View view3 = new View(context);
                        view3.setBackgroundColor(context.getResources().getColor(R.color.c));
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dimensionPixelOffset2, dimensionPixelOffset);
                        layoutParams3.gravity = 5;
                        linearLayout3.addView(view3, layoutParams3);
                    } else {
                        Context context2 = linearLayout.getContext();
                        View view4 = new View(context2);
                        LinearLayout linearLayout4 = new LinearLayout(context2);
                        linearLayout4.setPadding(i1Var.f84864b, 0, 0, 0);
                        linearLayout4.setBackgroundResource(R.color.c);
                        int i17 = i1Var.f84863a;
                        linearLayout4.addView(view4, new LinearLayout.LayoutParams(-1, i17));
                        view4.setBackgroundColor(context2.getResources().getColor(R.color.FG_3));
                        new LinearLayout.LayoutParams(i1Var.f84864b, i17).gravity = 3;
                        linearLayout.addView(linearLayout4, new LinearLayout.LayoutParams(-1, -2));
                    }
                }
                i16++;
            }
            Context context3 = linearLayout.getContext();
            new ColorDrawable(i1Var.f84866d);
            View imageView = new ImageView(context3);
            imageView.setBackgroundColor(0);
            linearLayout.addView(imageView, 0, new LinearLayout.LayoutParams(-1, i1Var.f84867e));
            m(linearLayout);
        }
        List list = this.f84870e;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((c) it.next()).l(false);
            }
        }
        i(0);
        this.f84875m = new u6();
        Iterator it5 = ((ArrayList) this.f84870e).iterator();
        while (it5.hasNext()) {
            Object obj = (c) it5.next();
            if (obj instanceof q6) {
                u6 u6Var = this.f84875m;
                q6 receiver = (q6) obj;
                u6Var.getClass();
                kotlin.jvm.internal.o.g(receiver, "receiver");
                synchronized (u6Var.f72175a) {
                    List arrayList2 = (List) ((LinkedHashMap) u6Var.f72175a).get(receiver.a());
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        u6Var.f72175a.put(receiver.a(), arrayList2);
                    }
                    arrayList2.add(receiver);
                }
            }
        }
        u6 u6Var2 = this.f84875m;
        u6Var2.getClass();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3752;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/getwxadesktopentrance";
        dj3 dj3Var = new dj3();
        dj3Var.f397384d = 0.0d;
        dj3Var.f397385e = 0.0d;
        lVar.f66574a = dj3Var;
        lVar.f66575b = new ej3();
        c3.d(lVar.a(), new t6(u6Var2), true);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public View c() {
        return this.f84872g;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public void e() {
        Iterator it = ((ArrayList) this.f84870e).iterator();
        while (it.hasNext()) {
            ((c) it.next()).e();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public void f() {
        List list = this.f84870e;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((c) it.next()).f();
        }
        ((ArrayList) list).clear();
        ((LinkedHashMap) this.f84875m.f72175a).clear();
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public void g() {
        Iterator it = ((ArrayList) this.f84870e).iterator();
        while (it.hasNext()) {
            ((c) it.next()).g();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public void h() {
        Iterator it = ((ArrayList) this.f84870e).iterator();
        while (it.hasNext()) {
            ((c) it.next()).h();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public void i(int i16) {
        Iterator it = this.f84870e.iterator();
        while (it.hasNext()) {
            ((c) it.next()).i(i16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public void k(int i16) {
        n();
    }

    public final void m(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        Context context = frameLayout.getContext();
        i1 i1Var = this.f84876n;
        new ColorDrawable(i1Var.f84866d);
        ImageView imageView = new ImageView(context);
        boolean z16 = this.f84873h;
        imageView.setBackgroundColor(0);
        int i16 = i1Var.f84867e;
        frameLayout.addView(imageView, -1, i16);
        frameLayout.addView(new View(context), -1, i1Var.f84865c);
        ImageView imageView2 = new ImageView(context);
        imageView2.setBackgroundColor(0);
        frameLayout.addView(imageView2, -1, i16);
        frameLayout.setId(R.id.ya);
        viewGroup.addView(frameLayout, -1, -2);
    }

    public void n() {
        List<c> list = this.f84870e;
        Iterator it = list.iterator();
        int i16 = 0;
        int i17 = 0;
        while (it.hasNext()) {
            if (((c) it.next()).d()) {
                i17++;
            }
        }
        for (c cVar : list) {
            if (cVar.d()) {
                if (i16 == 0) {
                    cVar.k(R.drawable.di);
                } else if (i16 == list.size() - 1 || i16 == i17 - 1) {
                    cVar.k(R.drawable.dg);
                } else {
                    cVar.k(R.drawable.dh);
                }
                i16++;
            }
        }
    }
}

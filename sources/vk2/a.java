package vk2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView;
import com.tencent.mm.plugin.finder.view.gc;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import sf2.j5;
import wq4.ao1;
import wq4.kn2;
import wq4.ms5;
import zd2.c6;

/* loaded from: classes3.dex */
public final class a extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f383703d;

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f383704e;

    /* renamed from: f, reason: collision with root package name */
    public final List f383705f;

    /* renamed from: g, reason: collision with root package name */
    public List f383706g;

    /* renamed from: h, reason: collision with root package name */
    public List f383707h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f383708i;

    /* renamed from: m, reason: collision with root package name */
    public gc f383709m;

    /* renamed from: n, reason: collision with root package name */
    public di5.l f383710n;

    public a(Context context, boolean z16, tb2.e liveData) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f383703d = context;
        this.f383704e = liveData;
        this.f383705f = new ArrayList();
        this.f383706g = new ArrayList();
        this.f383707h = ph5.p0.f327427d;
        this.f383708i = new LinkedList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f383708i.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((j5) ((ArrayList) v()).get(i16)) instanceof qd2.k0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r11, int r12) throws org.json.JSONException {
        /*
            r10 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.o.g(r11, r0)
            java.util.LinkedList r0 = r10.f383708i
            java.lang.Object r0 = r0.get(r12)
            java.lang.String r1 = "get(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            sf2.j5 r0 = (sf2.j5) r0
            int r12 = r10.getItemViewType(r12)
            r1 = 0
            r2 = 1
            if (r12 == 0) goto L76
            if (r12 == r2) goto L1e
            goto Ld5
        L1e:
            r5 = r0
            qd2.k0 r5 = (qd2.k0) r5
            wk2.o0 r11 = (wk2.o0) r11
            md2.k4 r12 = md2.k4.f304092a
            boolean r12 = r12.A1()
            if (r12 != 0) goto L40
            tb2.e r12 = tb2.e.f363001m
            if (r12 == 0) goto L3a
            java.lang.Class<zd2.v0> r0 = zd2.v0.class
            androidx.lifecycle.c1 r12 = r12.a(r0)
            zd2.v0 r12 = (zd2.v0) r12
            boolean r12 = r12.Q
            goto L3b
        L3a:
            r12 = r1
        L3b:
            if (r12 == 0) goto L3e
            goto L40
        L3e:
            r12 = r1
            goto L41
        L40:
            r12 = r2
        L41:
            tb2.e r0 = r10.f383704e
            java.lang.Class<zd2.x0> r3 = zd2.x0.class
            androidx.lifecycle.c1 r0 = r0.a(r3)
            zd2.x0 r0 = (zd2.x0) r0
            wq4.jp1 r0 = r0.f444317q
            long r3 = r0.getLong(r1)
            r6 = 0
            int r0 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r0 != 0) goto L58
            r1 = r2
        L58:
            com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView r11 = r11.f393005e
            r11.c(r5, r12, r1)
            java.lang.Class<yc2.p0> r11 = yc2.p0.class
            bv4.m r11 = bv4.n0.c(r11)
            java.lang.String r12 = "getService(...)"
            kotlin.jvm.internal.o.f(r11, r12)
            r3 = r11
            yc2.p0 r3 = (yc2.p0) r3
            yc2.u3 r4 = yc2.u3.C
            r6 = 0
            r7 = 0
            r8 = 12
            r9 = 0
            yc2.p0.hc(r3, r4, r5, r6, r7, r8, r9)
            goto Ld5
        L76:
            wk2.n0 r11 = (wk2.n0) r11
            qd2.j0 r0 = (qd2.j0) r0
            android.view.View r12 = r11.itemView
            r3 = 2131301673(0x7f091529, float:1.822141E38)
            android.view.View r12 = r12.findViewById(r3)
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L8c
            java.lang.String r3 = r0.f335593d
            r12.setText(r3)
        L8c:
            android.view.View r12 = r11.itemView
            r3 = 2131301672(0x7f091528, float:1.8221408E38)
            android.view.View r12 = r12.findViewById(r3)
            android.widget.TextView r12 = (android.widget.TextView) r12
            r3 = 8
            if (r12 == 0) goto Lb2
            java.lang.String r4 = r0.f335594e
            int r5 = r4.length()
            if (r5 <= 0) goto La5
            r5 = r2
            goto La6
        La5:
            r5 = r1
        La6:
            if (r5 == 0) goto Laf
            r12.setVisibility(r1)
            r12.setText(r4)
            goto Lb2
        Laf:
            r12.setVisibility(r3)
        Lb2:
            android.view.View r11 = r11.itemView
            r12 = 2131301668(0x7f091524, float:1.82214E38)
            android.view.View r11 = r11.findViewById(r12)
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto Ld5
            java.lang.String r12 = r0.f335595f
            int r0 = r12.length()
            if (r0 <= 0) goto Lc8
            goto Lc9
        Lc8:
            r2 = r1
        Lc9:
            if (r2 == 0) goto Ld2
            r11.setVisibility(r1)
            r11.setText(r12)
            goto Ld5
        Ld2:
            r11.setVisibility(r3)
        Ld5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vk2.a.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        Context context = this.f383703d;
        if (i16 == 0) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.dnw, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new wk2.n0(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.azb, parent, false);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        wk2.o0 o0Var = new wk2.o0(viewInflate2);
        gc gcVar = this.f383709m;
        FinderLiveShoppingCouponView finderLiveShoppingCouponView = o0Var.f393005e;
        finderLiveShoppingCouponView.setCallback(gcVar);
        finderLiveShoppingCouponView.setRestrictCallback(this.f383710n);
        return o0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List v() {
        String string;
        String string2;
        ms5 ms5Var;
        ms5 ms5Var2;
        String string3;
        kn2 kn2Var;
        ArrayList arrayList = new ArrayList();
        List list = this.f383705f;
        int i16 = !list.isEmpty() ? 1 : 0;
        if (!this.f383706g.isEmpty()) {
            i16++;
        }
        if (!this.f383707h.isEmpty()) {
            i16++;
        }
        byte b16 = i16 > 1;
        boolean z16 = !this.f383707h.isEmpty();
        Context context = this.f383703d;
        tb2.e eVar = this.f383704e;
        if (z16) {
            if (b16 != false) {
                ao1 ao1Var = ((c6) eVar.a(c6.class)).N;
                if (ao1Var == null || (kn2Var = (kn2) ao1Var.getCustom(34)) == null || (string3 = kn2Var.getString(1)) == null) {
                    string3 = context.getString(R.string.nni);
                }
                String str = string3;
                kotlin.jvm.internal.o.d(str);
                arrayList.add(new qd2.j0(str, null, null, 6, null));
            }
            arrayList.addAll(this.f383707h);
        }
        if (!this.f383706g.isEmpty()) {
            if (b16 != false) {
                String str2 = ((c6) eVar.a(c6.class)).f443660s;
                String string4 = context.getString(R.string.f47477m85);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
                arrayList.add(new qd2.j0(string4, str2, null, 4, null));
            }
            arrayList.addAll(this.f383706g);
        }
        ao1 ao1Var2 = ((c6) eVar.a(c6.class)).N;
        if (ao1Var2 == null || (ms5Var2 = (ms5) ao1Var2.getCustom(33)) == null || (string = ms5Var2.getString(1)) == null) {
            string = context.getString(R.string.m9f);
        }
        String str3 = string;
        kotlin.jvm.internal.o.d(str3);
        ao1 ao1Var3 = ((c6) eVar.a(c6.class)).N;
        if (ao1Var3 == null || (ms5Var = (ms5) ao1Var3.getCustom(33)) == null || (string2 = ms5Var.getString(0)) == null) {
            string2 = "";
        }
        String str4 = string2;
        if (b16 != false) {
            arrayList.add(new qd2.j0(str3, null, str4, 2, null));
        }
        arrayList.addAll(list);
        return arrayList;
    }
}

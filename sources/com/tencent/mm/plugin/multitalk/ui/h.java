package com.tencent.mm.plugin.multitalk.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;
import bd4.z0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.model.j1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import nt0.x1;
import org.json.JSONException;
import p53.u0;
import ph5.c1;
import ph5.d0;
import rd5.t0;

/* loaded from: classes13.dex */
public final class h extends z0 {

    /* renamed from: w, reason: collision with root package name */
    public a f141476w;

    /* renamed from: x, reason: collision with root package name */
    public MultiTalkGroup f141477x;

    /* renamed from: z, reason: collision with root package name */
    public int f141479z;

    /* renamed from: y, reason: collision with root package name */
    public String f141478y = "";
    public final Map A = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11, types: [android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r7v9, types: [android.view.View] */
    public static final void x(h hVar) {
        List list;
        Map map;
        int i16;
        View view = hVar.f14649e;
        if (view != null) {
            GridLayout gridLayout = (GridLayout) view.findViewById(R.id.f42517kg2);
            MultiTalkGroup multiTalkGroup = hVar.f141477x;
            if (multiTalkGroup == null || (list = multiTalkGroup.f67487i) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = ((MultiTalkGroupMember) it.next()).f67488d;
                if (str == null) {
                    str = "";
                }
                arrayList.add(str);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                Object next = it5.next();
                if (true ^ kotlin.jvm.internal.o.b((String) next, hVar.f141478y)) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
            Iterator it6 = arrayList2.iterator();
            while (true) {
                boolean zHasNext = it6.hasNext();
                map = hVar.A;
                if (!zHasNext) {
                    break;
                }
                String str2 = (String) it6.next();
                Object imageView = (View) ((LinkedHashMap) map).get(str2);
                if (imageView == 0) {
                    imageView = new ImageView(view.getContext());
                    ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).aa(imageView, str2);
                }
                arrayList3.add(new oh5.l(str2, imageView));
            }
            Map mapO = c1.o(arrayList3);
            ((LinkedHashMap) map).clear();
            map.putAll(mapO);
            gridLayout.removeAllViews();
            if (arrayList2.size() > 13) {
                hVar.w();
                i16 = 2;
            } else {
                hVar.w();
                i16 = 1;
            }
            gridLayout.setRowCount(i16);
            int i17 = (int) ((gridLayout.getResources().getDisplayMetrics().density * 2) + 0.5f);
            int i18 = (hVar.f141479z - ((i17 * 2) * 13)) / 13;
            if (i18 <= 0) {
                return;
            }
            Iterator it7 = ((LinkedHashMap) map).entrySet().iterator();
            int i19 = 0;
            while (it7.hasNext()) {
                View view2 = (View) ((Map.Entry) it7.next()).getValue();
                GridLayout.LayoutParams layoutParams = i19 < 13 ? new GridLayout.LayoutParams(GridLayout.spec(0, 1), GridLayout.spec(i19, 1)) : new GridLayout.LayoutParams(GridLayout.spec(1, 1), GridLayout.spec(i19 - 13, 1));
                layoutParams.setMargins(i17, i17, i17, i17);
                layoutParams.setGravity(8388659);
                layoutParams.width = i18;
                layoutParams.height = i18;
                gridLayout.addView(view2, layoutParams);
                i19++;
            }
        }
    }

    @Override // bd4.z0
    public String a() {
        List list;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(a3.j(R.string.f48403h23));
        MultiTalkGroup multiTalkGroup = this.f141477x;
        if (multiTalkGroup != null && (list = multiTalkGroup.f67487i) != null) {
            ArrayList arrayList = new ArrayList(d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = ((MultiTalkGroupMember) it.next()).f67488d;
                if (str == null) {
                    str = "";
                }
                arrayList.add(str);
            }
            ArrayList<String> arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!kotlin.jvm.internal.o.b((String) obj, this.f141478y)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
            for (String str2 : arrayList2) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(((u0) n0.c(u0.class)) != null ? x1.c(str2) : null);
                sb6.append(',');
                stringBuffer.append(sb6.toString());
                arrayList3.add(stringBuffer);
            }
        }
        return super.a() + ((Object) stringBuffer);
    }

    @Override // bd4.z0
    public void b(boolean z16, boolean z17, boolean z18) {
        super.b(z16, z17, z18);
        ((LinkedHashMap) this.A).clear();
        this.f141477x = null;
        this.f141478y = "";
    }

    @Override // bd4.z0
    public int d() {
        return R.drawable.f37527b0;
    }

    @Override // bd4.z0
    public int f() {
        return R.string.h1x;
    }

    @Override // bd4.z0
    public void h() {
        super.h();
        rd5.u0 u0Var = t0.f344539d;
        b bVar = new b(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(bVar, 200L, false);
    }

    @Override // bd4.z0
    public void i(Intent intent, String toUser) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(toUser, "toUser");
        super.i(intent, toUser);
        this.f141478y = toUser;
        View view = this.f14649e;
        if (view != null) {
            TextView textView = (TextView) view.findViewById(R.id.f42516kg1);
            textView.setVisibility(0);
            textView.setText(R.string.f48402h22);
            GridLayout gridLayout = (GridLayout) view.findViewById(R.id.f42517kg2);
            gridLayout.setVisibility(0);
            gridLayout.setColumnCount(13);
            view.post(new c(this, gridLayout));
        }
        e3.sa().I();
    }

    @Override // bd4.z0
    public void k(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        z0.c(this, false, false, false, 4, null);
        View view = this.f14649e;
        rd5.u0 u0Var = t0.f344539d;
        d dVar = new d(this, view);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(dVar, 200L, false);
        jd4.s.f279527a.a(this.f14651g, 4, 3);
    }

    @Override // bd4.z0
    public void l() {
        a aVar = this.f141476w;
        if (aVar == null || ((j1) aVar).f141217a.f141350J == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "close");
        ((tl3.u) ((tl3.j) n0.c(tl3.j.class))).ma(tl3.i.MULTITALK, bundle);
    }

    @Override // bd4.z0
    public void o() {
        rd5.u0 u0Var = t0.f344539d;
        e eVar = new e(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(eVar, 200L, false);
        jd4.s.f279527a.a(this.f14651g, 2, 3);
    }

    @Override // bd4.z0
    public void p(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        MultiTalkGroup multiTalkGroup = this.f141477x;
        z0.c(this, false, false, false, 6, null);
        rd5.u0 u0Var = t0.f344539d;
        f fVar = new f(multiTalkGroup, this, intent);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(fVar, 200L, false);
        jd4.s.f279527a.a(this.f14651g, 1, 3);
    }

    @Override // bd4.z0
    public void q() {
    }

    @Override // bd4.z0
    public void r() {
        a aVar = this.f141476w;
        if (aVar != null) {
            ((j1) aVar).f141217a.f(true, false);
        }
        jd4.s.f279527a.a(this.f14651g, 3, 3);
    }
}

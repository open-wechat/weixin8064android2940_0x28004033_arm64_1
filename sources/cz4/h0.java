package cz4;

import android.os.Bundle;
import android.text.SpannableString;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import nt0.g9;
import r53.i3;

/* loaded from: classes7.dex */
public final class h0 extends UIComponent implements es2.x {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public r3 E;
    public kotlinx.coroutines.q2 F;
    public final HashMap G;

    /* renamed from: d, reason: collision with root package name */
    public String f207117d;

    /* renamed from: e, reason: collision with root package name */
    public fs2.c f207118e;

    /* renamed from: f, reason: collision with root package name */
    public String f207119f;

    /* renamed from: g, reason: collision with root package name */
    public final androidx.lifecycle.j0 f207120g;

    /* renamed from: h, reason: collision with root package name */
    public final androidx.lifecycle.g0 f207121h;

    /* renamed from: i, reason: collision with root package name */
    public List f207122i;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f207123m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f207124n;

    /* renamed from: o, reason: collision with root package name */
    public fs2.q f207125o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.storage.e2 f207126p;

    /* renamed from: q, reason: collision with root package name */
    public xy4.g f207127q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f207128r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f207129s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f207130t;

    /* renamed from: u, reason: collision with root package name */
    public kotlinx.coroutines.q2 f207131u;

    /* renamed from: v, reason: collision with root package name */
    public yo.c f207132v;

    /* renamed from: w, reason: collision with root package name */
    public final az4.d f207133w;

    /* renamed from: x, reason: collision with root package name */
    public kotlinx.coroutines.q2 f207134x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f207135y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f207136z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207117d = "";
        this.f207119f = "";
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0(yy4.k.f440619d);
        this.f207120g = j0Var;
        this.f207121h = j0Var;
        this.f207122i = new ArrayList();
        this.f207123m = new ArrayList();
        this.f207124n = new ArrayList();
        this.f207128r = new ArrayList();
        this.f207129s = new ArrayList();
        this.f207132v = yo.c.f437945d;
        this.f207133w = new az4.d();
        this.G = new HashMap();
    }

    public static final ArrayList B3(h0 h0Var, ArrayList arrayList, ArrayList arrayList2) {
        h0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemAllResultUIC", "getInsetDataFromFlow >> " + arrayList.size() + ' ' + arrayList2.size(), null);
        if (arrayList2.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemAllResultUIC", "picImageList is empty", null);
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList();
        long j16 = ((QueryImageData) ph5.n0.g0(arrayList2)).f50556e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            QueryImageData queryImageData = (QueryImageData) it.next();
            if (queryImageData.f50556e < j16) {
                arrayList3.add(queryImageData);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemAllResultUIC", "getInsetDataFromFlow >> " + j16 + ", " + arrayList3.size(), null);
        return arrayList3;
    }

    public final void C3() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemAllResultUIC", "dismissDialog " + this.f207119f, null);
        kotlinx.coroutines.q2 q2Var = this.F;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        r3 r3Var = this.E;
        if (r3Var != null && r3Var.isShowing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemAllResultUIC", "go to dismiss " + this.f207119f, null);
            r3 r3Var2 = this.E;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList D3() {
        /*
            Method dump skipped, instructions count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cz4.h0.D3():java.util.ArrayList");
    }

    public final yy4.h E3(QueryImageData queryImageData, xy4.a aVar) {
        String strS;
        String str;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        String str2 = ((k2) d05.z.f207384a.a(activity).a(k2.class)).f207172f;
        i8 i8VarN = sn0.g0.U0.n(queryImageData.f50562n, queryImageData.f50555d);
        boolean zE4 = d3.E4(this.f207117d);
        String strK2 = "";
        if (i8VarN == null) {
            strS = "";
        } else if (i8VarN.J0() == 1) {
            strS = nt0.w1.s();
        } else {
            strS = zE4 ? g9.s(i8VarN.j()) : "";
            if (x8.K0(strS)) {
                strS = i8VarN.V0();
            }
        }
        d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(strS, true);
        if (this.f207126p != null) {
            if (!(strS == null || strS.length() == 0)) {
                com.tencent.mm.storage.e2 e2Var = this.f207126p;
                kotlin.jvm.internal.o.d(e2Var);
                strK2 = e2Var.I0(strS);
            }
        }
        if (strK2.length() == 0) {
            strK2 = d3VarN != null ? d3VarN.F0() : null;
        }
        if (!(strK2 == null || strK2.length() == 0)) {
            str = strK2;
        } else if (d3VarN != null) {
            strK2 = d3VarN.k2();
            str = strK2;
        } else {
            str = null;
        }
        SpannableString spannableStringM = es2.q.m(getString(aVar == xy4.a.f428391f ? R.string.fgo : R.string.fgn), getString(R.string.fgp), str2);
        xy4.b bVar = xy4.b.f428396f;
        long j16 = queryImageData.f50556e;
        long j17 = queryImageData.f50555d;
        return new yy4.h(aVar, bVar, i8VarN != null ? i8VarN.V0() : null, str, spannableStringM, qp4.m1.f(getContext(), queryImageData.f50556e, true), queryImageData.f50557f, d3VarN != null ? d3VarN.h1() : null, j17, null, this.f207125o, j16, 512, null);
    }

    public final void F3(ArrayList list, xy4.a type, ArrayList targetList) {
        boolean z16;
        kotlin.jvm.internal.o.g(list, "list");
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(targetList, "targetList");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemAllResultUIC", "size: " + list.size() + ", " + type + ", " + targetList.size(), null);
        if (targetList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                targetList.add(E3((QueryImageData) it.next(), type));
            }
            return;
        }
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            QueryImageData queryImageData = (QueryImageData) it5.next();
            int size = targetList.size();
            boolean z17 = false;
            int i16 = 0;
            while (true) {
                if (i16 >= size) {
                    z16 = false;
                    break;
                }
                z16 = true;
                if (queryImageData.f50556e == ((yy4.h) targetList.get(i16)).f440612l) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemAllResultUIC", "insetImageToResult find similar", null);
                    break;
                }
                if (queryImageData.f50556e > ((yy4.h) targetList.get(i16)).f440612l) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemAllResultUIC", "insetImageToResult find inset", null);
                    targetList.add(i16, E3(queryImageData, type));
                    z16 = false;
                    z17 = true;
                    break;
                }
                i16++;
            }
            if (!z17 && !z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemAllResultUIC", "insetImageToResult in last", null);
                targetList.add(targetList.size(), E3(queryImageData, type));
            }
        }
    }

    public final void G3(yo.c type) {
        kotlin.jvm.internal.o.g(type, "type");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemAllResultUIC", "updateCurrentIdentifyType >> " + type, null);
        this.f207132v = type;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x012e  */
    @Override // es2.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void H0(fs2.u r30) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cz4.h0.H0(fs2.u):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("detail_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f207117d = stringExtra;
        this.f207126p = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f207117d);
        this.E = r3.d(getActivity(), getString(R.string.ffj), false, 3, null);
        bz4.a aVar = bz4.a.f18829a;
        String userName = this.f207117d;
        kotlin.jvm.internal.o.g(userName, "userName");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiReporter", "reset", null);
        bz4.a.f18830b = "";
        bz4.a.f18831c = "";
        bz4.a.f18832d = "";
        bz4.a.f18833e = 0;
        bz4.a.f18834f = "";
        bz4.a.f18835g = 1;
        bz4.a.f18836h = 0L;
        bz4.a.f18837i = 0L;
        bz4.a.f18838j.clear();
        bz4.a.f18840l = false;
        bz4.a.f18839k = 0L;
        bz4.a.f18842n = 0;
        bz4.a.f18830b = String.valueOf(System.currentTimeMillis());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiReporter", "setUserName >> " + userName + ", setSessionId >> " + bz4.a.f18830b, null);
        bz4.a.f18832d = userName;
        aVar.e(1);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        if (this.f207118e != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(this.f207118e);
        }
        kotlinx.coroutines.q2 q2Var = this.f207131u;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var2 = this.F;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var3 = this.f207134x;
        if (q2Var3 != null) {
            kotlinx.coroutines.o2.a(q2Var3, null, 1, null);
        }
        az4.d dVar = this.f207133w;
        dVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoadMoreImageDataModel", "destroy", null);
        dVar.f10494a = null;
        kotlinx.coroutines.q2 q2Var4 = dVar.f10496c;
        if (q2Var4 != null) {
            kotlinx.coroutines.o2.a(q2Var4, null, 1, null);
        }
        kotlinx.coroutines.y0.e(dVar.f10495b, null, 1, null);
        this.G.clear();
    }
}

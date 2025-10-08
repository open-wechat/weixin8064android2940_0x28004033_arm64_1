package jj2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;
import oj2.d;
import oj2.f;
import oj2.g;
import ph5.p1;

/* loaded from: classes14.dex */
public final class c {
    public g A;
    public final ArrayList B;
    public final ArrayList C;
    public final ArrayList D;
    public final ArrayList E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public final ArrayList I;

    /* renamed from: J, reason: collision with root package name */
    public final ArrayList f280378J;
    public final ArrayList K;
    public final ArrayList L;
    public final ArrayList M;
    public final ArrayList N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public final ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final ArrayList X;
    public final ArrayList Y;
    public final ArrayList Z;

    /* renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f280379a;

    /* renamed from: a0, reason: collision with root package name */
    public final ArrayList f280380a0;

    /* renamed from: b, reason: collision with root package name */
    public final Fragment f280381b;

    /* renamed from: b0, reason: collision with root package name */
    public final ArrayList f280382b0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f280383c;

    /* renamed from: c0, reason: collision with root package name */
    public final ArrayList f280384c0;

    /* renamed from: d, reason: collision with root package name */
    public final int f280385d;

    /* renamed from: d0, reason: collision with root package name */
    public final ArrayList f280386d0;

    /* renamed from: e, reason: collision with root package name */
    public final int f280387e;

    /* renamed from: e0, reason: collision with root package name */
    public final ArrayList f280388e0;

    /* renamed from: f, reason: collision with root package name */
    public final int f280389f;

    /* renamed from: f0, reason: collision with root package name */
    public final ArrayList f280390f0;

    /* renamed from: g, reason: collision with root package name */
    public final int f280391g;

    /* renamed from: g0, reason: collision with root package name */
    public final ArrayList f280392g0;

    /* renamed from: h, reason: collision with root package name */
    public final int f280393h;

    /* renamed from: h0, reason: collision with root package name */
    public final ArrayList f280394h0;

    /* renamed from: i, reason: collision with root package name */
    public final int f280395i;

    /* renamed from: i0, reason: collision with root package name */
    public final ArrayList f280396i0;

    /* renamed from: j, reason: collision with root package name */
    public final int f280397j;

    /* renamed from: j0, reason: collision with root package name */
    public final ArrayList f280398j0;

    /* renamed from: k, reason: collision with root package name */
    public final int f280399k;

    /* renamed from: k0, reason: collision with root package name */
    public final ArrayList f280400k0;

    /* renamed from: l, reason: collision with root package name */
    public final int f280401l;

    /* renamed from: l0, reason: collision with root package name */
    public final ArrayList f280402l0;

    /* renamed from: m, reason: collision with root package name */
    public final int f280403m;

    /* renamed from: m0, reason: collision with root package name */
    public final ArrayList f280404m0;

    /* renamed from: n, reason: collision with root package name */
    public final int f280405n;

    /* renamed from: n0, reason: collision with root package name */
    public final oh5.g f280406n0;

    /* renamed from: o, reason: collision with root package name */
    public final int f280407o;

    /* renamed from: o0, reason: collision with root package name */
    public final oh5.g f280408o0;

    /* renamed from: p, reason: collision with root package name */
    public final int f280409p;

    /* renamed from: q, reason: collision with root package name */
    public final int f280410q;

    /* renamed from: r, reason: collision with root package name */
    public final int f280411r;

    /* renamed from: s, reason: collision with root package name */
    public final int f280412s;

    /* renamed from: t, reason: collision with root package name */
    public final int f280413t;

    /* renamed from: u, reason: collision with root package name */
    public final int f280414u;

    /* renamed from: v, reason: collision with root package name */
    public final int f280415v;

    /* renamed from: w, reason: collision with root package name */
    public final int f280416w;

    /* renamed from: x, reason: collision with root package name */
    public final int f280417x;

    /* renamed from: y, reason: collision with root package name */
    public final oj2.a f280418y;

    /* renamed from: z, reason: collision with root package name */
    public d f280419z;

    public c(AppCompatActivity activity, Fragment fragment) {
        o.g(activity, "activity");
        this.f280379a = activity;
        this.f280381b = fragment;
        this.f280385d = activity.getResources().getColor(R.color.f35393an);
        this.f280387e = activity.getResources().getColor(R.color.f35804mb);
        this.f280389f = activity.getResources().getColor(R.color.BW_0_Alpha_0_9_Night_Mode);
        this.f280391g = activity.getResources().getColor(R.color.BW_0_Alpha_0_5_Night_Mode);
        this.f280393h = activity.getResources().getColor(R.color.BW_0_Alpha_0_3_White_Mode);
        this.f280395i = activity.getResources().getColor(R.color.BW_0_Alpha_0_1_Night_Mode_Real);
        this.f280397j = activity.getResources().getColor(R.color.f36076tz);
        this.f280399k = activity.getResources().getColor(R.color.f35552f5);
        this.f280401l = activity.getResources().getColor(R.color.BW_0_Alpha_0_9);
        this.f280403m = activity.getResources().getColor(R.color.BW_0_Alpha_0_5);
        this.f280405n = activity.getResources().getColor(R.color.FG_0);
        this.f280407o = activity.getResources().getColor(R.color.FG_0_5);
        this.f280409p = activity.getResources().getColor(R.color.FG_1);
        this.f280410q = activity.getResources().getColor(R.color.FG_2);
        this.f280411r = activity.getResources().getColor(R.color.f35954qk);
        this.f280412s = activity.getResources().getColor(R.color.f35955ql);
        this.f280413t = activity.getResources().getColor(R.color.f35929pv);
        this.f280414u = activity.getResources().getColor(R.color.Purple_100);
        this.f280415v = activity.getResources().getColor(R.color.f35367a7);
        this.f280416w = activity.getResources().getColor(R.color.BW_0_Alpha_0_1);
        this.f280417x = activity.getResources().getColor(R.color.BW_97);
        this.f280418y = new oj2.a();
        this.B = new ArrayList();
        this.C = new ArrayList();
        this.D = new ArrayList();
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.f280378J = new ArrayList();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new ArrayList();
        new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.f280380a0 = new ArrayList();
        this.f280382b0 = new ArrayList();
        this.f280384c0 = new ArrayList();
        this.f280386d0 = new ArrayList();
        this.f280388e0 = new ArrayList();
        this.f280390f0 = new ArrayList();
        this.f280392g0 = new ArrayList();
        this.f280394h0 = new ArrayList();
        this.f280396i0 = new ArrayList();
        this.f280398j0 = new ArrayList();
        this.f280400k0 = new ArrayList();
        this.f280402l0 = new ArrayList();
        this.f280404m0 = new ArrayList();
        this.f280406n0 = h.a(new b(this));
        this.f280408o0 = h.a(new a(this));
    }

    public final boolean a() {
        return ((Boolean) ((n) this.f280408o0).getValue()).booleanValue();
    }

    public final void b(int i16) {
        boolean z16 = this.f280383c;
        oj2.a aVar = this.f280418y;
        if (!z16) {
            this.f280383c = true;
            oj2.b[] bVarArr = new oj2.b[19];
            d dVar = this.f280419z;
            if (dVar == null) {
                o.o("extractColorTextStyle");
                throw null;
            }
            bVarArr[0] = dVar;
            g gVar = this.A;
            if (gVar == null) {
                o.o("extractColorIconStyle");
                throw null;
            }
            bVarArr[1] = gVar;
            bVarArr[2] = new oj2.h(this.f280379a, this.f280381b, this.f280404m0, null, 8, null);
            ArrayList arrayList = this.L;
            AppCompatActivity appCompatActivity = this.f280379a;
            Fragment fragment = this.f280381b;
            int i17 = this.f280385d;
            bVarArr[3] = new f(appCompatActivity, fragment, i17, arrayList);
            bVarArr[4] = new f(appCompatActivity, fragment, this.f280395i, this.M);
            ArrayList arrayList2 = this.N;
            int i18 = this.f280389f;
            bVarArr[5] = new f(appCompatActivity, fragment, i18, arrayList2);
            ArrayList arrayList3 = this.f280378J;
            int i19 = this.f280391g;
            bVarArr[6] = new d(appCompatActivity, fragment, i19, arrayList3);
            bVarArr[7] = new d(appCompatActivity, fragment, i18, this.I);
            bVarArr[8] = new d(appCompatActivity, fragment, this.f280387e, this.H);
            bVarArr[9] = new d(appCompatActivity, fragment, i17, this.G);
            ArrayList arrayList4 = this.V;
            int i26 = this.f280412s;
            bVarArr[10] = new d(appCompatActivity, fragment, i26, arrayList4);
            ArrayList arrayList5 = this.K;
            int i27 = this.f280397j;
            bVarArr[11] = new d(appCompatActivity, fragment, i27, arrayList5);
            bVarArr[12] = new g(this.f280379a, this.f280381b, Integer.valueOf(i18), this.B, null, 16, null);
            bVarArr[13] = new g(this.f280379a, this.f280381b, Integer.valueOf(i19), this.C, null, 16, null);
            bVarArr[14] = new g(this.f280379a, this.f280381b, Integer.valueOf(this.f280393h), this.D, null, 16, null);
            bVarArr[15] = new g(this.f280379a, this.f280381b, Integer.valueOf(i17), this.E, null, 16, null);
            bVarArr[16] = new g(this.f280379a, this.f280381b, Integer.valueOf(i26), this.W, null, 16, null);
            bVarArr[17] = new g(this.f280379a, this.f280381b, Integer.valueOf(i27), this.F, null, 16, null);
            bVarArr[18] = new oj2.c(this.f280379a, this.f280381b, true, "ProfileStyle", null, 16, null);
            aVar.a(200, p1.b(bVarArr));
        }
        Set set = (Set) ((LinkedHashMap) aVar.f320222a).get(Integer.valueOf(i16));
        if (set == null || !(true ^ set.isEmpty())) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((oj2.b) it.next()).a();
        }
    }
}

package vh2;

import ah0.v;
import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMProcessBar;
import d05.u;
import d05.z;
import dz0.w6;
import ei2.p;
import ei2.x;
import fi2.p0;
import fi2.t0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.n;
import qb2.xc;
import rg2.t2;
import wq4.ar2;
import wq4.dr2;
import wq4.er2;
import wq4.n52;
import wq4.o22;
import wq4.p22;
import wq4.zq2;

/* loaded from: classes9.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f381776a;

    /* renamed from: b, reason: collision with root package name */
    public final x0 f381777b;

    /* renamed from: c, reason: collision with root package name */
    public final x0 f381778c;

    /* renamed from: d, reason: collision with root package name */
    public dr2 f381779d;

    /* renamed from: e, reason: collision with root package name */
    public final int f381780e;

    /* renamed from: f, reason: collision with root package name */
    public final xc f381781f;

    /* renamed from: g, reason: collision with root package name */
    public final String f381782g;

    /* renamed from: h, reason: collision with root package name */
    public MMProcessBar f381783h;

    /* renamed from: i, reason: collision with root package name */
    public final wh2.b f381784i;

    /* renamed from: j, reason: collision with root package name */
    public final e f381785j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f381786k;

    /* renamed from: l, reason: collision with root package name */
    public final t0 f381787l;

    public h(Activity context) {
        int i16;
        ar2 ar2Var;
        String str;
        o.g(context, "context");
        this.f381776a = context;
        this.f381777b = y0.b();
        this.f381778c = y0.a(p1.f293216c);
        String str2 = "";
        this.f381782g = "";
        new ArrayList();
        c1 c1VarA = u.f207372a.e(w6.class).a(wh2.b.class);
        o.f(c1VarA, "get(...)");
        this.f381784i = (wh2.b) c1VarA;
        this.f381785j = new e(this);
        this.f381786k = oh5.h.a(new g(this));
        this.f381787l = new t0((MMActivity) context, 0.0f, 2, null);
        xc xcVarA = xc.f335132j.a(context.getIntent());
        this.f381781f = xcVarA;
        if (xcVarA != null && (str = xcVarA.f335134a) != null) {
            str2 = str;
        }
        this.f381782g = str2;
        if (xcVarA != null && xcVarA.f335141h == 2) {
            i16 = 329;
        } else {
            i16 = (xcVarA == null || (ar2Var = xcVarA.f335136c) == null || ar2Var.f395040p != 10) ? false : true ? 260 : 261;
        }
        this.f381780e = i16;
        m2.j("Finder.LiveSpecialFragmentViewCallback", "#init themeSpecialBundle: " + xcVarA, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(dr2 dr2Var, boolean z16) {
        Object[] objArr;
        yh2.c cVar;
        LinkedList<p22> linkedList;
        zq2 zq2Var;
        LinkedList linkedList2;
        Object next;
        LinkedList<o22> linkedList3;
        n52 n52Var;
        er2 er2Var;
        ar2 ar2Var;
        Object[] objArr2 = null;
        m2.j("Finder.LiveSpecialFragmentViewCallback", "#transResponseToListData cleanCurrent=" + z16, null);
        dr2 dr2Var2 = this.f381779d;
        boolean z17 = dr2Var2 != null ? dr2Var2.f397531n : true;
        m2.j("Finder.LiveSpecialFragmentViewCallback", "#transResponseToListData skipAsyncLoadLiveInfo=" + z17, null);
        if (dr2Var != null && (ar2Var = dr2Var.f397538u) != null) {
            v.V(new d(this, ar2Var));
        }
        Activity context = this.f381776a;
        if (dr2Var != null && (er2Var = dr2Var.f397539v) != null) {
            o.g(context, "context");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            x xVar = (x) zVar.a((AppCompatActivity) context).e(x.class);
            if (xVar != null) {
                xVar.D3(er2Var);
            }
        }
        ArrayList arrayList = new ArrayList();
        if (dr2Var != null && (linkedList2 = dr2Var.f397524d) != null) {
            Iterator it = linkedList2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((p22) next).f406997e == 9) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            p22 p22Var = (p22) next;
            if (p22Var != null && (linkedList3 = p22Var.f407000h) != null) {
                for (o22 o22Var : linkedList3) {
                    if (o22Var.getInteger(1) == 12 && (n52Var = (n52) o22Var.getCustom(13)) != null) {
                        arrayList.add(new yh2.e(n52Var, p22Var, false, 4, null));
                    }
                }
            }
        }
        this.f381787l.a(context, arrayList);
        if (dr2Var == null || (linkedList = dr2Var.f397524d) == null) {
            objArr = null;
            cVar = null;
        } else {
            cVar = null;
            for (p22 p22Var2 : linkedList) {
                m2.j("Finder.LiveSpecialFragmentViewCallback", "#transResponseToListData container.type=" + p22Var2.f406997e + " container.container_id=" + p22Var2.f406996d + " container.card_list.size=" + p22Var2.f407000h.size(), objArr2);
                int i16 = p22Var2.f406997e;
                if ((i16 == 4 || i16 == 10 || i16 == 11) && (zq2Var = p22Var2.f407006q) != null) {
                    f fVar = new f(p22Var2, zq2Var, this, dr2Var, z17);
                    cVar = new yh2.c(this.f381782g, p22Var2);
                    fVar.invoke(cVar);
                    cVar.f436943f = arrayList;
                }
                MMProcessBar mMProcessBar = this.f381783h;
                if (mMProcessBar == null) {
                    o.o("loadingView");
                    throw null;
                }
                mMProcessBar.setVisibility(8);
                objArr2 = null;
            }
            objArr = objArr2;
        }
        if (cVar != null) {
            ((p0) ((n) this.f381786k).getValue()).a(context, cVar);
            z zVar2 = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            t2 t2Var = (t2) zVar2.a((AppCompatActivity) context).a(t2.class);
            t2Var.N3(dr2Var != null ? dr2Var.f397537t : objArr);
            t2Var.L3();
        }
        z zVar3 = z.f207384a;
        boolean z18 = context instanceof AppCompatActivity;
        if (!z18) {
            throw new IllegalStateException("Check failed.".toString());
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        p pVar = (p) zVar3.a(appCompatActivity).e(p.class);
        if (pVar != null) {
            pVar.K3();
        }
        if (!z18) {
            throw new IllegalStateException("Check failed.".toString());
        }
        p pVar2 = (p) zVar3.a(appCompatActivity).e(p.class);
        if (pVar2 != null) {
            pVar2.J3(dr2Var != null ? dr2Var.f397541x : false);
        }
    }
}

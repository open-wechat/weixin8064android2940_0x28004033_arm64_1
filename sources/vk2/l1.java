package vk2;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.FinderLiveProductRecordView;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopCountDownAnimView;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingPriceView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import dz0.p7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import oe2.p3;
import oe2.r4;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.k9;
import pp2.qa;
import qb2.dd;
import qb2.e4;
import qb2.nc;
import uk2.i3;
import v52.d5;
import wk2.b4;
import wk2.u5;
import wq4.al2;
import wq4.b15;
import wq4.bu2;
import wq4.cu2;
import wq4.cx1;
import wq4.h3;
import wq4.in2;
import wq4.ms0;
import wq4.nj3;
import wq4.wv1;
import wq4.z50;
import wq4.zs5;
import wq4.zz1;
import y62.ta;
import yc2.i4;
import yc2.p2;
import yc2.q3;
import yc2.u3;
import zk2.h2;
import zk2.i5;
import zk2.j5;
import zk2.r3;
import zk2.s3;

/* loaded from: classes3.dex */
public class l1 extends c75.q0 {
    public static final s E = new s(null);
    public di5.l A;
    public wk2.q0 B;
    public String C;
    public String D;

    /* renamed from: h */
    public final Context f383824h;

    /* renamed from: i */
    public final boolean f383825i;

    /* renamed from: m */
    public final tb2.e f383826m;

    /* renamed from: n */
    public final int f383827n;

    /* renamed from: o */
    public final LinkedList f383828o;

    /* renamed from: p */
    public final LinkedList f383829p;

    /* renamed from: q */
    public final LinkedList f383830q;

    /* renamed from: r */
    public final ArrayList f383831r;

    /* renamed from: s */
    public final LinkedList f383832s;

    /* renamed from: t */
    public final ArrayList f383833t;

    /* renamed from: u */
    public final j5 f383834u;

    /* renamed from: v */
    public final oh5.g f383835v;

    /* renamed from: w */
    public uk2.h1 f383836w;

    /* renamed from: x */
    public di5.p f383837x;

    /* renamed from: y */
    public di5.l f383838y;

    /* renamed from: z */
    public di5.q f383839z;

    public l1(Context context, boolean z16, tb2.e liveData, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f383824h = context;
        this.f383825i = z16;
        this.f383826m = liveData;
        this.f383827n = i16;
        this.f383828o = new LinkedList();
        this.f383829p = new LinkedList();
        this.f383830q = new LinkedList();
        this.f383831r = new ArrayList();
        this.f383832s = new LinkedList();
        this.f383833t = new ArrayList();
        i5 i5Var = FinderLiveShoppingPriceView.f118899i;
        this.f383834u = FinderLiveShoppingPriceView.f118903p;
        this.f383835v = oh5.h.a(new h0(this));
        this.C = "";
        setHasStableIds(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void A(vk2.l1 r26, int r27, wk2.b4 r28, yc2.u3 r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vk2.l1.A(vk2.l1, int, wk2.b4, yc2.u3):void");
    }

    public static final void C(l1 l1Var, ms0 ms0Var) {
        com.tencent.mm.plugin.finder.live.plugin.i iVar;
        dd ddVarV0;
        l1Var.getClass();
        m2.j("Finder.LiveShoppingListAdapter", "modifyShelfProduct :scene:" + ms0Var.getInteger(0), null);
        uk2.h1 h1Var = l1Var.f383836w;
        if (h1Var == null || (iVar = h1Var.f373700h) == null || (ddVarV0 = iVar.V0()) == null) {
            return;
        }
        Context context = l1Var.f383824h;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) context;
        tb2.e eVar = l1Var.f383826m;
        ((e4) ddVarV0).W(mMActivity, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) eVar.a(zd2.x0.class)).f444313m, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n, ms0Var, new c0(l1Var, ms0Var));
    }

    public static final void F(l1 l1Var, qd2.m0 m0Var, int i16) throws JSONException {
        l1Var.getClass();
        JSONObject jSONObject = new JSONObject();
        p2[] p2VarArr = p2.f434243d;
        jSONObject.put("type", 36);
        jSONObject.put("productid", m0Var != null ? Long.valueOf(m0Var.f335607w) : "");
        jSONObject.put("explain_mode", i16);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, i4.f434010o, jSONObject.toString(), null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:267:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x02d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void G(vk2.l1 r29, wk2.b4 r30, int r31, wq4.b15 r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vk2.l1.G(vk2.l1, wk2.b4, int, wq4.b15):void");
    }

    public static void S(l1 l1Var, b4 b4Var, int i16, int i17, int i18, int i19, di5.l lVar, int i26, Object obj) {
        ta taVar;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: promoteProduct");
        }
        int i27 = (i26 & 16) != 0 ? 1 : i19;
        di5.l lVar2 = (i26 & 32) != 0 ? null : lVar;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        sf2.j5 j5VarM = l1Var.M(i16);
        h0Var.f292782d = j5VarM;
        if ((j5VarM instanceof qd2.m0) || (j5VarM instanceof qd2.h0)) {
            LiveRoomControllerStore liveRoomControllerStore = nc.F;
            if (liveRoomControllerStore != null && (taVar = (ta) liveRoomControllerStore.controller(ta.class)) != null) {
                taVar.T3(zz1.kActionType_ExplainProduct);
            }
            Object obj2 = h0Var.f292782d;
            qd2.m0 m0Var = obj2 instanceof qd2.m0 ? (qd2.m0) obj2 : null;
            long j16 = m0Var != null ? m0Var.f335607w : 0L;
            boolean z16 = obj2 instanceof qd2.h0;
            qd2.h0 h0Var2 = z16 ? (qd2.h0) obj2 : null;
            long j17 = h0Var2 != null ? h0Var2.f335587w : 0L;
            m2.j("Finder.LiveShoppingListAdapter", "promoteProduct id:" + j16 + ",adId:" + j17 + " scene:" + i17 + ", promoteType:" + (z16 ? 1 : 0), null);
            Context context = l1Var.f383824h;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3();
            tb2.e eVar = l1Var.f383826m;
            long j18 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
            long j19 = ((zd2.x0) eVar.a(zd2.x0.class)).f444313m;
            Context context2 = b4Var.itemView.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            new rb2.r1(j18, j19, np2.c.e(context2), j16, z16 ? 1 : 0, j17, i17, i18, al2VarJ3, 0, new l0(j16, j17, h0Var, i17, z16 ? 1 : 0, l1Var, b4Var, i16, i27, lVar2)).j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:369:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x07a1  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x0952  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0977  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0a06  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0a4f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H(qd2.m0 r44, wk2.b4 r45, int r46, boolean r47) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vk2.l1.H(qd2.m0, wk2.b4, int, boolean):void");
    }

    public final void I(String productImg, View imgView) {
        kotlin.jvm.internal.o.g(productImg, "productImg");
        kotlin.jvm.internal.o.g(imgView, "imgView");
        uk2.h1 h1Var = this.f383836w;
        if (h1Var != null) {
            u5 u5VarK = h1Var.k();
            if (productImg.length() == 0) {
                m2.j(u5VarK.f393099h, "img url is empty!!", null);
                return;
            }
            s3 s3Var = u5VarK.F;
            s3Var.getClass();
            ImageView imageView = s3Var.f445779c;
            imageView.getLayoutParams().width = imgView.getWidth();
            imageView.getLayoutParams().height = imgView.getHeight();
            gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(((p7) ((d5) bv4.n0.c(d5.class))).aa(productImg, f40.f119622f));
            cVarA.f247285d = new r3(s3Var, imgView);
            cVarA.f();
        }
    }

    public final void J(long j16, di5.p pVar) {
        int i16 = 0;
        for (Object obj : this.f383829p) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.j5 j5Var = (sf2.j5) obj;
            if ((j5Var instanceof qd2.m0) && ((qd2.m0) j5Var).f335607w == j16) {
                pVar.invoke(Integer.valueOf(i16), j5Var);
                return;
            } else {
                if ((j5Var instanceof qd2.i0) && ((qd2.i0) j5Var).f335592v.getLong(0) == j16) {
                    pVar.invoke(Integer.valueOf(i16), j5Var);
                    return;
                }
                i16 = i17;
            }
        }
        pVar.invoke(-1, null);
    }

    public final o55.r K() {
        return (o55.r) ((oh5.n) this.f383835v).getValue();
    }

    public final String L(int i16) {
        ArrayList arrayList = this.f383831r;
        int size = arrayList.size();
        LinkedList linkedList = this.f383829p;
        return (size <= 0 || !arrayList.contains(Integer.valueOf(i16))) ? String.valueOf(linkedList.size() - i16) : "";
    }

    public final sf2.j5 M(int i16) {
        LinkedList linkedList = this.f383828o;
        if (!linkedList.isEmpty()) {
            if (i16 >= 0 && i16 < linkedList.size()) {
                return (sf2.j5) linkedList.get(i16);
            }
        }
        LinkedList linkedList2 = this.f383829p;
        if (i16 >= 0 && i16 < linkedList2.size()) {
            return (sf2.j5) linkedList2.get(i16);
        }
        return null;
    }

    public final JSONArray N(qd2.m0 m0Var) {
        JSONArray jSONArray = new JSONArray();
        LinkedList<zs5> list = m0Var.f335606v.getList(29);
        kotlin.jvm.internal.o.f(list, "getShow_box_items(...)");
        for (zs5 zs5Var : list) {
            try {
                jSONArray.put(new JSONObject(zs5Var.getString(3)));
            } catch (Exception e16) {
                m2.n("Finder.LiveShoppingListAdapter", e16, "parse report data " + zs5Var.getString(3) + " failed", new Object[0]);
            }
        }
        LinkedList<zs5> list2 = m0Var.f335606v.getList(50);
        kotlin.jvm.internal.o.f(list2, "getEvalution_label_list(...)");
        for (zs5 zs5Var2 : list2) {
            try {
                jSONArray.put(new JSONObject(zs5Var2.getString(3)));
            } catch (Exception e17) {
                m2.n("Finder.LiveShoppingListAdapter", e17, "parse report data " + zs5Var2.getString(3) + " failed", new Object[0]);
            }
        }
        return jSONArray;
    }

    public final boolean O() {
        LinkedList linkedList = this.f383829p;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (obj instanceof qd2.m0) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }

    public final boolean P() {
        return this.f383828o.size() > 0;
    }

    public final void Q(int i16, cu2 product, Object obj) {
        kotlin.jvm.internal.o.g(product, "product");
        J(product.getLong(0), new g0(this, product, i16, obj));
    }

    public final void R(u3 action, qd2.m0 data, int i16, j11.w0 w0Var, b4 holder) throws JSONException {
        String string;
        wv1 wv1Var;
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(holder, "holder");
        nj3 nj3Var = (nj3) data.f335606v.getCustom(62);
        String string2 = nj3Var != null ? nj3Var.getString(1) : null;
        int i17 = ((string2 == null || string2.length() == 0) ? 1 : 0) ^ 1;
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        String str = w0Var != null ? w0Var.f275968l : null;
        if (str == null) {
            str = "";
        }
        String strValueOf = String.valueOf(data.f335607w);
        i3 i3Var = i3.f373753a;
        JSONObject jSONObjectO = i3Var.o(data.f335606v);
        jSONObjectO.put("click_type", i16);
        jSONObjectO.put("if_explaining", data.G);
        h2 h2Var = holder.E;
        i3Var.k(jSONObjectO, h2Var != null ? h2Var.f445543e : null);
        jSONObjectO.put("list_type", !P() ? 1 : 0);
        cx1 cx1Var = (cx1) data.f335606v.getCustom(53);
        jSONObjectO.put("animation_type", (cx1Var == null || (wv1Var = (wv1) cx1Var.getCustom(5)) == null) ? 0 : wv1Var.getInteger(4));
        jSONObjectO.put("product_tag", N(data));
        jSONObjectO.put("list_type", this.f383827n);
        jSONObjectO.put("is_gift_show", i17);
        b15 b15Var = (b15) data.f335606v.getCustom(72);
        if (b15Var == null || (string = b15Var.getString(0)) == null) {
            string = "";
        }
        jSONObjectO.put("gift_btn_word", string);
        LinkedList list = data.f335606v.getList(19);
        if (list != null) {
            LinkedList linkedList = list.isEmpty() ^ true ? list : null;
            if (linkedList != null) {
                StringBuilder sb6 = new StringBuilder();
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    String string3 = ((z50) it.next()).getString(1);
                    if (string3 == null) {
                        string3 = "";
                    }
                    sb6.append(string3);
                    sb6.append(";");
                }
                jSONObjectO.put("couponid", wk5.n0.V(sb6, ";").toString());
            }
        }
        yc2.p0.Zb(p0Var, action, str, strValueOf, null, null, null, 0, 0L, jSONObjectO, null, null, null, false, data.f335606v.getString(17), 7928, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v34, types: [int] */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.tencent.mm.protobuf.e, java.lang.Object, wq4.cu2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void T(wq4.cu2 r24) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vk2.l1.T(wq4.cu2):void");
    }

    public final void U(int i16, b4 b4Var, u3 u3Var) throws JSONException {
        String string;
        try {
            sf2.j5 j5VarM = M(i16);
            if (this.f383825i) {
                return;
            }
            if (!(j5VarM instanceof qd2.m0)) {
                if (j5VarM instanceof qd2.h0) {
                    bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    yc2.p0 p0Var = (yc2.p0) mVarC;
                    u3 u3Var2 = u3.f434614n;
                    String strValueOf = String.valueOf(((qd2.h0) j5VarM).f335587w);
                    h3 h3Var = ((qd2.h0) j5VarM).f335588x;
                    String str = (h3Var == null || (string = h3Var.getString(3)) == null) ? "" : string;
                    String strValueOf2 = String.valueOf(((qd2.h0) j5VarM).f335587w);
                    String str2 = ((qd2.h0) j5VarM).E;
                    yc2.p0.Zb(p0Var, u3Var2, null, strValueOf, str, strValueOf2, str2 == null ? "" : str2, 0, 0L, null, null, null, null, false, null, 16320, null);
                    return;
                }
                return;
            }
            nj3 nj3Var = (nj3) ((qd2.m0) j5VarM).f335606v.getCustom(62);
            int i17 = 1;
            String string2 = nj3Var != null ? nj3Var.getString(1) : null;
            boolean z16 = !(string2 == null || string2.length() == 0);
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.p0 p0Var2 = (yc2.p0) mVarC2;
            String strT = ah0.v.t(((qd2.m0) j5VarM).f335607w);
            i3 i3Var = i3.f373753a;
            JSONObject jSONObjectO = i3Var.o(((qd2.m0) j5VarM).f335606v);
            jSONObjectO.put("if_explaining", ((qd2.m0) j5VarM).G);
            h2 h2Var = b4Var.E;
            i3Var.k(jSONObjectO, h2Var != null ? h2Var.f445543e : null);
            jSONObjectO.put("list_type", this.f383827n);
            LinkedList list = ((qd2.m0) j5VarM).f335606v.getList(19);
            if (list != null) {
                if (!(!list.isEmpty())) {
                    list = null;
                }
                if (list != null) {
                    StringBuilder sb6 = new StringBuilder();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String string3 = ((z50) it.next()).getString(1);
                        if (string3 == null) {
                            string3 = "";
                        }
                        sb6.append(string3);
                        sb6.append(";");
                    }
                    jSONObjectO.put("couponid", wk5.n0.V(sb6, ";").toString());
                }
            }
            b15 b15Var = (b15) ((qd2.m0) j5VarM).f335606v.getCustom(71);
            String string4 = b15Var != null ? b15Var.getString(0) : null;
            if (string4 == null || string4.length() == 0) {
                string4 = ((qd2.m0) j5VarM).K;
            }
            jSONObjectO.put("buy_btn_word", string4);
            StringBuilder sb7 = new StringBuilder();
            sb7.append("product_button_info button_wording:");
            b15 b15Var2 = (b15) ((qd2.m0) j5VarM).f335606v.getCustom(71);
            sb7.append(b15Var2 != null ? b15Var2.getString(0) : null);
            sb7.append(", button_wording:");
            sb7.append(((qd2.m0) j5VarM).K);
            m2.j("Finder.LiveShoppingListAdapter", sb7.toString(), null);
            bu2 bu2Var = (bu2) ((qd2.m0) j5VarM).f335606v.getCustom(54);
            jSONObjectO.put("if_require_explaining", String.valueOf(bu2Var != null && bu2Var.getInteger(0) == 2 ? 1 : 0));
            jSONObjectO.put("product_tag", N((qd2.m0) j5VarM));
            jSONObjectO.put("query", this.C);
            if (!z16) {
                i17 = 0;
            }
            jSONObjectO.put("is_gift_show", i17);
            yc2.p0.Zb(p0Var2, u3Var, null, strT, null, null, null, 0, 0L, jSONObjectO, null, null, null, false, ((qd2.m0) j5VarM).f335606v.getString(17), 7928, null);
        } catch (Exception unused) {
        }
    }

    public final void V(b4 b4Var, int i16) throws JSONException {
        b4Var.itemView.setOnClickListener(new m0(this, i16, b4Var));
        b4Var.J().setOnClickListener(new n0(this, b4Var, i16));
        if (E.a()) {
            b4Var.itemView.setOnLongClickListener(o0.f383854d);
        }
        U(i16, b4Var, u3.f434614n);
    }

    public final void W(boolean z16, boolean z17, String str, b4 b4Var, int i16) {
        m2.j("Finder.LiveShoppingListAdapter", "setAnchorPromoteText,anchor:" + z16 + ",promoting:" + z17 + ",pos:" + i16, null);
        if (z16) {
            if (z17) {
                b4Var.L().setText(b4Var.J().getContext().getResources().getString(R.string.eep));
                b4Var.L().setTextColor(b4Var.J().getContext().getResources().getColor(R.color.pz));
                b4Var.J().setBackgroundResource(R.drawable.a8p);
            } else {
                b4Var.L().setText(b4Var.J().getContext().getResources().getString(R.string.eeo));
                b4Var.L().setTextColor(b4Var.J().getContext().getResources().getColor(R.color.an));
                b4Var.J().setBackgroundResource(R.drawable.a8d);
            }
        } else if (!z16) {
            b4Var.L().setText(str);
            b4Var.L().setTextColor(b4Var.J().getContext().getResources().getColor(R.color.an));
            b4Var.J().setBackgroundResource(R.drawable.a8d);
        }
        b4Var.J().setEnabled(true);
    }

    public final void X(b4 b4Var, int i16) {
        b4Var.itemView.setOnClickListener(new v0(this, i16, b4Var));
        b4Var.J().setOnClickListener(new w0(this, i16, b4Var));
        b4Var.K().setOnClickListener(new x0(this, i16, b4Var));
        b4Var.A().setOnClickListener(new y0(this, i16, b4Var));
        if (E.a()) {
            b4Var.itemView.setOnLongClickListener(new z0(this, b4Var, i16));
            ((View) ((oh5.n) b4Var.f392815r).getValue()).setOnClickListener(new a1(this, b4Var, i16));
        }
        b4Var.itemView.setTag(Integer.valueOf(i16));
        View itemView = b4Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        s65.a1.h(itemView, new b1(this, b4Var));
    }

    public final void Y(boolean z16, boolean z17, boolean z18, b4 b4Var, int i16, qd2.m0 m0Var) throws Resources.NotFoundException {
        String string;
        String string2;
        cu2 cu2Var;
        cu2 cu2Var2;
        cu2 cu2Var3;
        TextView textViewL = ((m0Var == null || (cu2Var3 = m0Var.f335606v) == null) ? null : (b15) cu2Var3.getCustom(71)) != null ? (TextView) ((oh5.n) b4Var.f392814q).getValue() : b4Var.L();
        View viewK = ((m0Var == null || (cu2Var2 = m0Var.f335606v) == null) ? null : (b15) cu2Var2.getCustom(71)) != null ? b4Var.K() : b4Var.J();
        boolean z19 = (m0Var == null || (cu2Var = m0Var.f335606v) == null || cu2Var.getInteger(43) != 10) ? false : true;
        StringBuilder sb6 = new StringBuilder("setAnchorPromoteText,anchor:");
        sb6.append(z16);
        sb6.append(",promoting:");
        sb6.append(z17);
        sb6.append(",pos:");
        sb6.append(i16);
        sb6.append(",button_wording:");
        sb6.append(m0Var != null ? m0Var.K : null);
        sb6.append(", isFlashSale = ");
        sb6.append(z19);
        m2.j("Finder.LiveShoppingListAdapter", sb6.toString(), null);
        viewK.setEnabled(true);
        if (z16) {
            if (z19) {
                textViewL.setText(b4Var.J().getContext().getResources().getString(R.string.lr8));
                textViewL.setTextColor(b4Var.J().getContext().getResources().getColor(R.color.t));
                viewK.setBackgroundResource(R.drawable.a2z);
                return;
            } else if (z17) {
                textViewL.setText(b4Var.J().getContext().getResources().getString(R.string.eep));
                textViewL.setTextColor(b4Var.J().getContext().getResources().getColor(R.color.pz));
                viewK.setBackgroundResource(R.drawable.a2z);
                return;
            } else {
                textViewL.setText(b4Var.J().getContext().getResources().getString(R.string.eeo));
                textViewL.setTextColor(b4Var.J().getContext().getResources().getColor(R.color.an));
                viewK.setBackgroundResource(R.drawable.a8d);
                return;
            }
        }
        if (!z18) {
            if (m0Var == null || (string = m0Var.K) == null) {
                string = b4Var.J().getContext().getResources().getString(R.string.ed3);
            }
            textViewL.setText(string);
            textViewL.setTextColor(b4Var.J().getContext().getResources().getColor(R.color.an));
            viewK.setBackgroundResource(R.drawable.a8d);
            return;
        }
        if (m0Var == null || (string2 = m0Var.K) == null) {
            string2 = b4Var.J().getContext().getResources().getString(R.string.eej);
        }
        textViewL.setText(string2);
        textViewL.setTextColor(b4Var.J().getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
        viewK.setBackgroundResource(R.drawable.a8p);
        viewK.setEnabled(false);
    }

    public final void Z(bh0.a productList) {
        int i16;
        Object next;
        kotlin.jvm.internal.o.g(productList, "productList");
        m2.j("Finder.LiveShoppingListAdapter", "before updateShoppingList,ori size:" + this.f383829p.size() + ",new size:" + productList.f15864a.size(), null);
        this.f383828o.clear();
        this.f383829p.clear();
        this.f383829p.addAll(productList.b(g1.f383775d));
        this.f383830q.clear();
        this.f383830q.addAll(this.f383829p);
        Iterator it = this.f383829p.iterator();
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            sf2.j5 j5Var = (sf2.j5) next;
            if (((j5Var instanceof qd2.m0) && ((qd2.m0) j5Var).G == 1) || ((j5Var instanceof qd2.i0) && ((qd2.i0) j5Var).f335592v.getInteger(14) == 1)) {
                break;
            }
        }
        sf2.j5 j5Var2 = (sf2.j5) next;
        if (j5Var2 != null) {
            this.f383829p.remove(j5Var2);
            this.f383829p.addFirst(j5Var2);
        }
        this.f383831r.clear();
        ArrayList arrayList = this.f383831r;
        LinkedList linkedList = this.f383829p;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
        int i17 = 0;
        for (Object obj : linkedList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            arrayList2.add(((sf2.j5) obj) instanceof qd2.h0 ? Integer.valueOf(i17) : null);
            i17 = i18;
        }
        arrayList.addAll(ph5.n0.T(arrayList2));
        this.f383832s.clear();
        this.f383832s.addAll(productList.b(h1.f383781d));
        ArrayList arrayList3 = this.f383833t;
        arrayList3.clear();
        Iterator it5 = this.f383829p.iterator();
        while (it5.hasNext()) {
            if (((sf2.j5) it5.next()) instanceof qd2.i0) {
                arrayList3.add(5);
            } else {
                arrayList3.add(2);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList3.add(10);
        }
        if (this.f383825i) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h0.f433913i.Z.clear();
            w wVar = w.f383913d;
            List list = productList.f15864a;
            kotlin.jvm.internal.o.f(list, "list");
            synchronized (list) {
                for (Object obj2 : list) {
                    int i19 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    wVar.invoke(Integer.valueOf(i16), obj2);
                    i16 = i19;
                }
            }
        }
        notifyDataSetChanged();
        m2.j("Finder.LiveShoppingListAdapter", "after updateShoppingList,data size:" + this.f383829p.size() + ",ad list:" + this.f383831r, null);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return P() ? this.f383828o.size() : this.f383833t.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        if (getItemViewType(i16) != 2) {
            return super.getItemId(i16);
        }
        sf2.j5 j5Var = (sf2.j5) ph5.n0.Y(this.f383829p, i16);
        return j5Var instanceof qd2.m0 ? ((qd2.m0) j5Var).f335607w : super.getItemId(i16);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (P()) {
            return 2;
        }
        Object obj = this.f383833t.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return ((Number) obj).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:293:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x07e6  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0863  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0951  */
    @Override // c75.q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(c75.r0 r46, int r47) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2815
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vk2.l1.v(c75.r0, int):void");
    }

    @Override // c75.q0
    public void w(c75.r0 holder, int i16, List payloads) throws JSONException, Resources.NotFoundException {
        String string;
        Object obj;
        cx1 cx1Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        m2.j("Finder.LiveShoppingListAdapter", "onBindViewHolder payload, pos:" + i16 + ",payloads:" + payloads, null);
        uk2.h1 h1Var = this.f383836w;
        if (h1Var != null) {
            in2 in2Var = h1Var.m().f392855g;
            string = in2Var != null ? in2Var.getString(0) : null;
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        if (!kotlin.jvm.internal.o.b(string, this.D) && string != null) {
            this.D = string;
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            q3 q3Var = q3.f434379s;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("commerceAction", 1072);
            jSONObject.put("tab_name", string);
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            yc2.p0.Ma(p0Var, q3Var, wk5.i0.r(string2, ",", ";", false), 0L, null, null, null, null, null, 252, null);
        }
        if (P()) {
            v(holder, i16);
            return;
        }
        int itemViewType = getItemViewType(i16);
        int i17 = R.id.e70;
        int i18 = 4;
        int i19 = 3;
        int i26 = 2;
        tb2.e eVar = this.f383826m;
        if (itemViewType != 2 || !(holder instanceof b4)) {
            if (!(holder instanceof wk2.p)) {
                v(holder, i16);
                return;
            }
            sf2.j5 j5VarM = M(i16);
            for (Object obj2 : payloads) {
                if (kotlin.jvm.internal.o.b(obj2, 1) ? true : kotlin.jvm.internal.o.b(obj2, 2)) {
                    wk2.p pVar = (wk2.p) holder;
                    ((TextView) ((oh5.n) pVar.f393017i).getValue()).setText(L(i16));
                    holder.itemView.setTag(R.id.e70, ((TextView) ((oh5.n) pVar.f393017i).getValue()).getText());
                } else if (kotlin.jvm.internal.o.b(obj2, 3)) {
                    wk2.p pVar2 = (wk2.p) holder;
                    uk2.h1 h1Var2 = this.f383836w;
                    pVar2.r(true, j5VarM, eVar, h1Var2 != null ? h1Var2.f373700h : null);
                } else if (kotlin.jvm.internal.o.b(obj2, 4)) {
                    wk2.p pVar3 = (wk2.p) holder;
                    uk2.h1 h1Var3 = this.f383836w;
                    pVar3.r(false, j5VarM, eVar, h1Var3 != null ? h1Var3.f373700h : null);
                }
            }
            return;
        }
        sf2.j5 j5VarM2 = M(i16);
        boolean z16 = j5VarM2 instanceof qd2.h0;
        if (payloads.isEmpty()) {
            v(holder, i16);
            return;
        }
        for (Object obj3 : payloads) {
            if (obj3 instanceof Integer) {
                if (kotlin.jvm.internal.o.b(obj3, 1) ? true : kotlin.jvm.internal.o.b(obj3, Integer.valueOf(i26))) {
                    b4 b4Var = (b4) holder;
                    b4Var.E().setText(L(i16));
                    holder.itemView.setTag(i17, b4Var.E().getText());
                    if (z16) {
                        V(b4Var, i16);
                    } else {
                        X(b4Var, i16);
                    }
                } else if (kotlin.jvm.internal.o.b(obj3, Integer.valueOf(i19))) {
                    b4 b4Var2 = (b4) holder;
                    uk2.h1 h1Var4 = this.f383836w;
                    b4Var2.S(true, j5VarM2, eVar, h1Var4 != null ? h1Var4.f373700h : null);
                } else if (kotlin.jvm.internal.o.b(obj3, Integer.valueOf(i18))) {
                    b4 b4Var3 = (b4) holder;
                    uk2.h1 h1Var5 = this.f383836w;
                    b4Var3.S(false, j5VarM2, eVar, h1Var5 != null ? h1Var5.f373700h : null);
                } else if (kotlin.jvm.internal.o.b(obj3, 5)) {
                    qd2.m0 m0Var = j5VarM2 instanceof qd2.m0 ? (qd2.m0) j5VarM2 : null;
                    if (m0Var != null) {
                        b4 b4Var4 = (b4) holder;
                        b4Var4.B().b(2, m0Var, b4Var4.q(m0Var));
                        b4Var4.N(m0Var);
                    }
                } else if (kotlin.jvm.internal.o.b(obj3, 6)) {
                    uk2.h1 h1Var6 = this.f383836w;
                    boolean z17 = h1Var6 != null && h1Var6.x();
                    m2.j("Finder.LiveShoppingListAdapter", "on bind with payloadCountDownAnim, is in hot sale tab = " + z17, null);
                    if (!z17) {
                        qd2.m0 m0Var2 = j5VarM2 instanceof qd2.m0 ? (qd2.m0) j5VarM2 : null;
                        cu2 cu2Var = m0Var2 != null ? m0Var2.f335606v : null;
                        if (cu2Var != null && (cx1Var = (cx1) cu2Var.getCustom(53)) != null) {
                            Object value = ((oh5.n) ((b4) holder).V).getValue();
                            kotlin.jvm.internal.o.f(value, "getValue(...)");
                            ((FinderLiveShopCountDownAnimView) value).b(cu2Var.getLong(0), cx1Var, "list");
                        }
                    }
                } else if (kotlin.jvm.internal.o.b(obj3, 7)) {
                    qd2.m0 m0Var3 = j5VarM2 instanceof qd2.m0 ? (qd2.m0) j5VarM2 : null;
                    cu2 cu2Var2 = m0Var3 != null ? m0Var3.f335606v : null;
                    StringBuilder sb6 = new StringBuilder("on item ");
                    sb6.append(cu2Var2 != null ? Long.valueOf(cu2Var2.getLong(0)) : null);
                    sb6.append(" flicker");
                    obj = null;
                    m2.j("Finder.LiveShoppingListAdapter", sb6.toString(), null);
                    b4 b4Var5 = (b4) holder;
                    b4Var5.f392807l1 = true;
                    View viewW = b4Var5.w();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewW, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "flicker", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewW.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewW, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "flicker", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(b4Var5.w(), "alpha", 0.0f, 1.0f, 0.0f);
                    objectAnimatorOfFloat.setDuration(1000L);
                    objectAnimatorOfFloat.setRepeatCount(1);
                    objectAnimatorOfFloat.addListener(new wk2.t1(b4Var5));
                    objectAnimatorOfFloat.start();
                }
                obj = null;
            } else {
                obj = null;
            }
            i17 = R.id.e70;
            i18 = 4;
            i19 = 3;
            i26 = 2;
        }
    }

    @Override // c75.q0
    public c75.r0 x(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        s sVar = E;
        Context context = this.f383824h;
        if (i16 == 0) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.aze, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            wk2.v0 v0Var = new wk2.v0(viewInflate, sVar.a());
            v0Var.f393116e = this.B;
            return v0Var;
        }
        if (i16 == 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.azd, parent, false);
            kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
            return new b4(viewInflate2);
        }
        if (i16 == 5) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.e28, parent, false);
            kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
            uk2.h1 h1Var = this.f383836w;
            return new wk2.p(viewInflate3, this.f383826m, this, h1Var != null ? h1Var.f373700h : null);
        }
        if (i16 != 10) {
            return new wk2.v0(new FrameLayout(context), sVar.a());
        }
        View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R.layout.e5s, parent, false);
        kotlin.jvm.internal.o.d(viewInflate4);
        s65.a1.h(viewInflate4, new v());
        return new t(viewInflate4);
    }

    @Override // c75.q0, androidx.recyclerview.widget.c2
    /* renamed from: y */
    public void onViewRecycled(c75.r0 holder) {
        zk2.o0 o0Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder instanceof b4 ? holder : null) != null) {
            b4 b4Var = (b4) holder;
            q2 q2Var = ((FinderLiveProductRecordView) ((oh5.n) b4Var.D).getValue()).countdownJob;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            h2 h2Var = b4Var.E;
            if (h2Var != null && (o0Var = h2Var.f445542d) != null) {
                o0Var.b(3);
            }
            ((FinderLiveShopPromoteContainer) ((oh5.n) b4Var.G).getValue()).getClass();
            m2.j("FinderLiveShopPromoteContainer", "recycled", null);
            b4Var.S = null;
        }
    }
}

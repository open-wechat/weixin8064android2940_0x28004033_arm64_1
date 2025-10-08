package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.uitl.IdUtil;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class q0 implements View.OnLongClickListener {

    /* renamed from: d */
    public final nx4.c f192125d;

    /* renamed from: e */
    public final tw4.n4 f192126e;

    /* renamed from: g */
    public View f192128g;

    /* renamed from: h */
    public o55.r f192129h;

    /* renamed from: i */
    public r55.r f192130i;

    /* renamed from: m */
    public r55.r f192131m;

    /* renamed from: s */
    public Object f192137s;

    /* renamed from: u */
    public final /* synthetic */ a0 f192139u;

    /* renamed from: n */
    public int f192132n = -1;

    /* renamed from: o */
    public int f192133o = -1;

    /* renamed from: p */
    public int f192134p = -1;

    /* renamed from: q */
    public long f192135q = 0;

    /* renamed from: r */
    public final ym.l f192136r = new k0(this);

    /* renamed from: t */
    public final PopupWindow.OnDismissListener f192138t = new o0(this);

    /* renamed from: f */
    public final p0 f192127f = new p0(this);

    public q0(a0 a0Var, nx4.c cVar) {
        this.f192139u = a0Var;
        this.f192125d = cVar;
        this.f192126e = new l0(this, a0Var);
    }

    public static void a(q0 q0Var, tw4.g4 g4Var, com.tencent.mm.storage.i8 i8Var, int i16, boolean z16) {
        rn0.q qVarU;
        int i17;
        nx4.c cVar = q0Var.f192125d;
        if (com.tencent.mm.storage.d3.z3(cVar.v()) || i8Var.w2() || com.tencent.mm.storage.d3.g4(cVar.v()) || i8Var.S0() == 5) {
            return;
        }
        if (i8Var.S0() == 1 || !(g4Var instanceof tw4.g4) || i8Var.getType() == 318767153) {
            return;
        }
        if (i8Var.getType() == 49 && ((qVarU = rn0.q.u(i8Var.X1())) == null || (i17 = qVarU.f347435i) == 6 || i17 == 38 || i17 == 39)) {
            return;
        }
        boolean z17 = (g4Var.findItem(116) == null && g4Var.findItem(TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER) == null) ? false : true;
        boolean z18 = g4Var.findItem(100) != null;
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = (ArrayList) g4Var.f367632d;
        Iterator it = arrayList.iterator();
        if ((!z17 && !z18) || ((i8Var.getType() == 34 && !z16) || i8Var.getType() == 3)) {
            g4Var.c(i16, 134, 0, cVar.g().getString(R.string.b4c), R.raw.icons_filled_bell_ring_on);
            return;
        }
        while (it.hasNext()) {
            MenuItem menuItem = (MenuItem) it.next();
            if (menuItem.getItemId() == 116) {
                tw4.h4 h4Var = new tw4.h4(cVar.g(), 134, i16);
                h4Var.f367656i = cVar.q().getString(R.string.b4c);
                h4Var.setIcon(R.raw.icons_filled_bell_ring_on);
                linkedList.add(menuItem);
                linkedList.add(h4Var);
            } else if (z18 && !z17 && menuItem.getItemId() == 100) {
                tw4.h4 h4Var2 = new tw4.h4(cVar.g(), 134, i16);
                h4Var2.f367656i = cVar.q().getString(R.string.b4c);
                h4Var2.setIcon(R.raw.icons_filled_bell_ring_on);
                linkedList.add(h4Var2);
                linkedList.add(menuItem);
            } else {
                linkedList.add(menuItem);
            }
        }
        arrayList.clear();
        arrayList.addAll(linkedList);
        linkedList.clear();
    }

    public static void b(q0 q0Var, tw4.g4 g4Var, com.tencent.mm.storage.i8 i8Var, gt gtVar) {
        oh5.l lVarC;
        MaterialModel materialModel;
        Object obj;
        com.tencent.mm.plugin.appbrand.service.m4 m4Var;
        q0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItem", "reportOpenMenuVisible: ", null);
        if (g4Var.findItem(171) == null || (lVarC = r60.g.f342738a.c(i8Var, true)) == null || (materialModel = (MaterialModel) lVarC.f319907d) == null || (obj = lVarC.f319908e) == null || (m4Var = (com.tencent.mm.plugin.appbrand.service.m4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m4.class)) == null) {
            return;
        }
        AppBrandOpenMaterialCollection appBrandOpenMaterialCollectionSa = ((ra1.p) m4Var).sa(materialModel);
        ta1.g gVar = (ta1.g) obj;
        gVar.toString();
        va1.f fVarA = va1.g.a(3L, gVar, appBrandOpenMaterialCollectionSa);
        fVarA.d();
        if (gtVar.f191143J == null) {
            gtVar.f191143J = new Bundle();
        }
        gtVar.f191143J.putString("key_session_id", fVarA.f380541l);
        gtVar.f191143J.putLong("key_scene_type", fVarA.a());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(com.tencent.mm.ui.chatting.viewitems.q0 r7, com.tencent.mm.storage.i8 r8) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.q0.c(com.tencent.mm.ui.chatting.viewitems.q0, com.tencent.mm.storage.i8):boolean");
    }

    public static void d(q0 q0Var, tw4.g4 g4Var, com.tencent.mm.storage.i8 i8Var, int i16) {
        MenuItem menuItem;
        rn0.q qVarU;
        q0Var.getClass();
        if (g4Var instanceof tw4.g4) {
            boolean zQ2 = i8Var.q2();
            nx4.c cVar = q0Var.f192125d;
            if (zQ2 && (qVarU = rn0.q.u(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()))) != null && qVarU.f347435i == 74) {
                return;
            }
            boolean z16 = (g4Var.findItem(116) == null && g4Var.findItem(TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER) == null) ? false : true;
            boolean z17 = g4Var.findItem(134) != null;
            LinkedList linkedList = new LinkedList();
            ArrayList arrayList = (ArrayList) g4Var.f367632d;
            Iterator it = arrayList.iterator();
            if (!z16 && !z17) {
                int iY = g4Var.y(100);
                if (g4Var.size() != 1 || iY == -1) {
                    g4Var.c(i16, 136, 0, cVar.g().getString(R.string.b3v), R.raw.icons_filled_quote);
                    return;
                } else {
                    g4Var.c(i16, 136, 0, cVar.g().getString(R.string.b3v), R.raw.icons_filled_quote);
                    g4Var.v((MenuItem) arrayList.remove(iY));
                    return;
                }
            }
            if (i8Var.L2() && (com.tencent.mm.storage.d3.d4(cVar.v()) || com.tencent.mm.storage.d3.g4(cVar.v()))) {
                g4Var.c(i16, 136, 0, cVar.g().getString(R.string.b3v), R.raw.icons_filled_quote);
                return;
            }
            if (i8Var.e3() && g4Var.findItem(165) != null) {
                int iY2 = g4Var.y(121);
                g4Var.c(i16, 136, 0, cVar.g().getString(R.string.b3v), R.raw.icons_filled_quote);
                if (iY2 < 0 || (menuItem = (MenuItem) arrayList.remove(g4Var.y(136))) == null) {
                    return;
                }
                arrayList.add(Math.min(iY2 + 1, arrayList.size() - 1), menuItem);
                return;
            }
            while (it.hasNext()) {
                MenuItem menuItem2 = (MenuItem) it.next();
                if (menuItem2.getItemId() == 116 && i8Var.getType() != 3) {
                    tw4.h4 h4Var = new tw4.h4(cVar.g(), 136, i16);
                    h4Var.f367656i = cVar.q().getString(R.string.b3v);
                    h4Var.setIcon(R.raw.icons_filled_quote);
                    linkedList.add(menuItem2);
                    linkedList.add(h4Var);
                } else if ((!z16 || i8Var.getType() == 3) && menuItem2.getItemId() == 134) {
                    tw4.h4 h4Var2 = new tw4.h4(cVar.g(), 136, i16);
                    h4Var2.f367656i = cVar.q().getString(R.string.b3v);
                    h4Var2.setIcon(R.raw.icons_filled_quote);
                    linkedList.add(h4Var2);
                    linkedList.add(menuItem2);
                } else {
                    linkedList.add(menuItem2);
                }
            }
            arrayList.clear();
            arrayList.addAll(linkedList);
            linkedList.clear();
        }
    }

    public static void e(q0 q0Var, tw4.g4 g4Var, com.tencent.mm.storage.i8 i8Var, int i16) {
        q0Var.getClass();
        if (g4Var instanceof tw4.g4) {
            LinkedList linkedList = new LinkedList();
            ArrayList arrayList = (ArrayList) g4Var.f367632d;
            Iterator it = arrayList.iterator();
            int size = arrayList.size();
            nx4.c cVar = q0Var.f192125d;
            if (size <= 3) {
                g4Var.c(i16, 100, 0, cVar.g().getString(R.string.b3p), R.raw.icons_filled_delete);
                return;
            }
            int i17 = 0;
            while (it.hasNext()) {
                MenuItem menuItem = (MenuItem) it.next();
                if (i17 == 3) {
                    tw4.h4 h4Var = new tw4.h4(cVar.g(), 100, i16);
                    h4Var.f367656i = cVar.q().getString(R.string.b3p);
                    h4Var.setIcon(R.raw.icons_filled_delete);
                    linkedList.add(h4Var);
                    linkedList.add(menuItem);
                } else {
                    linkedList.add(menuItem);
                }
                i17++;
            }
            arrayList.clear();
            arrayList.addAll(linkedList);
            linkedList.clear();
        }
    }

    public void f(View view) throws JSONException, Resources.NotFoundException {
        gt gtVar = (gt) view.getTag();
        if (gtVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItem", "open menu but tag is null", null);
            return;
        }
        this.f192127f.f192023d = gtVar;
        o55.r rVar = this.f192129h;
        if (rVar != null) {
            rVar.a();
            this.f192129h = null;
        }
        nx4.c cVar = this.f192125d;
        o55.r rVar2 = new o55.r(cVar.g());
        this.f192129h = rVar2;
        rVar2.C = true;
        rVar2.I = true;
        Object tag = view.getTag(R.id.nwp);
        this.f192137s = tag;
        if ((tag instanceof Boolean) && ((Boolean) tag).booleanValue()) {
            if (dw4.b.f216875a.g(true)) {
                o55.r rVar3 = this.f192129h;
                rVar3.Y = true;
                rVar3.Q = true;
            } else {
                o55.r rVar4 = this.f192129h;
                rVar4.Y = false;
                rVar4.Q = false;
            }
            this.f192129h.Z = true;
        }
        PopupWindow.OnDismissListener onDismissListener = this.f192138t;
        if (onDismissListener instanceof o0) {
            ((o0) onDismissListener).f191951d = gtVar;
        }
        this.f192129h.L = onDismissListener;
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItem", "openContextMenu[%s] left:%s, top:%s, width:%s, height:%s", IdUtil.INSTANCE.getName(view.getId()) + "@" + view.hashCode(), Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]), Integer.valueOf(view.getWidth()), Integer.valueOf(view.getHeight()));
        com.tencent.mm.storage.i8 i8Var = gtVar.f180291a;
        if (i8Var.T2() || i8Var.t2() || i8Var.a3()) {
            String strJ = (!com.tencent.mm.storage.d3.E4(i8Var.V0()) || i8Var.J0() == 1) ? i8Var.j() : nt0.g9.r(i8Var.j());
            if (i8Var.t2() || i8Var.T2()) {
                rn0.q qVarU = rn0.q.u(strJ);
                strJ = qVarU != null ? qVarU.f347423f : "";
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(strJ)) {
                return;
            }
            kj1.w wVarFa = ((kj1.y) ((kj1.x) bv4.n0.c(kj1.x.class))).fa(strJ);
            String str = wVarFa != null ? wVarFa.f290548a : null;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                this.f192129h.X = null;
            } else {
                o55.r rVar5 = this.f192129h;
                a0 a0Var = this.f192139u;
                a0Var.getClass();
                rVar5.X = new b0(a0Var, cVar, str);
            }
            this.f192139u.A(this.f192125d, i8Var, 1, !com.tencent.mm.sdk.platformtools.x8.K0(str), strJ, false, "65_" + nt0.kc.c(), 3, wVarFa);
        }
        int width = ((int) (view.getWidth() / 2.0f)) + iArr[0];
        int i16 = iArr[1];
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItem", "openContextMenu posX:%s, posY:%s", Integer.valueOf(width), Integer.valueOf(i16));
        o55.r rVar6 = this.f192129h;
        rVar6.f316748v = new n0(this, i8Var);
        rVar6.f(view, this.f192126e, this.f192127f, width, i16);
        cVar.L(false);
        cVar.R(false);
        cVar.f315275w = false;
        ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).db(4);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItem$LongClickListener", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (view.getTag(R.id.ohu) instanceof int[]) {
            f(view);
        } else {
            view.setOnTouchListener(new m0(this));
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/chatting/viewitems/ChattingItem$LongClickListener", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}

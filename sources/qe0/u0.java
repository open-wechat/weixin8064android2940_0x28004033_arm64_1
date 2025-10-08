package qe0;

import android.os.Bundle;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;

/* loaded from: classes3.dex */
public final class u0 extends androidx.lifecycle.c1 {

    /* renamed from: d */
    public final androidx.lifecycle.y f335952d;

    /* renamed from: e */
    public final HashMap f335953e;

    /* renamed from: f */
    public final HashMap f335954f;

    /* renamed from: g */
    public androidx.lifecycle.j0 f335955g;

    /* renamed from: h */
    public androidx.lifecycle.j0 f335956h;

    /* renamed from: i */
    public z f335957i;

    /* renamed from: m */
    public i2 f335958m;

    /* renamed from: n */
    public i2 f335959n;

    /* renamed from: o */
    public o f335960o;

    /* renamed from: p */
    public final kotlinx.coroutines.x0 f335961p;

    /* renamed from: q */
    public int f335962q;

    /* renamed from: r */
    public int f335963r;

    /* renamed from: s */
    public int f335964s;

    /* renamed from: t */
    public int f335965t;

    public u0(androidx.lifecycle.y owner) {
        kotlin.jvm.internal.o.g(owner, "owner");
        this.f335952d = owner;
        this.f335953e = new HashMap();
        this.f335954f = new HashMap();
        this.f335955g = new androidx.lifecycle.j0();
        this.f335956h = new androidx.lifecycle.j0();
        this.f335957i = new z();
        this.f335958m = h3.a(new ArrayList());
        this.f335959n = h3.a(new ArrayList());
        this.f335961p = kotlinx.coroutines.y0.b();
        K3();
    }

    public static final Object A3(u0 u0Var, ArrayList arrayList, Continuation continuation) {
        u0Var.getClass();
        m2.j("MicroMsg.ImproveEditPhotoStateModel", "emitEditaDataEvent: dataSize >> " + arrayList.size(), null);
        ((g3) u0Var.f335959n).emit(arrayList, continuation);
        uh5.a aVar = uh5.a.f373049d;
        return oh5.f0.f319900a;
    }

    public static final Object B3(u0 u0Var, ArrayList arrayList, Continuation continuation) {
        u0Var.getClass();
        m2.j("MicroMsg.ImproveEditPhotoStateModel", "emitEditEventData >> " + arrayList.size(), null);
        ((g3) u0Var.f335958m).emit(arrayList, continuation);
        uh5.a aVar = uh5.a.f373049d;
        return oh5.f0.f319900a;
    }

    public static /* synthetic */ void S3(u0 u0Var, int i16, Boolean bool, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            bool = null;
        }
        u0Var.R3(i16, bool);
    }

    public final void C3(gf0.k item, z0 mosaicType) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(mosaicType, "mosaicType");
        m2.j("MicroMsg.ImproveEditPhotoStateModel", "addMosaic >> ".concat(this.f335957i.b(mosaicType, item)), null);
        kotlinx.coroutines.l.d(this.f335961p, null, null, new f0(this, J3(new ArrayList()), null), 3, null);
    }

    public final void D3(p type, String str, int i16, int i17, String font) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(font, "font");
        if (str == null || str.length() == 0) {
            m2.s("MicroMsg.ImproveEditPhotoStateModel", "addText but text is nullOrEmpty", null);
            return;
        }
        z zVar = this.f335957i;
        zVar.getClass();
        String str2 = "TEXT_" + System.currentTimeMillis();
        m2.j("MicroMsg.ImproveEditPhotoDataModel", "addTextData >> type: " + type + ", editId: " + str2, null);
        LinkedList linkedList = zVar.f335988a;
        l lVar = l.f335905g;
        linkedList.add(new k(lVar, str2));
        zVar.f335993f.put(str2, new a1(lVar, type, str, i16, i17, font, null, null));
        m2.j("MicroMsg.ImproveEditPhotoStateModel", "addText >> " + type + ' ' + str2, null);
        kotlinx.coroutines.l.d(this.f335961p, null, null, new h0(this, J3(new ArrayList()), str2, null), 3, null);
    }

    public final boolean E3(int i16) {
        o oVar;
        androidx.lifecycle.j0 j0Var = (androidx.lifecycle.j0) this.f335953e.get(Integer.valueOf(i16));
        if (j0Var == null || (oVar = (o) j0Var.getValue()) == null) {
            return false;
        }
        return oVar.f335922b;
    }

    public final z0 F3() {
        z0 z0Var;
        y0 y0Var = (y0) this.f335956h.getValue();
        return (y0Var == null || (z0Var = y0Var.f335985a) == null) ? z0.f336001d : z0Var;
    }

    public final e G3() {
        e eVar;
        g gVar = (g) this.f335955g.getValue();
        return (gVar == null || (eVar = gVar.f335873a) == null) ? new e(h.f335878d, 0, 0, 6, null) : eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final qe0.j I3() {
        /*
            r5 = this;
            qe0.z r0 = r5.f335957i
            int r1 = r0.f335996i
            boolean r0 = r0.f335998k
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "emitRotateAndCropRestore >> "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r3 = ", "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            r3 = 0
            java.lang.String r4 = "MicroMsg.ImproveEditPhotoStateModel"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r3)
            if (r0 != 0) goto L3e
            if (r1 != 0) goto L3e
            qe0.z r0 = r5.f335957i
            qe0.d r0 = r0.d()
            if (r0 == 0) goto L3c
            qe0.z r0 = r5.f335957i
            qe0.d r0 = r0.d()
            kotlin.jvm.internal.o.d(r0)
            boolean r0 = r0.f335855e
            if (r0 == 0) goto L3c
            goto L3e
        L3c:
            r0 = 0
            goto L3f
        L3e:
            r0 = 1
        L3f:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = "BUNDLE_KEY_BOOLEAN_1"
            r1.putBoolean(r2, r0)
            qe0.j r0 = new qe0.j
            r2 = 3
            r0.<init>(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: qe0.u0.I3():qe0.j");
    }

    public final ArrayList J3(ArrayList editEventList) {
        kotlin.jvm.internal.o.g(editEventList, "editEventList");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(editEventList);
        if (this.f335957i.f335988a.size() == 1) {
            m2.j("MicroMsg.ImproveEditPhotoStateModel", "emit EVENT_UNDO_ENABLE true", null);
            Bundle bundle = new Bundle();
            bundle.putBoolean("BUNDLE_KEY_BOOLEAN_1", true);
            arrayList.add(new j(1, bundle));
        }
        if (this.f335957i.f335989b.size() != 0) {
            m2.j("MicroMsg.ImproveEditPhotoStateModel", "emit EVENT_FORWARD_ENABLE false", null);
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("BUNDLE_KEY_BOOLEAN_1", false);
            arrayList.add(new j(2, bundle2));
            this.f335957i.f335989b.clear();
        }
        return arrayList;
    }

    public final void K3() {
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0();
        HashMap map = this.f335953e;
        map.put(1, j0Var);
        map.put(2, new androidx.lifecycle.j0());
        map.put(3, new androidx.lifecycle.j0());
        map.put(4, new androidx.lifecycle.j0());
        map.put(5, new androidx.lifecycle.j0());
        map.put(6, new androidx.lifecycle.j0());
        this.f335954f.put(1, new androidx.lifecycle.j0());
    }

    public final void L3() {
        m2.j("MicroMsg.ImproveEditPhotoStateModel", "notifyCrop", null);
        z zVar = this.f335957i;
        if (zVar.f335998k) {
            return;
        }
        zVar.f335998k = true;
        kotlinx.coroutines.l.d(this.f335961p, null, null, new l0(this, null), 3, null);
    }

    public final void M3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new j(4, new Bundle()));
        kotlinx.coroutines.l.d(this.f335961p, null, null, new m0(this, arrayList, null), 3, null);
    }

    public final void N3(int i16, androidx.lifecycle.k0 observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        androidx.lifecycle.j0 j0Var = (androidx.lifecycle.j0) this.f335953e.get(Integer.valueOf(i16));
        if (j0Var == null) {
            return;
        }
        j0Var.observe(this.f335952d, observer);
    }

    public final void O3(int i16, androidx.lifecycle.k0 observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        androidx.lifecycle.j0 j0Var = (androidx.lifecycle.j0) this.f335954f.get(Integer.valueOf(i16));
        if (j0Var == null) {
            return;
        }
        j0Var.observe(this.f335952d, observer);
    }

    public final void P3(e doodleBean) {
        e eVar;
        kotlin.jvm.internal.o.g(doodleBean, "doodleBean");
        g gVar = (g) this.f335955g.getValue();
        if (gVar == null || (eVar = gVar.f335873a) == null) {
            eVar = new e(h.f335878d, 0, 0, 6, null);
        }
        this.f335955g.postValue(new g(doodleBean, eVar));
    }

    public final String Q3(gf0.f emojiItem, p handleType) {
        String str;
        kotlin.jvm.internal.o.g(emojiItem, "emojiItem");
        kotlin.jvm.internal.o.g(handleType, "handleType");
        String str2 = emojiItem.f237931x;
        boolean z16 = str2 != null && wk5.n0.y(str2, "EMOJI", false);
        kotlinx.coroutines.x0 x0Var = this.f335961p;
        if (z16) {
            m2.j("MicroMsg.ImproveEditPhotoStateModel", "updateEmojiOrTextItem >> emoji " + handleType, null);
            z zVar = this.f335957i;
            zVar.getClass();
            String str3 = "EMOJI_" + System.currentTimeMillis();
            m2.j("MicroMsg.ImproveEditPhotoDataModel", "addUpdateEmojiItem >> editId: " + emojiItem.f237931x + ' ' + handleType + ' ' + str3, null);
            LinkedList linkedList = zVar.f335988a;
            l lVar = l.f335906h;
            linkedList.add(new k(lVar, str3));
            HashMap map = zVar.f335994g;
            IEmojiInfo iEmojiInfo = emojiItem.f237916f;
            kotlin.jvm.internal.o.f(iEmojiInfo, "getEmojiInfo(...)");
            map.put(str3, new m(lVar, handleType, iEmojiInfo, emojiItem, emojiItem.f237931x));
            emojiItem.f237931x = str3;
            m2.j("MicroMsg.ImproveEditPhotoStateModel", "updateEmojiData ".concat(str3), null);
            kotlinx.coroutines.l.d(x0Var, null, null, new r0(this, J3(new ArrayList()), null), 3, null);
            return str3;
        }
        String str4 = emojiItem.f237931x;
        if (!(str4 != null && wk5.n0.y(str4, "TEXT", false))) {
            m2.e("MicroMsg.ImproveEditPhotoStateModel", "updateEmojiOrTextItem error >> " + emojiItem.f237931x, null);
            return null;
        }
        m2.j("MicroMsg.ImproveEditPhotoStateModel", "updateEmojiOrTextItem >> text " + handleType, null);
        gf0.p pVar = (gf0.p) emojiItem;
        z zVar2 = this.f335957i;
        zVar2.getClass();
        String str5 = "TEXT_" + System.currentTimeMillis();
        m2.j("MicroMsg.ImproveEditPhotoDataModel", "addEmojiUpdateItem >> " + handleType + " emojiItemEditId: " + pVar.f237931x + " currentId: " + str5, null);
        LinkedList linkedList2 = zVar2.f335988a;
        l lVar2 = l.f335905g;
        linkedList2.add(new k(lVar2, str5));
        HashMap map2 = zVar2.f335993f;
        String string = pVar.E.toString();
        int i16 = pVar.A;
        int i17 = pVar.B;
        w55.l lVar3 = pVar.F;
        if (lVar3 == null || (str = lVar3.f389089c) == null) {
            str = "";
        }
        map2.put(str5, new a1(lVar2, handleType, string, i16, i17, str, pVar, pVar.f237931x));
        pVar.f237931x = str5;
        m2.j("MicroMsg.ImproveEditPhotoStateModel", "updateText >> " + handleType + ", editId: " + pVar.f237931x + " newEditId: " + str5, null);
        kotlinx.coroutines.l.d(x0Var, null, null, new t0(this, J3(new ArrayList()), null), 3, null);
        return str5;
    }

    public final void R3(int i16, Boolean bool) {
        oh5.f0 f0Var;
        androidx.lifecycle.j0 j0Var = (androidx.lifecycle.j0) this.f335953e.get(Integer.valueOf(i16));
        if (j0Var == null) {
            return;
        }
        if (bool != null) {
            bool.booleanValue();
            j0Var.postValue(new o(i16, bool.booleanValue()));
            T3(bool.booleanValue(), i16);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            o oVar = (o) j0Var.getValue();
            boolean z16 = oVar != null ? oVar.f335922b : false;
            j0Var.postValue(new o(i16, !z16));
            T3(!z16, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void T3(boolean r6, int r7) {
        /*
            r5 = this;
            if (r6 == 0) goto L38
            qe0.o r0 = r5.f335960o
            if (r0 == 0) goto L32
            int r0 = r0.f335921a
            if (r7 == r0) goto L32
            java.util.HashMap r1 = r5.f335953e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Object r1 = r1.get(r2)
            androidx.lifecycle.j0 r1 = (androidx.lifecycle.j0) r1
            r2 = 0
            if (r1 == 0) goto L27
            java.lang.Object r3 = r1.getValue()
            qe0.o r3 = (qe0.o) r3
            if (r3 == 0) goto L27
            r4 = 1
            boolean r3 = r3.f335922b
            if (r3 != r4) goto L27
            goto L28
        L27:
            r4 = r2
        L28:
            if (r4 == 0) goto L32
            qe0.o r3 = new qe0.o
            r3.<init>(r0, r2)
            r1.postValue(r3)
        L32:
            qe0.o r0 = new qe0.o
            r0.<init>(r7, r6)
            goto L39
        L38:
            r0 = 0
        L39:
            r5.f335960o = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qe0.u0.T3(boolean, int):void");
    }

    public final void U3(z0 mosaicType, boolean z16) {
        z0 z0Var;
        kotlin.jvm.internal.o.g(mosaicType, "mosaicType");
        y0 y0Var = (y0) this.f335956h.getValue();
        if (y0Var == null || (z0Var = y0Var.f335985a) == null) {
            z0Var = z0.f336001d;
        }
        this.f335956h.postValue(new y0(mosaicType, z0Var, z16));
    }

    public final void V3(int i16, boolean z16) {
        oh5.f0 f0Var;
        androidx.lifecycle.j0 j0Var = (androidx.lifecycle.j0) this.f335954f.get(Integer.valueOf(i16));
        if (j0Var == null) {
            return;
        }
        c1 c1Var = (c1) j0Var.getValue();
        if (c1Var != null) {
            if (c1Var.f335851b != z16) {
                j0Var.postValue(new c1(i16, z16));
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            j0Var.postValue(new c1(i16, z16));
        }
    }
}

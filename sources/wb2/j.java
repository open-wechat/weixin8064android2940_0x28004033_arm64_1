package wb2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.n0;
import wq4.a62;
import wq4.g21;
import wq4.l52;
import wq4.rv1;
import wq4.sv1;

/* loaded from: classes3.dex */
public final class j extends g {

    /* renamed from: e */
    public final ArrayList f390325e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(a plugin, a62 guideData) {
        super(plugin, guideData);
        o.g(plugin, "plugin");
        o.g(guideData, "guideData");
        this.f390325e = new ArrayList();
    }

    @Override // wb2.g
    public boolean a() {
        ArrayList arrayList = this.f390325e;
        rv1 rv1Var = (rv1) n0.X(arrayList);
        boolean zM = m(rv1Var);
        StringBuilder sb6 = new StringBuilder("checkGuideShow: ret=");
        sb6.append(zM);
        sb6.append(", firstNoticeId=");
        sb6.append(rv1Var != null ? rv1Var.getString(4) : null);
        sb6.append(", size=");
        sb6.append(arrayList.size());
        m2.j(this.f390322d, sb6.toString(), null);
        return zM;
    }

    @Override // wb2.g
    public String e() {
        return "LiveNoticeGuide";
    }

    @Override // wb2.g
    public void i() {
        ArrayList arrayList = this.f390325e;
        rv1 rv1Var = (rv1) n0.X(arrayList);
        String str = this.f390322d;
        if (rv1Var == null) {
            m2.e(str, "onGuideShow: do not have notice, size=" + arrayList.size(), null);
        } else {
            if (!m(rv1Var)) {
                m2.e(str, "onGuideShow: notice is not valid", null);
                return;
            }
            m2.j(str, "onGuideShow: noticeId=" + rv1Var.getString(4), null);
            new xb2.d(this.f390319a, rv1Var).u();
        }
    }

    @Override // wb2.g
    public void j(g21 g21Var) {
        LinkedList list;
        Object next;
        LinkedList list2;
        LinkedList list3;
        if (g21Var == null || (list = g21Var.getList(15)) == null) {
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((l52) next).getInteger(0) == 30023) {
                    break;
                }
            }
        }
        l52 l52Var = (l52) next;
        if (l52Var != null) {
            sv1 sv1Var = new sv1();
            com.tencent.mm.protobuf.g byteString = l52Var.getByteString(1);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG == null) {
                sv1Var = null;
            } else {
                try {
                    sv1Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            ArrayList arrayList = this.f390325e;
            arrayList.clear();
            StringBuilder sb6 = new StringBuilder("onLiveMsg: update notice list, size=");
            sb6.append((sv1Var == null || (list3 = sv1Var.getList(0)) == null) ? null : Integer.valueOf(list3.size()));
            m2.j(this.f390322d, sb6.toString(), null);
            if (sv1Var == null || (list2 = sv1Var.getList(0)) == null) {
                return;
            }
            arrayList.addAll(list2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m(wq4.rv1 r11) {
        /*
            r10 = this;
            java.lang.String r0 = r10.f390322d
            r1 = 0
            r2 = 0
            if (r11 != 0) goto Lc
            java.lang.String r11 = "isValidNormalNotice: notice is null"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r11, r1)
            return r2
        Lc:
            com.tencent.mm.plugin.finder.feed.model.j1 r3 = com.tencent.mm.plugin.finder.feed.model.j1.f102216a
            wb2.a r4 = r10.f390319a
            y62.kt r4 = (y62.kt) r4
            tb2.e r4 = r4.b()
            java.lang.Class<zd2.v0> r5 = zd2.v0.class
            androidx.lifecycle.c1 r4 = r4.a(r5)
            zd2.v0 r4 = (zd2.v0) r4
            java.lang.String r4 = r4.f444185n
            r5 = 4
            java.lang.String r5 = r11.getString(r5)
            if (r5 != 0) goto L29
            java.lang.String r5 = ""
        L29:
            wq4.rv1 r3 = r3.e(r4, r5)
            if (r3 != 0) goto L30
            r3 = r11
        L30:
            r4 = 1
            int r5 = r3.getInteger(r4)
            r6 = 14
            r7 = 10
            if (r5 == 0) goto L56
            com.tencent.mm.protobuf.f r5 = r11.getCustom(r7)
            wq4.xu4 r5 = (wq4.xu4) r5
            if (r5 == 0) goto L4b
            boolean r5 = r5.getBoolean(r2)
            if (r5 != r4) goto L4b
            r5 = r4
            goto L4c
        L4b:
            r5 = r2
        L4c:
            if (r5 != 0) goto L56
            int r5 = r11.getInteger(r6)
            if (r5 != 0) goto L56
            r5 = r4
            goto L57
        L56:
            r5 = r2
        L57:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "isValidNormalNotice: cacheStatus="
            r8.<init>(r9)
            r8.append(r3)
            java.lang.String r3 = ", status="
            r8.append(r3)
            int r3 = r11.getInteger(r4)
            r8.append(r3)
            java.lang.String r3 = ", is_pay="
            r8.append(r3)
            com.tencent.mm.protobuf.f r3 = r11.getCustom(r7)
            wq4.xu4 r3 = (wq4.xu4) r3
            if (r3 == 0) goto L83
            boolean r2 = r3.getBoolean(r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            goto L84
        L83:
            r2 = r1
        L84:
            r8.append(r2)
            java.lang.String r2 = ", type="
            r8.append(r2)
            int r11 = r11.getInteger(r6)
            r8.append(r11)
            java.lang.String r11 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r11, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wb2.j.m(wq4.rv1):boolean");
    }
}

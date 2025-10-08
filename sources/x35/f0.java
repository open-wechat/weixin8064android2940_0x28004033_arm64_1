package x35;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.w4;
import com.tencent.mm.storage.aa;
import com.tencent.mm.storage.d3;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.b2;
import nt0.x1;
import p53.u0;

@cv4.b
/* loaded from: classes7.dex */
public final class f0 extends bv4.w implements w4 {

    /* renamed from: d */
    public final rj.l f419928d = new rj.l(50);

    /* renamed from: e */
    public WeakReference f419929e;

    public final void aa(String chatRoomName, int i16) {
        Object next;
        kotlin.jvm.internal.o.g(chatRoomName, "chatRoomName");
        u uVarFa = fa(chatRoomName);
        if (uVarFa != null) {
            Iterator it = uVarFa.b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((aa) next).D0() == i16) {
                        break;
                    }
                }
            }
            aa aaVar = (aa) next;
            if (aaVar != null) {
                aaVar.J0(true);
                aaVar.updateToDB(u.f419946d.a().L2(), true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void da(android.content.Context r18, int r19, com.tencent.mm.storage.aa r20, com.tencent.mm.storage.i8 r21) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r13 = r19
            r14 = r20
            r2 = r21
            java.lang.String r3 = "context"
            kotlin.jvm.internal.o.g(r1, r3)
            if (r13 == 0) goto Lb1
            r3 = 1
            r15 = 0
            if (r13 == r3) goto L59
            r3 = 2
            if (r13 == r3) goto L1a
        L18:
            r3 = r15
            goto L60
        L1a:
            if (r14 == 0) goto L51
            x35.q r16 = new x35.q
            java.lang.String r4 = r20.y0()
            wq4.s96 r2 = r20.F0()
            long r5 = r2.f409741f
            wq4.s96 r2 = r20.F0()
            int r7 = r2.f409742g
            wq4.s96 r2 = r20.F0()
            java.lang.String r8 = r2.f409744i
            java.lang.String r2 = "MsgUserName"
            kotlin.jvm.internal.o.f(r8, r2)
            wq4.s96 r2 = r20.F0()
            java.lang.String r9 = r2.f409743h
            java.lang.String r2 = "MsgSummary"
            kotlin.jvm.internal.o.f(r9, r2)
            r10 = 0
            r11 = 0
            r12 = 0
            r2 = r16
            r3 = r19
            r2.<init>(r3, r4, r5, r7, r8, r9, r10, r11, r12)
            r3 = r16
            goto L60
        L51:
            if (r2 == 0) goto L18
            x35.q r3 = new x35.q
            r3.<init>(r13, r2)
            goto L60
        L59:
            if (r2 == 0) goto L18
            x35.q r3 = new x35.q
            r3.<init>(r13, r2)
        L60:
            if (r3 != 0) goto L63
            return
        L63:
            x35.d0 r2 = new x35.d0
            r2.<init>(r0, r13, r14, r1)
            com.tencent.mm.modelbase.s1 r4 = rg0.j1.d()
            java.lang.String r5 = "getNetSceneQueue(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            boolean r5 = r1 instanceof androidx.lifecycle.y
            if (r5 == 0) goto L78
            r15 = r1
            androidx.lifecycle.y r15 = (androidx.lifecycle.y) r15
        L78:
            if (r15 == 0) goto L82
            int r5 = r3.getType()
            r4.q(r5, r15, r2)
            goto L89
        L82:
            int r5 = r3.getType()
            r4.a(r5, r2)
        L89:
            r4.g(r3)
            r4 = 2131756169(0x7f100489, float:1.9143238E38)
            java.lang.String r5 = r1.getString(r4)
            r6 = 3
            java.lang.String r4 = r1.getString(r4)
            r7 = 0
            r8 = 1
            x35.e0 r9 = new x35.e0
            r9.<init>(r3, r2)
            r1 = r18
            r2 = r5
            r3 = r6
            r5 = r7
            r6 = r8
            r7 = r9
            com.tencent.mm.ui.widget.dialog.r3 r1 = tw4.e1.O(r1, r2, r3, r4, r5, r6, r7)
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r1)
            r0.f419929e = r2
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x35.f0.da(android.content.Context, int, com.tencent.mm.storage.aa, com.tencent.mm.storage.i8):void");
    }

    public final u fa(String str) {
        if (str == null) {
            return null;
        }
        rj.l lVar = this.f419928d;
        u uVar = (u) lVar.get(str);
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u(str);
        lVar.put(str, uVar2);
        return uVar2;
    }

    public final String ga(String str, String str2) {
        if (str == null || str2 == null) {
            return "";
        }
        if (d3.E4(str)) {
            String strS = b2.s(str, str2, true);
            kotlin.jvm.internal.o.d(strS);
            return strS;
        }
        ((o53.a) ((u0) n0.c(u0.class))).getClass();
        String strC = x1.c(str2);
        kotlin.jvm.internal.o.d(strC);
        return strC;
    }

    public final String ma(String userName, String nickName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        return "<_wc_custom_link_ href='weixin://contacts/profile/" + userName + "'>" + nickName + "</_wc_custom_link_>";
    }

    public List sa(String str) {
        List listB;
        if (str == null) {
            return new LinkedList();
        }
        LinkedList linkedList = new LinkedList();
        u uVarFa = fa(str);
        if (uVarFa != null && (listB = uVarFa.b()) != null) {
            linkedList.addAll(listB);
        }
        return linkedList;
    }
}

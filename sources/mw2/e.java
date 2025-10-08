package mw2;

import bv4.n0;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.commlib.i;
import com.tencent.mm.sdk.platformtools.k2;
import dw2.b0;
import dw2.e0;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ow2.h;
import vv2.h5;
import vv2.m;
import vv2.z;

@cv4.b
/* loaded from: classes7.dex */
public final class e extends w implements b0 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f307390d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f307391e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f307392f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f307393g;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void aa() {
        /*
            r8 = this;
            vv2.m r0 = com.tencent.mm.plugin.game.commlib.i.h()
            r1 = 0
            if (r0 == 0) goto L78
            java.util.LinkedList r2 = r0.f386602e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L16
            boolean r5 = r2.isEmpty()
            if (r5 == 0) goto L14
            goto L16
        L14:
            r5 = r3
            goto L17
        L16:
            r5 = r4
        L17:
            if (r5 == 0) goto L29
            java.util.LinkedList r0 = r0.f386601d
            if (r0 == 0) goto L26
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L24
            goto L26
        L24:
            r0 = r3
            goto L27
        L26:
            r0 = r4
        L27:
            if (r0 != 0) goto L2b
        L29:
            r8.f307393g = r4
        L2b:
            if (r2 == 0) goto L52
            java.util.Iterator r0 = r2.iterator()
        L31:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L4b
            java.lang.Object r5 = r0.next()
            r6 = r5
            vv2.h5 r6 = (vv2.h5) r6
            if (r6 == 0) goto L47
            int r6 = r6.f386467d
            r7 = 2
            if (r6 != r7) goto L47
            r6 = r4
            goto L48
        L47:
            r6 = r3
        L48:
            if (r6 == 0) goto L31
            goto L4c
        L4b:
            r5 = r1
        L4c:
            vv2.h5 r5 = (vv2.h5) r5
            if (r5 == 0) goto L52
            r8.f307390d = r4
        L52:
            if (r2 == 0) goto L78
            java.util.Iterator r0 = r2.iterator()
        L58:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L71
            java.lang.Object r2 = r0.next()
            r5 = r2
            vv2.h5 r5 = (vv2.h5) r5
            if (r5 == 0) goto L6d
            int r5 = r5.f386467d
            if (r5 != r4) goto L6d
            r5 = r4
            goto L6e
        L6d:
            r5 = r3
        L6e:
            if (r5 == 0) goto L58
            goto L72
        L71:
            r2 = r1
        L72:
            vv2.h5 r2 = (vv2.h5) r2
            if (r2 == 0) goto L78
            r8.f307391e = r4
        L78:
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r0 = com.tencent.mm.plugin.game.commlib.i.e()
            if (r0 == 0) goto L87
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r0 = com.tencent.mm.plugin.game.commlib.i.f130976a
            vv2.l1 r0 = r0.GameLifeSetting
            if (r0 == 0) goto L8a
            vv2.e0 r1 = r0.f386578m
            goto L8a
        L87:
            com.tencent.mm.plugin.game.commlib.i.s()
        L8a:
            if (r1 == 0) goto L90
            boolean r0 = r1.f386354d
            r8.f307392f = r0
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mw2.e.aa():void");
    }

    public final String da(String str, int i16) {
        ew2.c cVar;
        LinkedList linkedList;
        Object next;
        LinkedList linkedList2;
        Object obj = null;
        if (str == null || (cVar = ((ow2.e) ((h) ((e0) n0.c(e0.class))).da(str)).field_extInfo) == null || (cVar.f224369d & (1 << (i16 - 1))) == 0) {
            return null;
        }
        m mVarH = i.h();
        if (mVarH != null && (linkedList = mVarH.f386602e) != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((h5) next).f386467d == i16) {
                    break;
                }
            }
            h5 h5Var = (h5) next;
            if (h5Var != null && (linkedList2 = h5Var.f386468e) != null) {
                Iterator it5 = linkedList2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next2 = it5.next();
                    if (o.b(((z) next2).f386926d, k2.d())) {
                        obj = next2;
                        break;
                    }
                }
                z zVar = (z) obj;
                if (zVar != null) {
                    return zVar.f386927e;
                }
            }
        }
        return is4.a.r(com.tencent.mm.sdk.platformtools.i.a(), R.string.fqh);
    }
}

package h62;

import android.graphics.Bitmap;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import kotlinx.coroutines.p1;
import ph5.c0;
import wq4.m22;
import wq4.n22;
import wq4.on;
import wq4.qe0;
import wq4.se0;
import wq4.ux3;
import wq4.ve0;
import zd2.x0;

/* loaded from: classes13.dex */
public final class g extends zd2.e {

    /* renamed from: u */
    public static final a f259258u = new a(null);

    /* renamed from: f */
    public volatile boolean f259259f;

    /* renamed from: g */
    public qe0 f259260g;

    /* renamed from: h */
    public Bitmap f259261h;

    /* renamed from: i */
    public float f259262i;

    /* renamed from: m */
    public float f259263m;

    /* renamed from: n */
    public float f259264n;

    /* renamed from: o */
    public final h2 f259265o;

    /* renamed from: p */
    public m22 f259266p;

    /* renamed from: q */
    public n22 f259267q;

    /* renamed from: r */
    public final oh5.g f259268r;

    /* renamed from: s */
    public final oh5.g f259269s;

    /* renamed from: t */
    public final h2 f259270t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f259262i = 1.0f;
        this.f259263m = 0.5f;
        this.f259264n = 0.3f;
        zk5.u uVar = zk5.u.DROP_OLDEST;
        this.f259265o = q2.a(0, 1, uVar);
        this.f259268r = oh5.h.a(e.f259256d);
        this.f259269s = oh5.h.a(f.f259257d);
        this.f259270t = q2.a(0, 1, uVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:341:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:576:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x085f  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x08ea  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0923  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0929  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x093c  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0947  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x094c  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0955  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x095a  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0993  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x09a9  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x09b1  */
    /* JADX WARN: Removed duplicated region for block: B:666:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:379:0x020d -> B:380:0x0232). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:381:0x0259 -> B:382:0x027b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:518:0x05de -> B:519:0x05f2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:520:0x061c -> B:521:0x0639). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:586:0x07ec -> B:587:0x0802). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:588:0x0822 -> B:589:0x084c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object A3(h62.g r40, java.lang.String r41, java.util.LinkedList r42, java.util.Map r43, y52.j r44, kotlin.coroutines.Continuation r45) {
        /*
            Method dump skipped, instructions count: 2587
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h62.g.A3(h62.g, java.lang.String, java.util.LinkedList, java.util.Map, y52.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static LinkedList F3(g gVar, boolean z16, int i16, Object obj) {
        LinkedList<ux3> list;
        if ((i16 & 1) != 0) {
            gVar.getClass();
            z16 = false;
        }
        m22 m22Var = gVar.f259266p;
        LinkedList linkedList = null;
        if (m22Var != null && (list = m22Var.getList(0)) != null) {
            for (ux3 ux3Var : list) {
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                ux3 ux3Var2 = new ux3();
                byte[] byteArray = ux3Var.toByteArray();
                if (byteArray != null) {
                    try {
                        ux3Var2.parseFrom(byteArray);
                    } catch (Exception e16) {
                        m2.m("safeParser", "", e16);
                    }
                }
                linkedList.add(ux3Var2);
            }
        }
        if (linkedList == null) {
            linkedList = new LinkedList();
        }
        if (z16) {
            ux3 ux3Var3 = new ux3();
            ux3Var3.set(0, "");
            linkedList.add(0, ux3Var3);
        }
        return linkedList;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B3() {
        /*
            r7 = this;
            boolean r0 = r7.G3()
            if (r0 == 0) goto Lcf
            java.lang.Class<zd2.v0> r0 = zd2.v0.class
            androidx.lifecycle.c1 r0 = r7.business(r0)
            zd2.v0 r0 = (zd2.v0) r0
            long r0 = r0.H1
            r2 = 512(0x200, double:2.53E-321)
            boolean r2 = ah0.v.z(r0, r2)
            r3 = 1
            r2 = r2 ^ r3
            r4 = 256(0x100, double:1.265E-321)
            boolean r4 = ah0.v.z(r0, r4)
            r4 = r4 ^ r3
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "checkDropSticker flag:"
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r0 = ",dropPic:"
            r5.append(r0)
            r5.append(r2)
            java.lang.String r0 = ",dropText:"
            r5.append(r0)
            r5.append(r4)
            r0 = 33
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            java.lang.String r1 = "Finder.LiveAnchorStickerSlice"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r5)
            r0 = 0
            if (r2 == 0) goto L82
            wq4.qe0 r1 = r7.f259260g
            if (r1 == 0) goto L62
            java.util.LinkedList r1 = r1.f408221e
            if (r1 == 0) goto L62
            java.lang.Object r1 = ph5.n0.X(r1)
            wq4.se0 r1 = (wq4.se0) r1
            if (r1 == 0) goto L62
            wq4.on r1 = r1.f409834p
            if (r1 == 0) goto L62
            java.lang.String r1 = r1.f406681d
            goto L63
        L62:
            r1 = r5
        L63:
            if (r1 == 0) goto L6e
            int r2 = r1.length()
            if (r2 != 0) goto L6c
            goto L6e
        L6c:
            r2 = r0
            goto L6f
        L6e:
            r2 = r3
        L6f:
            if (r2 != 0) goto L82
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
            wq4.xd1 r6 = new wq4.xd1
            r6.<init>()
            r6.set(r0, r1)
            r2.add(r6)
            goto L83
        L82:
            r2 = r5
        L83:
            if (r4 == 0) goto Lbc
            wq4.qe0 r1 = r7.f259260g
            if (r1 == 0) goto L9b
            java.util.LinkedList r1 = r1.f408220d
            if (r1 == 0) goto L9b
            java.lang.Object r1 = ph5.n0.X(r1)
            wq4.ve0 r1 = (wq4.ve0) r1
            if (r1 == 0) goto L9b
            wq4.on r1 = r1.f412444s
            if (r1 == 0) goto L9b
            java.lang.String r5 = r1.f406681d
        L9b:
            if (r5 == 0) goto La6
            int r1 = r5.length()
            if (r1 != 0) goto La4
            goto La6
        La4:
            r1 = r0
            goto La7
        La6:
            r1 = r3
        La7:
            if (r1 != 0) goto Lbc
            if (r2 != 0) goto Lb1
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            r2 = r1
        Lb1:
            wq4.xd1 r1 = new wq4.xd1
            r1.<init>()
            r1.set(r0, r5)
            r2.add(r1)
        Lbc:
            if (r2 == 0) goto Lc6
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto Lc5
            goto Lc6
        Lc5:
            r3 = r0
        Lc6:
            if (r3 != 0) goto Lcf
            kotlinx.coroutines.flow.h2 r0 = r7.f259270t
            kotlinx.coroutines.flow.p2 r0 = (kotlinx.coroutines.flow.p2) r0
            r0.e(r2)
        Lcf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h62.g.B3():void");
    }

    public final Map C3() {
        return (Map) ((oh5.n) this.f259268r).getValue();
    }

    public final File D3(String stickerId) {
        String str;
        r6 r6Var;
        kotlin.jvm.internal.o.g(stickerId, "stickerId");
        z52.n nVar = (z52.n) C3().get(stickerId);
        if (nVar == null || (str = nVar.field_path) == null) {
            m2.e("Finder.LiveAnchorStickerSlice", "getStickerBubbleFile stickerId:" + stickerId + " but file path is null!", null);
        } else {
            r6 r6Var2 = new r6(z7.a(str));
            if (r6Var2.w()) {
                r6[] r6VarArrE = r6Var2.E();
                r6Var = r6VarArrE != null ? (r6) ph5.z.L(r6VarArrE) : null;
            } else {
                r6Var = r6Var2;
            }
            Boolean boolValueOf = r6Var != null ? Boolean.valueOf(r6Var.m()) : null;
            StringBuilder sb6 = new StringBuilder("getStickerBubbleFile stickerId:");
            sb6.append(stickerId);
            sb6.append(" file isDirectory:");
            sb6.append(r6Var2.w());
            sb6.append(", path:");
            sb6.append(r6Var != null ? r6Var.o() : null);
            sb6.append(",exists:");
            sb6.append(boolValueOf);
            m2.j("Finder.LiveAnchorStickerSlice", sb6.toString(), null);
            if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE)) {
                return new File(w6.i(r6Var.t(), false));
            }
        }
        return null;
    }

    public final Map E3() {
        return (Map) ((oh5.n) this.f259269s).getValue();
    }

    public final boolean G3() {
        qe0 qe0Var = this.f259260g;
        LinkedList linkedList = qe0Var != null ? qe0Var.f408220d : null;
        if (linkedList == null || linkedList.isEmpty()) {
            qe0 qe0Var2 = this.f259260g;
            LinkedList linkedList2 = qe0Var2 != null ? qe0Var2.f408221e : null;
            if (linkedList2 == null || linkedList2.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public final void I3() {
        if (this.f259259f) {
            return;
        }
        this.f259259f = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C3().clear();
        ((dd2.x) ((oh5.n) ((v4) n0.c(v4.class)).A).getValue()).R0();
        Iterator it = ((ArrayList) ((dd2.x) ((oh5.n) ((v4) n0.c(v4.class)).A).getValue()).O0()).iterator();
        int i16 = 0;
        int i17 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            z52.n nVar = (z52.n) next;
            Map mapC3 = C3();
            kotlin.jvm.internal.o.f(mapC3, "<get-stickerBubbleCache>(...)");
            mapC3.put(nVar.field_id, nVar);
            m2.j("Finder.LiveAnchorStickerSlice", "prepareStickerCache stickerBubbleCache_" + i17 + ",id:" + nVar.field_id + ",md5:" + nVar.field_md5 + ",path:" + nVar.field_path, null);
            i17 = i18;
        }
        E3().clear();
        ((dd2.y) ((oh5.n) ((v4) n0.c(v4.class)).B).getValue()).R0();
        Iterator it5 = ((ArrayList) ((dd2.y) ((oh5.n) ((v4) n0.c(v4.class)).B).getValue()).O0()).iterator();
        while (it5.hasNext()) {
            Object next2 = it5.next();
            int i19 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            z52.n nVar2 = (z52.n) next2;
            Map mapE3 = E3();
            kotlin.jvm.internal.o.f(mapE3, "<get-stickerFontCache>(...)");
            mapE3.put(nVar2.field_id, nVar2);
            m2.j("Finder.LiveAnchorStickerSlice", "prepareStickerCache stickerFontCache" + i16 + ",id:" + nVar2.field_id + ",md5:" + nVar2.field_md5 + ",path:" + nVar2.field_path, null);
            i16 = i19;
        }
        m2.j("Finder.LiveAnchorStickerSlice", "prepareStickerCache time cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
    }

    public final void J3(String source, qe0 qe0Var, boolean z16) {
        LinkedList linkedList;
        se0 se0Var;
        LinkedList linkedList2;
        se0 se0Var2;
        on onVar;
        LinkedList linkedList3;
        ve0 ve0Var;
        LinkedList linkedList4;
        ve0 ve0Var2;
        on onVar2;
        LinkedList linkedList5;
        LinkedList linkedList6;
        kotlin.jvm.internal.o.g(source, "source");
        if (z16) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(((x0) business(x0.class)).f444317q.getLong(0));
            sb6.append('_');
            sb6.append(SystemClock.elapsedRealtime());
            sb6.append('_');
            String string = sb6.toString();
            if (qe0Var != null && (linkedList6 = qe0Var.f408220d) != null) {
                int i16 = 0;
                for (Object obj : linkedList6) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        c0.p();
                        throw null;
                    }
                    ve0 ve0Var3 = (ve0) obj;
                    if (ve0Var3.f412444s == null) {
                        ve0Var3.f412444s = new on();
                    }
                    ve0Var3.f412444s.f406681d = string + MimeTypes.BASE_TYPE_TEXT + i16;
                    i16 = i17;
                }
            }
            if (qe0Var != null && (linkedList5 = qe0Var.f408221e) != null) {
                int i18 = 0;
                for (Object obj2 : linkedList5) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        c0.p();
                        throw null;
                    }
                    se0 se0Var3 = (se0) obj2;
                    if (se0Var3.f409834p == null) {
                        se0Var3.f409834p = new on();
                    }
                    se0Var3.f409834p.f406681d = string + "picture" + i18;
                    i18 = i19;
                }
            }
        } else {
            if (qe0Var != null && (linkedList3 = qe0Var.f408220d) != null && (ve0Var = (ve0) ph5.n0.X(linkedList3)) != null) {
                if (ve0Var.f412444s == null) {
                    ve0Var.f412444s = new on();
                }
                on onVar3 = ve0Var.f412444s;
                qe0 qe0Var2 = this.f259260g;
                onVar3.f406681d = (qe0Var2 == null || (linkedList4 = qe0Var2.f408220d) == null || (ve0Var2 = (ve0) ph5.n0.X(linkedList4)) == null || (onVar2 = ve0Var2.f412444s) == null) ? null : onVar2.f406681d;
            }
            if (qe0Var != null && (linkedList = qe0Var.f408221e) != null && (se0Var = (se0) ph5.n0.X(linkedList)) != null) {
                if (se0Var.f409834p == null) {
                    se0Var.f409834p = new on();
                }
                on onVar4 = se0Var.f409834p;
                qe0 qe0Var3 = this.f259260g;
                onVar4.f406681d = (qe0Var3 == null || (linkedList2 = qe0Var3.f408221e) == null || (se0Var2 = (se0) ph5.n0.X(linkedList2)) == null || (onVar = se0Var2.f409834p) == null) ? null : onVar.f406681d;
            }
        }
        this.f259260g = qe0Var;
        M3(qe0Var);
        StringBuilder sb7 = new StringBuilder();
        sb7.append(source);
        sb7.append(" saveRestoreData ");
        sb7.append(qe0Var != null ? qe0Var.hashCode() : 0);
        sb7.append(",updateStickerId:");
        sb7.append(z16);
        sb7.append(",content:");
        sb7.append(f259258u.b(qe0Var));
        m2.j("Finder.LiveAnchorStickerSlice", sb7.toString(), null);
    }

    public final void K3(m22 m22Var) {
        m2.j("Finder.LiveAnchorStickerSlice", "set stickerBubbleInfo:".concat(f259258u.c(m22Var != null ? m22Var.getList(0) : null)), null);
        this.f259266p = m22Var;
        if (m22Var != null) {
            kotlinx.coroutines.l.d(this.f443727d.f363005i, p1.f293216c, null, new b(this, m22Var, null), 2, null);
        }
    }

    public final void L3(n22 n22Var) {
        m2.j("Finder.LiveAnchorStickerSlice", "set stickerFontInfo:".concat(f259258u.c(n22Var != null ? n22Var.getList(0) : null)), null);
        this.f259267q = n22Var;
        if (n22Var != null) {
            kotlinx.coroutines.l.d(this.f443727d.f363005i, p1.f293216c, null, new c(this, n22Var, null), 2, null);
        }
    }

    public final void M3(qe0 qe0Var) {
        LinkedList linkedList;
        ve0 ve0Var;
        if (qe0Var == null || (linkedList = qe0Var.f408220d) == null || (ve0Var = (ve0) ph5.n0.X(linkedList)) == null) {
            return;
        }
        float f16 = ve0Var.f412432d;
        m2.j("Finder.LiveAnchorStickerSlice", "editorPivotX:" + f16 + ",editorPivotY:" + this.f259264n, null);
        this.f259263m = f16;
        float f17 = ve0Var.f412433e;
        m2.j("Finder.LiveAnchorStickerSlice", "editorPivotX:" + this.f259263m + ",editorPivotY:" + f17, null);
        this.f259264n = f17;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        K3(null);
        L3(null);
        Bitmap bitmap = this.f259261h;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f259261h = null;
        this.f259262i = 1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ((dd2.x) ((oh5.n) ((v4) n0.c(v4.class)).A).getValue()).S0();
        ((dd2.y) ((oh5.n) ((v4) n0.c(v4.class)).B).getValue()).S0();
        m2.j("Finder.LiveAnchorStickerSlice", "saveStickerCache time cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
        C3().clear();
        E3().clear();
        this.f259259f = false;
    }
}

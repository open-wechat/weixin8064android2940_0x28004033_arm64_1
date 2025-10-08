package x14;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import nt0.kc;
import v14.v;
import v14.w;
import wq4.d26;
import wq4.k16;
import wq4.l16;

/* loaded from: classes4.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l16 f419417d;

    public h(l16 l16Var) {
        this.f419417d = l16Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k16 k16VarG = l.f419421d.g(this.f419417d);
        long j16 = k16VarG.f402803d;
        e24.j jVarS0 = w.f377876t.i().S0(j16);
        if (jVarS0 == null) {
            return;
        }
        d26 d26Var = new d26();
        try {
            d26Var.parseFrom(jVarS0.field_attrBuf);
        } catch (Exception unused) {
        }
        boolean zK0 = x8.K0(k16VarG.f402809m);
        LinkedList BubbleList = d26Var.f396996p;
        LinkedList CommentList = d26Var.f396994n;
        Object obj = null;
        boolean z16 = false;
        if (zK0) {
            if (k16VarG.f402813q != 0) {
                o.f(BubbleList, "BubbleList");
                Iterator it = BubbleList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((k16) next).f402813q == k16VarG.f402813q) {
                        obj = next;
                        break;
                    }
                }
                if (((k16) obj) == null) {
                    BubbleList.add(k16VarG);
                }
            } else {
                BubbleList.add(k16VarG);
            }
            z16 = true;
        } else {
            if (k16VarG.f402813q != 0) {
                o.f(CommentList, "CommentList");
                Iterator it5 = CommentList.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next2 = it5.next();
                    if (((k16) next2).f402813q == k16VarG.f402813q) {
                        obj = next2;
                        break;
                    }
                }
                if (((k16) obj) == null) {
                    CommentList.add(k16VarG);
                }
            } else {
                CommentList.add(k16VarG);
            }
            z16 = true;
        }
        if (z16) {
            d26Var.f396993m = CommentList.size();
            d26Var.f396995o = BubbleList.size();
            try {
                jVarS0.field_attrBuf = d26Var.toByteArray();
            } catch (Exception unused2) {
            }
            v vVar = w.f377876t;
            vVar.i().update(j16, jVarS0);
            String str = jVarS0.field_userName;
            if (str != null) {
                e24.f fVarX0 = vVar.g().x0(str);
                fVarX0.field_interactTime = kc.a();
                vVar.g().g1(fVarX0);
            }
        }
    }
}

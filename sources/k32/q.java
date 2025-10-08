package k32;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderPersonalizedUpdateEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import pp2.f5;
import pp2.g8;
import wq4.iu2;
import wq4.ns0;
import wq4.va2;

/* loaded from: classes2.dex */
public final class q extends u0 {

    /* renamed from: e */
    public static final q f286040e = new q();

    /* renamed from: f */
    public static final String f286041f = "Finder.FinderModPersonalizedSetting";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        va2 cmdBufItem = (va2) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 18;
    }

    @Override // k32.u0
    public String p() {
        return f286041f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        iu2 iu2Var;
        iu2 iu2Var2;
        va2 cmdBufItem = (va2) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        int integer = cmdRef.getInteger(1);
        m2.j(f286041f, "opType=" + cmdBufItem.getInteger(0) + " scene=" + cmdBufItem.getInteger(1) + " retCode:" + integer, null);
        if (integer != -1) {
            if (cmdBufItem.getInteger(1) != 3 && cmdBufItem.getInteger(1) != 4) {
                if (cmdBufItem.getInteger(1) == 1) {
                    if (cmdBufItem.getInteger(0) == 1) {
                        ah0.v.V(n.f286032d);
                    }
                    new FinderPersonalizedUpdateEvent().e();
                    return;
                }
                return;
            }
            if (cmdBufItem.getInteger(0) == 0) {
                k12.b bVar = k12.b.f285577e;
                q12.f fVar = new q12.f();
                if (cmdBufItem.getInteger(1) == 3) {
                    iu2 iu2Var3 = (iu2) fVar.d().getCustom(17);
                    if (iu2Var3 != null) {
                        iu2Var3.set(2, Boolean.FALSE);
                    }
                } else if (cmdBufItem.getInteger(1) == 4 && (iu2Var2 = (iu2) fVar.d().getCustom(17)) != null) {
                    iu2Var2.set(3, Boolean.FALSE);
                }
                bVar.B0(fVar, q12.j.B);
                return;
            }
            k12.b bVar2 = k12.b.f285577e;
            q12.f fVar2 = new q12.f();
            if (cmdBufItem.getInteger(1) == 3) {
                iu2 iu2Var4 = (iu2) fVar2.d().getCustom(17);
                if (iu2Var4 != null) {
                    iu2Var4.set(2, Boolean.TRUE);
                }
            } else if (cmdBufItem.getInteger(1) == 4 && (iu2Var = (iu2) fVar2.d().getCustom(17)) != null) {
                iu2Var.set(3, Boolean.TRUE);
            }
            bVar2.B0(fVar2, q12.j.B);
        }
    }

    public final void s(Context context, DataBuffer dataList, di5.a onRemove) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        kotlin.jvm.internal.o.g(onRemove, "onRemove");
        boolean zA = j42.e.a();
        String str = f286041f;
        if (zA) {
            if (ah0.v.a0(dataList, o.f286036d)) {
                onRemove.invoke();
                int i16 = c4.f198366n;
                b4 b4Var = new b4(context);
                b4Var.f198353c = context.getString(R.string.eso);
                b4Var.b(R.raw.toast_ok);
                b4Var.c();
            }
            m2.e(str, "openPersonalizedSetting: personalized recommend video is opened", null);
            return;
        }
        m2.e(str, "openPersonalizedSetting", null);
        ((f5) bv4.n0.c(f5.class)).getClass();
        g8.b(b32.r.f11603a, true, 1, null, 4, null);
        k12.b bVar = k12.b.f285577e;
        q12.f fVar = new q12.f();
        if (((iu2) fVar.d().getCustom(17)) == null) {
            fVar.d().set(17, new iu2());
        }
        iu2 iu2Var = (iu2) fVar.d().getCustom(17);
        if (iu2Var != null) {
            iu2Var.set(0, Boolean.TRUE);
        }
        bVar.B0(fVar, q12.j.f332242x);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[LOOP:0: B:65:0x0029->B:107:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean t(android.content.Context r18, com.tencent.mm.view.RefreshLoadMoreLayout r19, com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer r20, java.lang.Integer r21, int r22) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k32.q.t(android.content.Context, com.tencent.mm.view.RefreshLoadMoreLayout, com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer, java.lang.Integer, int):boolean");
    }
}

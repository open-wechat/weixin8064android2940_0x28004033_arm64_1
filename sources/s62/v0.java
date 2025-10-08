package s62;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.LinkedList;
import qb2.nc;
import wq4.ck1;
import wq4.xa1;

/* loaded from: classes.dex */
public final class v0 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352242c;

    /* renamed from: d, reason: collision with root package name */
    public int f352243d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352242c = "LiveNoticeTriggerProgressInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        Context context;
        kotlin.jvm.internal.o.g(msgList, "msgList");
        ck1 ck1Var = new ck1();
        xa1 xa1Var = (xa1) ph5.n0.X(msgList);
        if (xa1Var != null) {
            if (!(xa1Var.getByteString(4) != null)) {
                xa1Var = null;
            }
            if (xa1Var != null) {
                com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                byte[] bArrG = byteString != null ? byteString.g() : null;
                if (bArrG != null) {
                    try {
                        ck1Var.parseFrom(bArrG);
                    } catch (Exception e16) {
                        m2.m("safeParser", "", e16);
                    }
                }
            }
        }
        m2.j(this.f352242c, "pb = " + ah0.b0.g(ck1Var) + ", lastSeq = " + this.f352243d, null);
        if (ck1Var.getInteger(0) != 1 || ck1Var.getInteger(3) <= this.f352243d) {
            return;
        }
        this.f352243d = ck1Var.getInteger(3);
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var == null || (context = k0Var.getContext()) == null) {
            return;
        }
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = ck1Var.getString(1);
        b4Var.c();
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20106};
    }
}

package sb2;

import aj0.b;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;
import sb2.w1;
import wq4.hz1;
import yc2.k4;
import yc2.l4;

/* loaded from: classes3.dex */
public abstract class w1 extends r62.h {

    /* renamed from: i, reason: collision with root package name */
    public final String f354601i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(r62.a commentItemDependency) {
        super(commentItemDependency);
        kotlin.jvm.internal.o.g(commentItemDependency, "commentItemDependency");
        this.f354601i = "CommentItemRedPacket";
    }

    public final void p(final Context context, String clickSendId) {
        final hz1 hz1Var;
        Object next;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(clickSendId, "clickSendId");
        r62.a aVar = this.f342825a;
        List listB = aVar.b();
        if (listB != null) {
            Iterator it = listB.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (x8.D0(((hz1) next).getString(0), clickSendId)) {
                        break;
                    }
                }
            }
            hz1Var = (hz1) next;
        } else {
            hz1Var = null;
        }
        if (hz1Var != null) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            y00.w0.Yd((y00.w0) mVarC, l4.f434086f, TextUtils.isEmpty(hz1Var.getString(4)) ? k4.f434068f : k4.f434069g, false, 0, 12, null);
            final Handler handlerCreateFreeHandler = q3.createFreeHandler(Looper.getMainLooper());
            aVar.e((Activity) context, hz1Var, new ResultReceiver(handlerCreateFreeHandler) { // from class: com.tencent.mm.plugin.finder.live.model.commentitem.CommentItemRedPacket$onSpanClick$1$1
                @Override // android.os.ResultReceiver
                public void onReceiveResult(int i16, Bundle bundle) {
                    k0 k0VarN;
                    w1 w1Var = this.f105852d;
                    m2.j(w1Var.f354601i, "openLuckyMoney result:" + i16, null);
                    hz1 hz1Var2 = hz1Var;
                    if (i16 != -1) {
                        if (i16 == 1 && (k0VarN = w1Var.f342825a.n()) != null) {
                            b bVar = b.L3;
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("PARAM_FINDER_LIVE_LUCKY_MONEY_SEND_ID", hz1Var2.getString(0));
                            k0VarN.statusChange(bVar, bundle2);
                            return;
                        }
                        return;
                    }
                    w1Var.f342825a.q(context, hz1Var2.getString(0));
                    k0 k0VarN2 = w1Var.f342825a.n();
                    if (k0VarN2 != null) {
                        b bVar2 = b.L3;
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("PARAM_FINDER_LIVE_LUCKY_MONEY_SEND_ID", hz1Var2.getString(0));
                        k0VarN2.statusChange(bVar2, bundle3);
                    }
                }
            }, new v1(this));
        }
        StringBuilder sb6 = new StringBuilder("click lucky money item :[");
        sb6.append(hz1Var != null ? hz1Var.getString(0) : null);
        sb6.append(", ");
        sb6.append(hz1Var != null ? hz1Var.getString(5) : null);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j(this.f354601i, sb6.toString(), null);
    }
}

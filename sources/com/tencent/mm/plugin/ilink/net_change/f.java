package com.tencent.mm.plugin.ilink.net_change;

import android.os.Bundle;
import com.tencent.ilink.IlinkContext;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.network.s0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import my2.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/ilink/net_change/f;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "a", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class f implements j {

    /* renamed from: d */
    public static final CopyOnWriteArraySet f133960d = new CopyOnWriteArraySet();

    /* renamed from: e */
    public static final s0 f133961e = new e();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/ilink/net_change/f$a;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0})
    public static final class a implements j {
        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, r callback) {
            Bundle data = (Bundle) obj;
            o.g(data, "data");
            o.g(callback, "callback");
            if (!f0.f307729b) {
                m2.s("MicroMsg.NetworkChangeSubProcessImpl", "ilink not initialized, just return", null);
                return;
            }
            int i16 = data.getInt("newState", 0);
            IlinkContext.getInstance().networkChanged();
            Bundle bundle = new Bundle();
            bundle.putInt("err_code", 0);
            bundle.putString("err_desc", oa.b.SUCCESS);
            callback.a(bundle);
            m2.j("MicroMsg.NetworkChangeSubProcessImpl", "invoke: IPCInvokeAsyncTask_OnNetworkChange " + i16, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    @Override // com.tencent.mm.ipcinvoker.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void invoke(java.lang.Object r6, com.tencent.mm.ipcinvoker.r r7) {
        /*
            r5 = this;
            android.os.Bundle r6 = (android.os.Bundle) r6
            java.lang.String r0 = "data"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r0 = "from_process"
            java.lang.String r1 = ""
            java.lang.String r0 = r6.getString(r0, r1)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            r2 = -1
            if (r1 != 0) goto L56
            kotlin.jvm.internal.o.d(r0)
            java.lang.String r1 = "com.tencent.mm"
            r3 = 0
            boolean r1 = wk5.i0.w(r0, r1, r3)
            if (r1 != 0) goto L28
            goto L56
        L28:
            java.lang.String r1 = "opcode"
            int r6 = r6.getInt(r1, r2)
            com.tencent.mm.network.s0 r1 = com.tencent.mm.plugin.ilink.net_change.f.f133961e
            java.util.concurrent.CopyOnWriteArraySet r2 = com.tencent.mm.plugin.ilink.net_change.f.f133960d
            if (r6 == 0) goto L47
            r4 = 1
            if (r6 == r4) goto L3c
            r2 = -2
            java.lang.String r6 = "not valid op code"
            goto L64
        L3c:
            rg0.y r6 = rg0.j1.n()
            r6.d(r1)
            r2.remove(r0)
            goto L51
        L47:
            r2.add(r0)
            rg0.y r6 = rg0.j1.n()
            r6.a(r1)
        L51:
            java.lang.String r6 = "success"
            r2 = r3
            goto L64
        L56:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "invalid package name "
            r6.<init>(r1)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
        L64:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "err_code"
            r0.putInt(r1, r2)
            java.lang.String r1 = "err_desc"
            r0.putString(r1, r6)
            r7.a(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ilink.net_change.f.invoke(java.lang.Object, com.tencent.mm.ipcinvoker.r):void");
    }
}

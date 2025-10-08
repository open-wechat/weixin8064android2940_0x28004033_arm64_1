package ws4;

import com.tencent.mm.sdk.event.pending.PendingEventNotifier;
import com.tencent.mm.sdk.platformtools.n3;

/* loaded from: classes6.dex */
public final class d implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PendingEventNotifier f416942d;

    public d(PendingEventNotifier pendingEventNotifier) {
        this.f416942d = pendingEventNotifier;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean handleMessage(android.os.Message r11) {
        /*
            r10 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.o.g(r11, r0)
            int r0 = r11.what
            r1 = 0
            java.lang.String r2 = "MicroMsg.Mvvm.PendingEventNotifier"
            r3 = 1
            if (r0 == 0) goto L8d
            if (r0 == r3) goto L1d
            r11 = 2
            if (r0 == r11) goto L14
            goto Ld3
        L14:
            com.tencent.mm.sdk.event.pending.PendingEventNotifier r11 = r10.f416942d
            java.util.HashMap r11 = r11.f181897h
            r11.clear()
            goto Ld3
        L1d:
            int r0 = r11.arg1
            r4 = 0
            if (r0 != r3) goto L24
            r0 = r3
            goto L25
        L24:
            r0 = r4
        L25:
            java.lang.Object r11 = r11.obj
            java.lang.String r5 = "null cannot be cast to non-null type T of com.tencent.mm.sdk.event.pending.PendingEventNotifier"
            kotlin.jvm.internal.o.e(r11, r5)
            ws4.a r11 = (ws4.a) r11
            com.tencent.mm.sdk.event.pending.PendingEventNotifier r5 = r10.f416942d
            java.util.HashMap r6 = r5.f181897h
            java.lang.String r7 = r11.getKey()
            java.lang.Object r7 = r6.get(r7)
            ws4.a r7 = (ws4.a) r7
            if (r7 == 0) goto L53
            java.lang.String r8 = r7.getKey()
            ws4.a r7 = r7.mergeEvent(r11)
            java.lang.String r9 = "null cannot be cast to non-null type T of com.tencent.mm.sdk.event.pending.PendingEventNotifier.mergeNotifyData$lambda$1"
            kotlin.jvm.internal.o.e(r7, r9)
            java.lang.Object r7 = r6.put(r8, r7)
            ws4.a r7 = (ws4.a) r7
            if (r7 != 0) goto L5d
        L53:
            java.lang.String r7 = r11.getKey()
            java.lang.Object r11 = r6.put(r7, r11)
            ws4.a r11 = (ws4.a) r11
        L5d:
            if (r0 == 0) goto L7f
            com.tencent.mm.sdk.platformtools.q3 r11 = r5.a()
            boolean r11 = r11.hasMessages(r4)
            if (r11 != 0) goto L79
            java.lang.String r11 = "send pending message 0"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r11, r1)
            com.tencent.mm.sdk.platformtools.q3 r11 = r5.a()
            long r0 = r5.f181893d
            r11.sendEmptyMessageDelayed(r4, r0)
            goto Ld3
        L79:
            java.lang.String r11 = "ignore pending message 0"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r11, r1)
            goto Ld3
        L7f:
            java.lang.String r11 = "send message 0"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r11, r1)
            com.tencent.mm.sdk.platformtools.q3 r11 = r5.a()
            r11.sendEmptyMessage(r4)
            goto Ld3
        L8d:
            com.tencent.mm.sdk.event.pending.PendingEventNotifier r11 = r10.f416942d
            boolean r0 = r11.f181899m
            if (r0 != 0) goto L99
            java.lang.String r11 = "not running"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r11, r1)
            goto Ld3
        L99:
            java.util.HashMap r0 = r11.f181897h
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            r1.<init>(r2)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        Lac:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lc2
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            ws4.a r2 = (ws4.a) r2
            r1.add(r2)
            goto Lac
        Lc2:
            java.util.HashMap r0 = r11.f181897h
            r0.clear()
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ r3
            if (r0 == 0) goto Ld3
            ws4.b r11 = r11.f181895f
            r11.handleEvent(r1)
        Ld3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ws4.d.handleMessage(android.os.Message):boolean");
    }
}

package rb0;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public final class w extends com.tencent.mm.sdk.event.n {
    public w() {
        super(0);
    }

    public final void b(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        String strValueOf = String.valueOf(r4.H("pay_usecase").getString("currentstate", ""));
        r4 r4VarH = r4.H("pay_usecase");
        if (r4VarH != null) {
            r4VarH.A("pristate", strValueOf);
        }
        r4 r4VarH2 = r4.H("pay_usecase");
        if (r4VarH2 != null) {
            r4VarH2.A("currentstate", url);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0371 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.sdk.event.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(com.tencent.mm.sdk.event.IEvent r23) throws org.json.JSONException, android.provider.Settings.SettingNotFoundException {
        /*
            Method dump skipped, instructions count: 947
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rb0.w.callback(com.tencent.mm.sdk.event.IEvent):boolean");
    }
}

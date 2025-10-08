package fd;

import android.content.Context;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes8.dex */
public class t {

    /* renamed from: a */
    public Context f227850a;

    /* renamed from: b */
    public n f227851b;

    /* renamed from: c */
    public volatile e f227852c;

    /* renamed from: f */
    public MagicBrush f227855f;

    /* renamed from: d */
    public volatile int f227853d = 0;

    /* renamed from: e */
    public final Queue f227854e = new LinkedList();

    /* renamed from: g */
    public final s f227856g = new s(null);

    /* JADX WARN: Removed duplicated region for block: B:42:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(fd.q r6, java.lang.String r7) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.String r0 = "MicroMsg.GameInspector"
            if (r6 == 0) goto L53
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r1 == 0) goto Lb
            goto L53
        Lb:
            int r6 = r6.ordinal()
            r1 = 0
            if (r6 == 0) goto L1b
            r2 = 1
            if (r6 == r2) goto L1c
            r2 = 2
            if (r6 == r2) goto L1c
            r2 = 3
            if (r6 == r2) goto L1c
        L1b:
            r2 = r1
        L1c:
            java.lang.String r6 = "wxClient: "
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r4 = "level"
            r3.put(r4, r2)     // Catch: org.json.JSONException -> L4a
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch: org.json.JSONException -> L4a
            r2.<init>()     // Catch: org.json.JSONException -> L4a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L4a
            r4.<init>(r6)     // Catch: org.json.JSONException -> L4a
            r4.append(r7)     // Catch: org.json.JSONException -> L4a
            java.lang.String r6 = r4.toString()     // Catch: org.json.JSONException -> L4a
            r2.put(r6)     // Catch: org.json.JSONException -> L4a
            java.lang.String r6 = "logs"
            r3.put(r6, r2)     // Catch: org.json.JSONException -> L4a
            java.lang.String r6 = r3.toString()
            r5.b(r6)
            goto L52
        L4a:
            r6 = move-exception
            java.lang.Object[] r7 = new java.lang.Object[r1]
            java.lang.String r1 = "hy: vConsole json error"
            com.tencent.mm.sdk.platformtools.m2.n(r0, r6, r1, r7)
        L52:
            return
        L53:
            r6 = 0
            java.lang.String r7 = "hy: not valid console!"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r7, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fd.t.a(fd.q, java.lang.String):void");
    }

    public void b(String str) {
        m2.j("MicroMsg.GameInspector", "hy: on js logged : %s", str);
        synchronized (this.f227854e) {
            if (this.f227853d != 1) {
                ((LinkedList) this.f227854e).add(str);
            } else {
                if (this.f227852c == null) {
                    return;
                }
                e eVar = this.f227852c;
                eVar.f227825a.getView().post(new p(this, str));
            }
        }
    }
}

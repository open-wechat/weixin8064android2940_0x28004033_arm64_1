package fn;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import r53.i3;
import rg0.j1;
import wk5.n0;

@cv4.b
/* loaded from: classes7.dex */
public final class e extends ug0.o implements iz4.e {
    /* JADX WARN: Removed duplicated region for block: B:119:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean Ca(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            if (r6 == 0) goto Ld
            boolean r2 = wk5.n0.K(r6)
            r2 = r2 ^ r0
            if (r2 != r0) goto Ld
            r2 = r0
            goto Le
        Ld:
            r2 = r1
        Le:
            if (r2 != 0) goto L11
            return r1
        L11:
            un4.b r2 = new un4.b
            r2.<init>()
            r2.fromXml(r6)
            un4.q r6 = r2.u()
            if (r6 == 0) goto L2f
            java.lang.Integer r6 = r6.t()
            if (r6 != 0) goto L26
            goto L2f
        L26:
            int r6 = r6.intValue()
            r3 = 4
            if (r6 != r3) goto L2f
            r6 = r0
            goto L30
        L2f:
            r6 = r1
        L30:
            if (r6 == 0) goto La5
            un4.q r6 = r2.u()
            if (r6 == 0) goto L47
            java.lang.String r6 = r6.w()
            if (r6 == 0) goto L47
            boolean r6 = wk5.n0.K(r6)
            r6 = r6 ^ r0
            if (r6 != r0) goto L47
            r6 = r0
            goto L48
        L47:
            r6 = r1
        L48:
            if (r6 == 0) goto La5
            un4.q r6 = r2.u()
            r3 = 0
            if (r6 == 0) goto L56
            java.lang.String r6 = r6.u()
            goto L57
        L56:
            r6 = r3
        L57:
            if (r6 == 0) goto L62
            boolean r6 = wk5.n0.K(r6)
            if (r6 == 0) goto L60
            goto L62
        L60:
            r6 = r1
            goto L63
        L62:
            r6 = r0
        L63:
            java.lang.String r4 = "MicroMsg.ChattingItemSpamFeatureService"
            if (r6 == 0) goto L6d
            java.lang.String r6 = "handle msg source spam"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r6, r3)
            return r0
        L6d:
            if (r7 == 0) goto L78
            boolean r6 = wk5.n0.K(r7)
            r6 = r6 ^ r0
            if (r6 != r0) goto L78
            r6 = r0
            goto L79
        L78:
            r6 = r1
        L79:
            if (r6 == 0) goto L90
            un4.q r6 = r2.u()
            if (r6 == 0) goto L8c
            java.lang.String r6 = r6.u()
            if (r6 == 0) goto L8c
            boolean r6 = wk5.n0.y(r6, r7, r1)
            goto L8d
        L8c:
            r6 = r1
        L8d:
            if (r6 == 0) goto L90
            goto L91
        L90:
            r0 = r1
        L91:
            if (r0 == 0) goto La4
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "handle msg source spam md5:"
            r6.<init>(r1)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r6, r3)
        La4:
            return r0
        La5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: fn.e.Ca(java.lang.String, java.lang.String):boolean");
    }

    public boolean Fa(Context context, long j16, String str) {
        return Ia(context, ((u1) ((i3) j1.s(i3.class))).Ka().R9(j16), str);
    }

    public boolean Ia(Context context, String str, String str2) {
        String strW;
        String strU;
        String strW2;
        String strW3;
        Integer numT;
        boolean z16 = false;
        if (context == null) {
            return false;
        }
        if (!(str != null && (n0.K(str) ^ true))) {
            return false;
        }
        un4.b bVar = new un4.b();
        bVar.fromXml(str);
        un4.q qVarU = bVar.u();
        if ((qVarU == null || (numT = qVarU.t()) == null || numT.intValue() != 4) ? false : true) {
            un4.q qVarU2 = bVar.u();
            if ((qVarU2 == null || (strW3 = qVarU2.w()) == null || !(n0.K(strW3) ^ true)) ? false : true) {
                un4.q qVarU3 = bVar.u();
                String strU2 = qVarU3 != null ? qVarU3.u() : null;
                String str3 = "";
                if (strU2 == null || n0.K(strU2)) {
                    m2.j("MicroMsg.ChattingItemSpamFeatureService", "handle msg source spam", null);
                    un4.q qVarU4 = bVar.u();
                    if (qVarU4 != null && (strW2 = qVarU4.w()) != null) {
                        str3 = strW2;
                    }
                    Intent intent = new Intent();
                    intent.putExtra("rawUrl", str3);
                    oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
                    return true;
                }
                if (str2 != null && (n0.K(str2) ^ true)) {
                    un4.q qVarU5 = bVar.u();
                    if ((qVarU5 == null || (strU = qVarU5.u()) == null) ? false : n0.y(strU, str2, false)) {
                        z16 = true;
                    }
                }
                if (z16) {
                    m2.j("MicroMsg.ChattingItemSpamFeatureService", "handle msg source spam md5:" + str2, null);
                    un4.q qVarU6 = bVar.u();
                    if (qVarU6 != null && (strW = qVarU6.w()) != null) {
                        str3 = strW;
                    }
                    Intent intent2 = new Intent();
                    intent2.putExtra("rawUrl", str3);
                    oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent2, null);
                }
            }
        }
        return z16;
    }
}

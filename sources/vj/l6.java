package vj;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class l6 extends gl.b5 implements xs2.a {

    /* renamed from: p1, reason: collision with root package name */
    public static final ht4.e0 f383169p1 = gl.b5.initAutoDBInfo(l6.class);

    public boolean equals(Object obj) {
        if (!(obj instanceof l6)) {
            return false;
        }
        l6 l6Var = (l6) obj;
        return l6Var.field_functionmsgid.equals(this.field_functionmsgid) && l6Var.systemRowid == this.systemRowid;
    }

    @Override // gl.b5, ht4.f0
    public ht4.e0 getDBInfo() {
        return f383169p1;
    }

    public int hashCode() {
        return this.field_functionmsgid.hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r4 = this;
            java.lang.String r0 = r4.field_cgi
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L19
            java.lang.String r0 = r4.field_cgi
            java.lang.String r1 = "/"
            java.lang.String[] r0 = r0.split(r1)
            int r1 = r0.length
            if (r1 <= 0) goto L19
            int r1 = r0.length
            int r1 = r1 + (-1)
            r0 = r0[r1]
            goto L1b
        L19:
            java.lang.String r0 = "@null"
        L1b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "FunctionMsgItem{cgi='"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = "', cmdid="
            r1.append(r0)
            int r0 = r4.field_cmdid
            r1.append(r0)
            java.lang.String r0 = ", functionmsgid='"
            r1.append(r0)
            java.lang.String r0 = r4.field_functionmsgid
            r1.append(r0)
            java.lang.String r0 = "', version="
            r1.append(r0)
            long r2 = r4.field_version
            r1.append(r2)
            java.lang.String r0 = ", preVersion="
            r1.append(r0)
            long r2 = r4.field_preVersion
            r1.append(r2)
            java.lang.String r0 = ", status="
            r1.append(r0)
            int r0 = r4.field_status
            r1.append(r0)
            java.lang.String r0 = ", actionTime="
            r1.append(r0)
            long r2 = r4.field_actionTime
            r1.append(r2)
            java.lang.String r0 = ", delayTime="
            r1.append(r0)
            long r2 = r4.field_delayTime
            r1.append(r2)
            java.lang.String r0 = ", retryCount="
            r1.append(r0)
            int r0 = r4.field_retryCount
            r1.append(r0)
            java.lang.String r0 = ", retryCountLimit="
            r1.append(r0)
            int r0 = r4.field_retryCountLimit
            r1.append(r0)
            r0 = 125(0x7d, float:1.75E-43)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vj.l6.toString():java.lang.String");
    }

    public LinkedList y0() {
        wq4.d4 d4Var = this.field_addMsgs;
        return d4Var == null ? new LinkedList() : d4Var.f397053d;
    }
}

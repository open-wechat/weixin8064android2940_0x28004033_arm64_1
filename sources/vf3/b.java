package vf3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.tav.coremedia.TimeUtil;
import java.text.SimpleDateFormat;
import kotlin.jvm.internal.i;
import nt0.kc;
import rg0.j1;

/* loaded from: classes7.dex */
public final class b {
    public b(i iVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.ic3 a() throws java.lang.IllegalAccessException, java.security.NoSuchAlgorithmException, java.lang.InstantiationException {
        /*
            r6 = this;
            rg0.m r0 = rg0.j1.b()
            int r0 = r0.h()
            r1 = 2
            java.lang.String r2 = "com.tencent.mm.qqassistant"
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.sdk.platformtools.r4.E(r2, r0, r1)
            boolean r1 = r6.b(r0)
            java.lang.String r2 = "NetSceneGetQQAssistantInfo"
            r3 = 0
            if (r1 == 0) goto L21
            java.lang.String r0 = "expired, request again"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            r6.c()
            return r3
        L21:
            java.lang.String r1 = "info"
            boolean r4 = r0.f(r1)
            if (r4 == 0) goto L53
            byte[] r0 = r0.j(r1)
            if (r0 == 0) goto L53
            int r1 = r0.length
            r4 = 1
            r5 = 0
            if (r1 != 0) goto L36
            r1 = r4
            goto L37
        L36:
            r1 = r5
        L37:
            r1 = r1 ^ r4
            if (r1 == 0) goto L53
            java.lang.Class<wq4.ic3> r1 = wq4.ic3.class
            java.lang.Object r1 = r1.newInstance()     // Catch: java.lang.Exception -> L49
            r4 = r1
            com.tencent.mm.protobuf.f r4 = (com.tencent.mm.protobuf.f) r4     // Catch: java.lang.Exception -> L49
            r4.parseFrom(r0)     // Catch: java.lang.Exception -> L49
            com.tencent.mm.protobuf.f r1 = (com.tencent.mm.protobuf.f) r1     // Catch: java.lang.Exception -> L49
            goto L54
        L49:
            r0 = move-exception
            java.lang.String r1 = "decode ProtoBuffer"
            java.lang.Object[] r4 = new java.lang.Object[r5]
            java.lang.String r5 = "MultiProcessMMKV.decodeProtoBuffer"
            com.tencent.mm.sdk.platformtools.m2.n(r5, r0, r1, r4)
        L53:
            r1 = r3
        L54:
            wq4.ic3 r1 = (wq4.ic3) r1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "getPathInfoFromMMKV "
            r0.<init>(r4)
            if (r1 == 0) goto L6b
            byte[] r4 = r1.initialProtobufBytes()
            if (r4 == 0) goto L6b
            int r4 = r4.length
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L6c
        L6b:
            r4 = r3
        L6c:
            r0.append(r4)
            java.lang.String r4 = " appID: "
            r0.append(r4)
            if (r1 == 0) goto L79
            java.lang.String r4 = r1.f401478d
            goto L7a
        L79:
            r4 = r3
        L7a:
            r0.append(r4)
            java.lang.String r4 = " weapp_param: "
            r0.append(r4)
            if (r1 == 0) goto L87
            java.lang.String r4 = r1.f401479e
            goto L88
        L87:
            r4 = r3
        L88:
            r0.append(r4)
            java.lang.String r4 = " menu_weapp_path: "
            r0.append(r4)
            if (r1 == 0) goto L95
            java.lang.String r4 = r1.f401480f
            goto L96
        L95:
            r4 = r3
        L96:
            r0.append(r4)
            java.lang.String r4 = " bind_qq_weapp_path: "
            r0.append(r4)
            if (r1 == 0) goto La3
            java.lang.String r4 = r1.f401481g
            goto La4
        La3:
            r4 = r3
        La4:
            r0.append(r4)
            java.lang.String r4 = " menu_setting_weapp_path: "
            r0.append(r4)
            if (r1 == 0) goto Lb1
            java.lang.String r4 = r1.f401482h
            goto Lb2
        Lb1:
            r4 = r3
        Lb2:
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vf3.b.a():wq4.ic3");
    }

    public final boolean b(r4 r4Var) {
        Long lValueOf = r4Var != null ? Long.valueOf(r4Var.o("time")) : null;
        if (lValueOf == null) {
            m2.j("NetSceneGetQQAssistantInfo", "never req info.", null);
            return true;
        }
        m2.j("NetSceneGetQQAssistantInfo", "last get Time " + new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS).format(lValueOf), null);
        return kc.c() - lValueOf.longValue() > ((long) ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("QQAssistantInfoExpireTime", 86400)) * 1000;
    }

    public final void c() {
        if (b(r4.E("com.tencent.mm.qqassistant", j1.b().h(), 2))) {
            j1.d().g(new c());
            m2.j("NetSceneGetQQAssistantInfo", "requesting GetQQAssistantInfo", null);
        }
    }
}

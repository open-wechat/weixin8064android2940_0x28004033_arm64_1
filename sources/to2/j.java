package to2;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.os2;

/* loaded from: classes9.dex */
public final class j extends d05.o0 implements np2.e {

    /* renamed from: e */
    public os2 f366264e;

    public final String A3(List list) {
        Iterator it = list.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + ((String) it.next()) + APLogFileUtil.SEPARATOR_LINE;
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String B3(com.tencent.mm.protocal.protobuf.FinderObject r5) {
        /*
            r4 = this;
            java.lang.String r0 = "finderObj"
            kotlin.jvm.internal.o.g(r5, r0)
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r0 = r5.getObjectDesc()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1c
            wq4.fc2 r0 = r0.getFinder_newlife_desc()
            if (r0 == 0) goto L1c
            r3 = 3
            int r0 = r0.getInteger(r3)
            if (r0 != r1) goto L1c
            r0 = r1
            goto L1d
        L1c:
            r0 = r2
        L1d:
            if (r0 != 0) goto L3b
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r0 = r5.getObjectDesc()
            if (r0 == 0) goto L35
            wq4.fc2 r0 = r0.getFinder_newlife_desc()
            if (r0 == 0) goto L35
            r3 = 11
            int r0 = r0.getInteger(r3)
            if (r0 != r1) goto L35
            r0 = r1
            goto L36
        L35:
            r0 = r2
        L36:
            if (r0 == 0) goto L39
            goto L3b
        L39:
            r0 = r2
            goto L3c
        L3b:
            r0 = r1
        L3c:
            if (r0 == 0) goto L45
            np2.d r5 = np2.d.f313279d
            java.lang.String r5 = r4.C3(r5)
            goto L72
        L45:
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r0 = r5.getObjectDesc()
            if (r0 == 0) goto L54
            int r0 = r0.getMediaType()
            r3 = 4
            if (r0 != r3) goto L54
            r0 = r1
            goto L55
        L54:
            r0 = r2
        L55:
            if (r0 != 0) goto L6c
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r5 = r5.getObjectDesc()
            if (r5 == 0) goto L65
            int r5 = r5.getMediaType()
            r0 = 2
            if (r5 != r0) goto L65
            goto L66
        L65:
            r1 = r2
        L66:
            if (r1 == 0) goto L69
            goto L6c
        L69:
            java.lang.String r5 = ""
            goto L72
        L6c:
            np2.d r5 = np2.d.f313280e
            java.lang.String r5 = r4.C3(r5)
        L72:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[getHeader] return:"
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = "Finder.FinderCdnUploadCustomHeaderVM"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: to2.j.B3(com.tencent.mm.protocal.protobuf.FinderObject):java.lang.String");
    }

    public String C3(np2.d type) {
        kotlin.jvm.internal.o.g(type, "type");
        String strA3 = "";
        if (this.f366264e == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCdnUploadCustomHeaderVM", "[getConfig] parse from storage", null);
            try {
                os2 os2Var = new os2();
                String strV = rg0.j1.u().d().v(y2.USERINFO_FINDER_CDN_UPLOAD_TEMPURL_CONFIG_STRING_SYNC, "");
                kotlin.jvm.internal.o.d(strV);
                if (strV.length() > 0) {
                    os2Var.parseFrom(x8.h(strV));
                    this.f366264e = os2Var;
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderCdnUploadCustomHeaderVM", th6, "[getConfig] parse config fail", new Object[0]);
            }
        }
        os2 os2Var2 = this.f366264e;
        if (os2Var2 == null) {
            os2Var2 = new os2();
        }
        if (type == np2.d.f313279d && os2Var2.getInteger(0) == 1) {
            LinkedList list = os2Var2.getList(3);
            kotlin.jvm.internal.o.f(list, "getNewlife_param(...)");
            strA3 = A3(list);
        } else if (type == np2.d.f313280e && os2Var2.getInteger(1) == 1) {
            LinkedList list2 = os2Var2.getList(4);
            kotlin.jvm.internal.o.f(list2, "getFinder_param(...)");
            strA3 = A3(list2);
        } else if (type == np2.d.f313281f && os2Var2.getInteger(2) == 1) {
            LinkedList list3 = os2Var2.getList(5);
            kotlin.jvm.internal.o.f(list3, "getLive_param(...)");
            strA3 = A3(list3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCdnUploadCustomHeaderVM", "[getHeader] type:" + type + " return:" + strA3, null);
        return strA3;
    }
}

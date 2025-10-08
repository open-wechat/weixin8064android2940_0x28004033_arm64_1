package kp4;

import bv4.n0;
import com.tencent.mm.storage.d3;
import lq1.v;
import oh5.l;
import ph5.c1;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a */
    public static final h f293502a = new h();

    public final void a(String str, long j16, int i16, int i17, String str2, int i18, int i19) {
        if (i17 != 1 || j16 >= 1073741824) {
            v vVar = (v) n0.c(v.class);
            l[] lVarArr = new l[8];
            lVarArr[0] = new l("file_send_source", Integer.valueOf(i16));
            lVarArr[1] = new l("send_file_type", Integer.valueOf(i17));
            lVarArr[2] = new l("file_size_kb", Long.valueOf(j16 / 1000));
            lVarArr[3] = new l("chat_type", Integer.valueOf(d3.E4(str2) ? 2 : 1));
            if (str2 == null) {
                str2 = "";
            }
            lVarArr[4] = new l("chat_username", str2);
            if (str == null) {
                str = "";
            }
            lVarArr[5] = new l("file_ext", str);
            lVarArr[6] = new l("interception_type", Integer.valueOf(i18));
            lVarArr[7] = new l("video_duration_s", Integer.valueOf(i19));
            ((kq1.a) vVar).lc("file_interception", c1.j(lVarArr), 32337);
        }
    }
}

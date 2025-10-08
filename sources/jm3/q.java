package jm3;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.ui.widget.dialog.o3;
import iw1.d0;
import iw1.e0;

/* loaded from: classes9.dex */
public final class q {
    /* JADX WARN: Removed duplicated region for block: B:153:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.tencent.mm.ui.widget.dialog.o3 a(final android.content.Context r39, androidx.lifecycle.o r40, java.lang.String r41, final cm3.i r42, long r43, int r45, int r46, java.lang.String r47, boolean r48, boolean r49, di5.l r50, di5.p r51) {
        /*
            Method dump skipped, instructions count: 1676
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jm3.q.a(android.content.Context, androidx.lifecycle.o, java.lang.String, cm3.i, long, int, int, java.lang.String, boolean, boolean, di5.l, di5.p):com.tencent.mm.ui.widget.dialog.o3");
    }

    public static /* synthetic */ o3 b(Context context, androidx.lifecycle.o oVar, String str, cm3.i iVar, long j16, int i16, int i17, String str2, boolean z16, boolean z17, di5.l lVar, di5.p pVar, int i18, Object obj) {
        boolean z18;
        int i19 = (i18 & 64) != 0 ? 0 : i17;
        String str3 = (i18 & 128) != 0 ? "" : str2;
        if ((i18 & 256) != 0) {
            z18 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ringtone_video_timeline, 0) > 1;
        } else {
            z18 = z16;
        }
        return a(context, oVar, str, iVar, j16, i16, i19, str3, z18, (i18 & 512) != 0 ? true : z17, (i18 & 1024) != 0 ? null : lVar, (i18 & 2048) != 0 ? null : pVar);
    }
}

package f74;

import android.graphics.Bitmap;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.x8;
import gf5.d10;
import gf5.f30;
import gf5.fz;
import gf5.kb0;
import gf5.lw;
import gf5.sy;

/* loaded from: classes9.dex */
public abstract class u4 {
    public static final String a(kb0 kb0Var) {
        f30 f30VarM;
        kotlin.jvm.internal.o.g(kb0Var, "<this>");
        if (x74.l.m(kb0Var.d().f240146e)) {
            d10 d10VarJ = kb0Var.d().j();
            if (d10VarJ != null) {
                return d10VarJ.f239162p0[4] ? d10VarJ.f239155g : "";
            }
            return null;
        }
        if (!h(kb0Var) || (f30VarM = kb0Var.d().m()) == null) {
            return null;
        }
        return f30VarM.getAppId();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0021 A[PHI: r0
  0x0021: PHI (r0v17 java.lang.String) = (r0v6 java.lang.String), (r0v14 java.lang.String), (r0v20 java.lang.String) binds: [B:86:0x0068, B:76:0x004d, B:56:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String b(gf5.fz r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r7, r0)
            int r0 = r7.f240146e
            boolean r0 = x74.l.l(r0)
            r1 = 0
            r2 = 1
            java.lang.String r3 = ""
            r4 = 0
            if (r0 == 0) goto L23
            gf5.d10 r0 = r7.j()
            if (r0 == 0) goto L1d
            java.lang.String r0 = r0.m()
            goto L1e
        L1d:
            r0 = r4
        L1e:
            if (r0 != 0) goto L21
            goto L6a
        L21:
            r3 = r0
            goto L6a
        L23:
            int r0 = r7.f240146e
            r5 = 7
            if (r0 == r5) goto L2f
            r5 = 8
            if (r0 != r5) goto L2d
            goto L2f
        L2d:
            r5 = r1
            goto L30
        L2f:
            r5 = r2
        L30:
            if (r5 != 0) goto L55
            boolean r0 = x74.l.h(r0)
            if (r0 == 0) goto L39
            goto L55
        L39:
            int r0 = r7.f240146e
            boolean r0 = x74.l.k(r0)
            if (r0 == 0) goto L50
            gf5.lw r0 = r7.b()
            if (r0 == 0) goto L4c
            java.lang.String r0 = r0.e()
            goto L4d
        L4c:
            r0 = r4
        L4d:
            if (r0 != 0) goto L21
            goto L6a
        L50:
            java.lang.String r3 = r7.c()
            goto L6a
        L55:
            gf5.sy r0 = r7.g()
            if (r0 == 0) goto L67
            boolean[] r5 = r0.E
            r6 = 4
            boolean r5 = r5[r6]
            if (r5 == 0) goto L65
            java.lang.String r0 = r0.f244419g
            goto L68
        L65:
            r0 = r3
            goto L68
        L67:
            r0 = r4
        L68:
            if (r0 != 0) goto L21
        L6a:
            kotlin.jvm.internal.o.d(r3)
            int r0 = r3.length()
            if (r0 <= 0) goto L74
            r1 = r2
        L74:
            if (r1 == 0) goto L77
            r4 = r3
        L77:
            if (r4 != 0) goto L82
            java.lang.String r4 = r7.c()
            java.lang.String r7 = "getAuthor(...)"
            kotlin.jvm.internal.o.f(r4, r7)
        L82:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.u4.b(gf5.fz):java.lang.String");
    }

    public static final String c(kb0 kb0Var) {
        kotlin.jvm.internal.o.g(kb0Var, "<this>");
        if (kb0Var.d() == null) {
            return "";
        }
        fz fzVarD = kb0Var.d();
        kotlin.jvm.internal.o.f(fzVarD, "getListenItem(...)");
        return b(fzVarD);
    }

    public static final String d(kb0 kb0Var) {
        kotlin.jvm.internal.o.g(kb0Var, "<this>");
        fz fzVarD = kb0Var.d();
        String strF = fzVarD != null ? fzVarD.f() : null;
        return strF == null ? "" : strF;
    }

    public static final int e(kb0 kb0Var) {
        kotlin.jvm.internal.o.g(kb0Var, "<this>");
        if (x74.l.m(kb0Var.d().f240146e)) {
            d10 d10VarJ = kb0Var.d().j();
            int i16 = d10VarJ != null ? d10VarJ.f239167u : 0;
            if (i16 == 0) {
                int i17 = kb0Var.d().f240146e;
                if (i17 == 7 || i17 == 8) {
                    sy syVarG = kb0Var.d().g();
                    if (syVarG != null) {
                        return syVarG.f244421i;
                    }
                    return 0;
                }
            }
            return i16;
        }
        if (x74.l.k(kb0Var.d().f240146e)) {
            lw lwVarB = kb0Var.d().b();
            if (lwVarB != null) {
                return lwVarB.f242087s;
            }
            return 0;
        }
        if (!x74.l.h(kb0Var.d().f240146e)) {
            return kb0Var.d().f240160v;
        }
        sy syVarG2 = kb0Var.d().g();
        if (syVarG2 != null) {
            return syVarG2.f244421i;
        }
        return 0;
    }

    public static final String f(String str) {
        Uri uri;
        if (str == null || str.length() == 0) {
            return "";
        }
        try {
            if (x8.K0(str) || (uri = Uri.parse(str)) == null) {
                return "";
            }
            String queryParameter = uri.getQueryParameter("__biz");
            if (queryParameter == null) {
                queryParameter = "";
            }
            String queryParameter2 = uri.getQueryParameter("mid");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            String queryParameter3 = uri.getQueryParameter("idx");
            if (queryParameter3 == null) {
                queryParameter3 = "";
            }
            return queryParameter + '_' + queryParameter2 + '_' + queryParameter3;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("TingItemEx", "Exception err: " + e16.getMessage(), null);
            return "";
        }
    }

    public static final boolean g(kb0 kb0Var) {
        kotlin.jvm.internal.o.g(kb0Var, "<this>");
        return x74.l.m(kb0Var.d().f240146e);
    }

    public static final boolean h(kb0 kb0Var) {
        kotlin.jvm.internal.o.g(kb0Var, "<this>");
        int i16 = kb0Var.d().f240146e;
        x74.l lVar = x74.l.f421331a;
        if (i16 == 101) {
            return true;
        }
        return i16 == 103;
    }

    public static final int i(kb0 kb0Var) {
        kotlin.jvm.internal.o.g(kb0Var, "<this>");
        if (kb0Var.c() != null && kb0Var.c().f238922e > 0) {
            return kb0Var.c().f238922e;
        }
        return 0;
    }

    public static final String j(kb0 kb0Var) {
        kotlin.jvm.internal.o.g(kb0Var, "<this>");
        fz fzVarD = kb0Var.d();
        String title = fzVarD != null ? fzVarD.getTitle() : null;
        return title == null ? "" : title;
    }

    public static final android.support.v4.media.q k(kb0 kb0Var, Bitmap bitmap, long j16) {
        kotlin.jvm.internal.o.g(kb0Var, "<this>");
        android.support.v4.media.q qVar = new android.support.v4.media.q();
        qVar.c("android.media.metadata.DURATION", j16);
        qVar.e("android.media.metadata.DISPLAY_TITLE", kb0Var.d().getTitle());
        qVar.d("android.media.metadata.TITLE", kb0Var.d().getTitle());
        qVar.d("android.media.metadata.ARTIST", kb0Var.d().c());
        qVar.e("android.media.metadata.DISPLAY_SUBTITLE", kb0Var.d().c());
        qVar.b("android.media.metadata.ALBUM_ART", bitmap);
        qVar.e("android.media.metadata.MEDIA_ID", kb0Var.d().getListenId());
        return qVar;
    }

    public static final android.support.v4.media.q l(kb0 kb0Var, Bitmap bitmap, long j16, String title, String desc) {
        kotlin.jvm.internal.o.g(kb0Var, "<this>");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        android.support.v4.media.q qVar = new android.support.v4.media.q();
        qVar.c("android.media.metadata.DURATION", j16);
        qVar.e("android.media.metadata.DISPLAY_TITLE", title);
        qVar.d("android.media.metadata.TITLE", title);
        qVar.d("android.media.metadata.ARTIST", desc);
        qVar.e("android.media.metadata.DISPLAY_SUBTITLE", desc);
        qVar.b("android.media.metadata.ALBUM_ART", bitmap);
        qVar.e("android.media.metadata.MEDIA_ID", kb0Var.d().getListenId());
        return qVar;
    }

    public static final String m(kb0 kb0Var) {
        f30 f30VarM;
        kotlin.jvm.internal.o.g(kb0Var, "<this>");
        if (x74.l.m(kb0Var.d().f240146e)) {
            d10 d10VarJ = kb0Var.d().j();
            if (d10VarJ != null) {
                return d10VarJ.i();
            }
            return null;
        }
        if (x74.l.k(kb0Var.d().f240146e)) {
            lw lwVarB = kb0Var.d().b();
            if (lwVarB != null) {
                return lwVarB.d();
            }
            return null;
        }
        if (!h(kb0Var) || (f30VarM = kb0Var.d().m()) == null) {
            return null;
        }
        return f30VarM.f239827o[5] ? f30VarM.f239823h : "";
    }

    public static final String n(kb0 kb0Var) {
        f30 f30VarM;
        kotlin.jvm.internal.o.g(kb0Var, "<this>");
        if (x74.l.m(kb0Var.d().f240146e)) {
            d10 d10VarJ = kb0Var.d().j();
            if (d10VarJ != null) {
                return d10VarJ.k();
            }
            return null;
        }
        if (x74.l.k(kb0Var.d().f240146e)) {
            lw lwVarB = kb0Var.d().b();
            if (lwVarB != null) {
                return lwVarB.getUrl();
            }
            return null;
        }
        if (!h(kb0Var) || (f30VarM = kb0Var.d().m()) == null) {
            return null;
        }
        return f30VarM.f239827o[6] ? f30VarM.f239824i : "";
    }
}

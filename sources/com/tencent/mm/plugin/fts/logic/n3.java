package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;

/* loaded from: classes9.dex */
public class n3 extends fs2.c {

    /* renamed from: n */
    public final fs2.t f129379n;

    public n3(s3 s3Var, fs2.t tVar) {
        this.f129379n = tVar;
    }

    @Override // fs2.c
    public String getName() {
        return "FTS5DBInfoTask";
    }

    @Override // fs2.c
    public boolean i() {
        z7 z7Var;
        long j16;
        long j17;
        long j18;
        com.tencent.mm.vfs.x1 x1VarM;
        es2.o oVar = es2.p.f223686b;
        rg0.j1.i();
        String strH = rg0.j1.u().h();
        z7 z7VarA = strH == null ? null : z7.a(strH);
        if (z7VarA == null) {
            z7Var = new z7(null, null, e8.k("FTS5IndexMicroMsg_encrypt.db", false, false), null, null);
        } else {
            z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, e8.k(z7VarA.f199965f + "/FTS5IndexMicroMsg_encrypt.db", false, false), z7VarA.f199966g, z7VarA.f199967h);
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7Var, null);
        oVar.f223680a = ((z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L) / 1048576;
        Cursor cursorO = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129185f.o(String.format("SELECT count(docid) FROM %s WHERE type = %d AND subtype = %d", "FTS5MetaContact", 131072, 1), null);
        try {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (cursorWrapper.moveToNext()) {
                j16 = cursorWrapper.getLong(0);
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
            } else {
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
                j16 = 0;
            }
            oVar.f223681b = j16;
            cursorO = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129185f.o(String.format("SELECT count(docid) FROM %s WHERE type = %d AND subtype = %d", "FTS5MetaContact", 131075, 38), null);
            try {
                CursorWrapper cursorWrapper2 = (CursorWrapper) cursorO;
                if (cursorWrapper2.moveToNext()) {
                    j17 = cursorWrapper2.getLong(0);
                } else {
                    ((com.tencent.mm.plugin.fts.e) cursorO).close();
                    j17 = 0;
                }
                oVar.f223682c = j17;
                cursorO = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129185f.o(String.format("SELECT count(docid) FROM %s WHERE subtype = %d", "FTS5MetaFavorite", 9), null);
                try {
                    CursorWrapper cursorWrapper3 = (CursorWrapper) cursorO;
                    if (cursorWrapper3.moveToNext()) {
                        j18 = cursorWrapper3.getLong(0);
                    } else {
                        ((com.tencent.mm.plugin.fts.e) cursorO).close();
                        j18 = 0;
                    }
                    oVar.f223684e = j18;
                    cursorO = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129185f.o(String.format("SELECT count(docid) FROM %s", "FTS5MetaMessage"), null);
                    try {
                        CursorWrapper cursorWrapper4 = (CursorWrapper) cursorO;
                        long j19 = cursorWrapper4.moveToNext() ? cursorWrapper4.getLong(0) : 0L;
                        ((com.tencent.mm.plugin.fts.e) cursorO).close();
                        oVar.f223683d = j19;
                        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129185f.p(-301L, oVar.f223681b);
                        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129185f.p(-302L, oVar.f223682c);
                        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129185f.p(-303L, oVar.f223684e);
                        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129185f.p(-304L, oVar.f223683d);
                        fs2.u uVar = new fs2.u(this.f129379n);
                        if (this.f129379n.f233121m != null) {
                            x3.h(new m3(this, uVar));
                        }
                        return true;
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }
}

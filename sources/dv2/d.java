package dv2;

import android.database.Cursor;
import com.tencent.stubs.logger.Log;
import gl.p;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.h0;
import xu4.a0;

/* loaded from: classes10.dex */
public final class d extends l0 implements a {

    /* renamed from: f */
    public static final String[] f216486f;

    /* renamed from: d */
    public final a0 f216487d;

    /* renamed from: e */
    public final su2.a f216488e;

    static {
        ArrayList arrayListD = c0.d(l0.getCreateSQLs(b.L, "ApkChannelPatchInfo"));
        String[] INDEX_CREATE = p.f251601u;
        o.f(INDEX_CREATE, "INDEX_CREATE");
        h0.v(arrayListD, INDEX_CREATE);
        f216486f = (String[]) arrayListD.toArray(new String[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a0 storage) {
        super(storage, b.L, "ApkChannelPatchInfo", p.f251601u);
        o.g(storage, "storage");
        this.f216487d = storage;
        this.f216488e = new c(storage);
    }

    @Override // dv2.a
    public b d(String pkgName) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        b bVar;
        o.g(pkgName, "pkgName");
        Cursor cursorA = this.f216487d.a("SELECT * FROM ApkChannelPatchInfo WHERE pkgName = " + a0.q(pkgName), null, 2);
        try {
            if (cursorA.moveToFirst()) {
                bVar = new b();
                bVar.convertFrom(cursorA);
            } else {
                bVar = null;
            }
            ai5.b.a(cursorA, null);
            return bVar;
        } finally {
        }
    }

    @Override // dv2.a
    public void e(String pkgName) {
        o.g(pkgName, "pkgName");
        Log.i("ApkChannelPatchInfoDaoImpl", "delete pkgName = " + pkgName + "  result = " + this.f216487d.delete("ApkChannelPatchInfo", "pkgName = ?", new String[]{pkgName}));
    }

    @Override // dv2.a
    public void pg(b bVar) {
        if (bVar == null) {
            return;
        }
        a0 a0Var = this.f216487d;
        long jN = a0Var.n();
        try {
            this.f216488e.d(bVar);
            a0Var.h(jN);
            StringBuilder sb6 = new StringBuilder("insertOrUpdate patchInfo =");
            sb6.append("pkgName: " + bVar.field_pkgName + "; patchPath: " + bVar.field_patchPath + "newChannelApkPath: " + bVar.field_newChannelApkPath + "; isServerPatch: " + bVar.field_isServerPatch + "; taskStatus: " + bVar.field_taskStatus);
            Log.i("ApkChannelPatchInfoDaoImpl", sb6.toString());
        } catch (Throwable th6) {
            a0Var.h(jN);
            throw th6;
        }
    }
}

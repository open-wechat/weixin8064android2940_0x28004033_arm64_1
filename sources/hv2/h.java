package hv2;

import android.database.Cursor;
import com.tencent.stubs.logger.Log;
import gl.l7;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.h0;
import xu4.a0;

/* loaded from: classes10.dex */
public final class h extends l0 implements f {

    /* renamed from: f */
    public static final String[] f265325f;

    /* renamed from: d */
    public final a0 f265326d;

    /* renamed from: e */
    public final su2.a f265327e;

    static {
        ArrayList arrayListD = c0.d(l0.getCreateSQLs(e.B, "LocalLiteAppConf"));
        String[] INDEX_CREATE = l7.f250784p;
        o.f(INDEX_CREATE, "INDEX_CREATE");
        h0.v(arrayListD, INDEX_CREATE);
        f265325f = (String[]) arrayListD.toArray(new String[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(a0 storage) {
        super(storage, e.B, "LocalLiteAppConf", l7.f250784p);
        o.g(storage, "storage");
        this.f265326d = storage;
        this.f265327e = new g(storage);
    }

    @Override // hv2.f
    public e d(String hostPath) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        e eVar;
        o.g(hostPath, "hostPath");
        Cursor cursorA = this.f265326d.a("SELECT * FROM LocalLiteAppConf WHERE url = " + a0.q(hostPath), null, 2);
        try {
            if (cursorA.moveToFirst()) {
                eVar = new e();
                eVar.convertFrom(cursorA);
            } else {
                eVar = null;
            }
            ai5.b.a(cursorA, null);
            return eVar;
        } finally {
        }
    }

    @Override // hv2.f
    public void e(String hostPath) {
        o.g(hostPath, "hostPath");
        Log.i("GameLocalLiteAppConfDaoImpl", "delete hostPath = " + hostPath + "  result = " + this.f265326d.delete("LocalLiteAppConf", "url = ?", new String[]{hostPath}));
    }

    @Override // hv2.f
    public void rc(e eVar) {
        if (eVar == null) {
            return;
        }
        a0 a0Var = this.f265326d;
        long jN = a0Var.n();
        try {
            this.f265327e.d(eVar);
            a0Var.h(jN);
            StringBuilder sb6 = new StringBuilder("insertOrUpdate liteAppConf =");
            sb6.append("url: " + eVar.field_url + "; appId: " + eVar.field_appid + "path: " + eVar.field_path + "; wepkg_id: " + eVar.field_wepkg_id + "; expire_duration: " + eVar.field_expire_duration + "; refresh_duration: " + eVar.field_refresh_duration);
            Log.i("GameLocalLiteAppConfDaoImpl", sb6.toString());
        } catch (Throwable th6) {
            a0Var.h(jN);
            throw th6;
        }
    }
}

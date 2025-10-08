package xl1;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.k5;
import com.tencent.mm.vfs.x1;
import di5.q;
import gl.d4;
import j65.j;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import wk5.m;
import wk5.t;

/* loaded from: classes10.dex */
public final class a implements j {

    /* renamed from: d */
    public final /* synthetic */ i f424654d;

    /* renamed from: e */
    public final /* synthetic */ String f424655e;

    /* renamed from: f */
    public final /* synthetic */ HashMap f424656f;

    /* renamed from: g */
    public final /* synthetic */ String f424657g;

    /* renamed from: h */
    public final /* synthetic */ q f424658h;

    /* renamed from: i */
    public final /* synthetic */ int[] f424659i;

    public a(i iVar, String str, HashMap map, String str2, q qVar, int[] iArr) {
        this.f424654d = iVar;
        this.f424655e = str;
        this.f424656f = map;
        this.f424657g = str2;
        this.f424658h = qVar;
        this.f424659i = iArr;
    }

    @Override // j65.j
    public Object d(Object obj) throws NumberFormatException {
        Object obj2;
        String str;
        h hVar;
        q qVar;
        int[] iArr;
        long j16;
        x1 x1Var = (x1) obj;
        t tVar = d.f424662a;
        String relPath = x1Var.f199917a;
        o.f(relPath, "relPath");
        m mVarC = tVar.c(relPath);
        if (mVarC != null) {
            try {
                wk5.q qVar2 = (wk5.q) mVarC;
                String str2 = (String) qVar2.a().get(1);
                String str3 = (String) qVar2.a().get(2);
                str = (String) qVar2.a().get(3);
                hVar = new h();
                i iVar = this.f424654d;
                String str4 = this.f424655e;
                HashMap map = this.f424656f;
                String str5 = this.f424657g;
                qVar = this.f424658h;
                iArr = this.f424659i;
                long j17 = Long.parseLong(str3);
                hVar.field_msgId = j17;
                Cursor cursorV1 = iVar.v1(j17, new String[]{"msgType", d4.COL_USERNAME});
                if (cursorV1 == null || !cursorV1.moveToNext()) {
                    j16 = 0;
                } else {
                    j16 = cursorV1.getLong(0);
                    d.b(cursorV1.getString(1));
                    cursorV1.close();
                }
                hVar.field_msgtime = j16;
                if (str4 == null) {
                    synchronized (map) {
                        str4 = (String) map.get(str2);
                    }
                    if (str4 == null) {
                    }
                }
                hVar.field_username = str4;
                hVar.field_path = str5 + x1Var.f199917a;
                hVar.field_size = x1Var.f199919c;
                obj2 = null;
            } catch (Exception e16) {
                e = e16;
                obj2 = null;
                m2.n("MicroMsg.C2CDirToWxFileIndex", e, "Cannot parse WxFileIndex", new Object[0]);
                return obj2;
            }
            try {
                hVar.field_hash = null;
                hVar.field_diskSpace = x1Var.f199920d;
                k5 k5Var = x1Var instanceof k5 ? (k5) x1Var : null;
                hVar.G0(k5Var != null ? k5Var.f199715h : null);
                hVar.field_subIdx = 0;
                hVar.field_flags = 4611686018427387904L;
                if (!((Boolean) qVar.invoke(hVar, x1Var, str)).booleanValue()) {
                    return null;
                }
                if (iArr != null) {
                    if (!h.F0(iArr, hVar.field_msgSubType)) {
                        return null;
                    }
                }
                return hVar;
            } catch (Exception e17) {
                e = e17;
                m2.n("MicroMsg.C2CDirToWxFileIndex", e, "Cannot parse WxFileIndex", new Object[0]);
                return obj2;
            }
        }
        return null;
    }
}

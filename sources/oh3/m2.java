package oh3;

import android.os.Looper;
import com.tencent.mm.storage.i8;
import com.tencent.thumbplayer.api.TPOptionalID;
import gl.d4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import wq4.zk0;

/* loaded from: classes7.dex */
public class m2 implements Runnable, hb0.s0, com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final mh3.b0 f319772d;

    /* renamed from: e */
    public int f319773e = 0;

    /* renamed from: f */
    public final HashMap f319774f = new HashMap();

    /* renamed from: g */
    public final HashMap f319775g = new HashMap();

    /* renamed from: h */
    public boolean f319776h = false;

    /* renamed from: i */
    public final /* synthetic */ t2 f319777i;

    public m2(t2 t2Var, mh3.b0 b0Var) {
        this.f319777i = t2Var;
        this.f319772d = b0Var;
        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        aw0.m2.ya().b(this, Looper.getMainLooper());
        rg0.j1.n().f345592b.a(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, this);
    }

    public final boolean a(HashMap map, boolean z16, mh3.b0 b0Var) {
        boolean z17;
        if (map == null) {
            z17 = true;
        } else {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (!Boolean.valueOf(((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()).booleanValue()) {
                    z17 = false;
                    break;
                }
            }
            z17 = true;
        }
        if (!z17 || !z16) {
            return false;
        }
        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        aw0.m2.ya().y(this);
        b0Var.field_type = 2;
        ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ma().update(b0Var, d4.COL_LOCALID);
        ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ka().f(b0Var, false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.tencent.mm.storage.i8 r29) {
        /*
            Method dump skipped, instructions count: 709
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.m2.b(com.tencent.mm.storage.i8):void");
    }

    @Override // hb0.s0
    public void l(hb0.p0 p0Var) {
        hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String str = p0Var.f260401a;
        ((gb0.i1) v0Var).getClass();
        aw0.t2 t2VarG = aw0.b3.g(str);
        mh3.b0 b0Var = this.f319772d;
        if (t2VarG == null) {
            a(null, this.f319776h, b0Var);
            return;
        }
        i8 i8VarCh = sn0.g0.ch(t2VarG.h(), t2VarG.f9977n);
        if (i8VarCh == null || !t2VarG.i()) {
            return;
        }
        HashMap map = this.f319774f;
        map.put(Long.valueOf(i8VarCh.getMsgId()), Boolean.TRUE);
        a(map, this.f319776h, b0Var);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        boolean z16 = n1Var instanceof l0;
        mh3.b0 b0Var = this.f319772d;
        if (!z16) {
            a(null, this.f319776h, b0Var);
            return;
        }
        rg0.j1.n().f345592b.s(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, this);
        HashMap map = this.f319775g;
        HashMap map2 = this.f319774f;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                long jLongValue = ((Long) entry.getKey()).longValue();
                String str2 = ((n2) entry.getValue()).f319782a;
                String str3 = ((n2) entry.getValue()).f319783b;
                if (jLongValue > 0 && !((Boolean) map2.get(Long.valueOf(jLongValue))).booleanValue()) {
                    com.tencent.mm.pluginsdk.model.app.d dVarA = c.a(str2, jLongValue, str3);
                    String str4 = dVarA != null ? dVarA.field_fileFullPath : null;
                    if (str4 != null && str4.length() > 0) {
                        map2.put(Long.valueOf(jLongValue), Boolean.TRUE);
                        Iterator it = b0Var.field_dataProto.f410838f.iterator();
                        while (it.hasNext()) {
                            zk0 zk0Var = (zk0) it.next();
                            if (zk0Var.M1 == jLongValue) {
                                zk0Var.V = dVarA.field_fileFullPath;
                            }
                        }
                    }
                }
            }
        }
        a(map2, this.f319776h, b0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0122  */
    /* JADX WARN: Type inference failed for: r14v2, types: [com.tencent.mm.modelimage.m] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5, types: [int] */
    /* JADX WARN: Type inference failed for: r18v6 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.m2.run():void");
    }
}

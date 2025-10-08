package urgen.ur_54A4;

import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dl2.w;
import dz0.w6;
import fj2.e0;
import fj2.g0;
import gl.d4;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n53.c0;
import pp2.f5;
import r64.a;
import s64.b;
import sf2.r1;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J-\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\b\u000b\u0010\fJ\b\u0010\r\u001a\u00020\nH\u0007\u00a8\u0006\u0010"}, d2 = {"Lurgen/ur_54A4/URS_90C1;", "", "", d4.COL_FINDEROBJECT, "", "UR_75AB", "", "", "commentScene", "downloadType", "Loh5/f0;", "UR_804B", "([[BII)V", "UR_9F7B", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class URS_90C1 {
    public static final URS_90C1 INSTANCE = new URS_90C1();

    private URS_90C1() {
    }

    public static final boolean UR_75AB(byte[] finderObject) {
        o.g(finderObject, "finderObject");
        c0 c0Var = c0.f308945a;
        try {
            f from = new FinderObject().parseFrom(finderObject);
            o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderObject");
            a aVarLb = ((w6) ((f5) n0.c(f5.class))).lb((FinderObject) from);
            String str = aVarLb != null ? aVarLb.f342883s : null;
            if (!(str == null || wk5.n0.K(str))) {
                return w.c(w.f214876a, str, false, false, false, 14, null).field_cacheSize > 0;
            }
            m2.e("MicroMsg.MegaVideoPreloadJavaStatic", "startPreload but mediaId invalid", null);
            return false;
        } catch (Exception unused) {
            m2.e("MicroMsg.MegaVideoPreloadJavaStatic", "startPreload but finderObject invalid", null);
            return false;
        }
    }

    public static final void UR_804B(byte[][] finderObject, int commentScene, int downloadType) {
        o.g(finderObject, "finderObject");
        boolean zCompareAndSet = c0.f308948d.compareAndSet(true, false);
        c0 c0Var = c0.f308945a;
        if (zCompareAndSet) {
            g0 g0VarB = c0Var.b();
            if (g0VarB.f229746k.compareAndSet(true, false)) {
                g0VarB.h();
            }
        }
        ArrayList arrayList = new ArrayList();
        for (byte[] bArr : finderObject) {
            try {
                f from = new FinderObject().parseFrom(bArr);
                o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderObject");
                arrayList.add(new r1(FinderItem.Companion.a((FinderObject) from, 0)));
            } catch (Exception unused) {
                m2.e("MicroMsg.MegaVideoPreloadJavaStatic", "startPreload but finderObject invalid", null);
            }
        }
        if (arrayList.isEmpty()) {
            m2.e("MicroMsg.MegaVideoPreloadJavaStatic", "No valid finder objects to preload", null);
            return;
        }
        m2.j("MicroMsg.MegaVideoPreloadJavaStatic", "startPreload size:" + arrayList.size() + ", commentScene:" + commentScene, null);
        c0Var.b().i(new b(1, -1, commentScene, 3, 0L, null, downloadType == 0 ? 0 : 1, 48, null), arrayList, 0, "MicroMsg.MegaVideoPreloadJavaStatic");
    }

    public static final void UR_9F7B() {
        c0 c0Var = c0.f308945a;
        m2.j("MicroMsg.MegaVideoPreloadJavaStatic", "stopPreload", null);
        if (c0.f308948d.compareAndSet(false, true)) {
            c0 c0Var2 = c0.f308945a;
            g0 g0VarB = c0Var2.b();
            if (g0VarB.f229746k.compareAndSet(false, true)) {
                g0VarB.j("resetRunningTask", new e0(g0VarB));
            }
            c0Var2.b().f();
        }
    }
}

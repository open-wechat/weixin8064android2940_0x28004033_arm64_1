package urgen.ur_0025;

import b94.k;
import b94.l;
import bv4.n0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.unit_rc.BaseObjectDef;
import h74.a;
import h74.b;
import ho4.c0;
import ho4.j0;
import ho4.k0;
import io4.e;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007J\u001a\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0007\u00a8\u0006\u0011"}, d2 = {"Lurgen/ur_0025/UR_95FA;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "active", "", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", WxaLiteAppInfo.KEY_EXTRA_DATA, "Loh5/f0;", "URB_94AE", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "URB_ABD8", "URB_C36B", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class UR_95FA {
    public static final UR_95FA INSTANCE = new UR_95FA();

    private UR_95FA() {
    }

    public static final void URB_94AE(BaseObjectDef obj, boolean z16, int i16, byte[] extraData) {
        o.g(obj, "obj");
        o.g(extraData, "extraData");
        b bVar = (b) ((k) obj);
        if (z16) {
            c0 c0Var = new c0(String.valueOf(i16));
            j0 j0VarIg = ((k0) n0.c(k0.class)).ig(c0Var, new a(c0Var, bVar, i16, extraData));
            boolean z17 = ((e) j0VarIg).f271784c;
            m2.j("MicroMsg.AudioModuleImpl", "scene: " + c0Var + ", gainFocus", null);
            bVar.f259680d = j0VarIg;
            return;
        }
        m2.j("MicroMsg.AudioModuleImpl", "session: " + bVar.f259680d + ", loseFocus", null);
        j0 j0Var = bVar.f259680d;
        if (j0Var != null) {
            ((k0) n0.c(k0.class)).nh(j0Var);
            bVar.f259680d = null;
        }
    }

    public static final void URB_ABD8(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        l lVar = (l) baseObjectDef;
        b bVar = (b) ((k) obj);
        ReentrantLock reentrantLock = bVar.f259682f;
        reentrantLock.lock();
        try {
            bVar.f259681e.add(lVar);
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final void URB_C36B(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        l lVar = (l) baseObjectDef;
        b bVar = (b) ((k) obj);
        ReentrantLock reentrantLock = bVar.f259682f;
        reentrantLock.lock();
        try {
            bVar.f259681e.remove(lVar);
        } finally {
            reentrantLock.unlock();
        }
    }
}

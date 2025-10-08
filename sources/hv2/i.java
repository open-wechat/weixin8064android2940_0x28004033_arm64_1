package hv2;

import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lhv2/i;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Landroid/os/Bundle;", "<init>", "()V", "luggage-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class i implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        IPCString iPCString = (IPCString) obj;
        if (iPCString == null) {
            if (rVar != null) {
                rVar.a(null);
                return;
            }
            return;
        }
        String str = iPCString.f64406d;
        f fVar = (f) n0.c(f.class);
        o.d(str);
        e eVarD = fVar.d(str);
        m mVar = m.f265332a;
        if (eVarD == null) {
            m.a(mVar, str);
            if (rVar != null) {
                rVar.a(null);
                return;
            }
            return;
        }
        boolean z16 = x8.f182599a;
        if (System.currentTimeMillis() - eVarD.field_updateTime > eVarD.field_refresh_duration) {
            m.a(mVar, str);
        } else if (System.currentTimeMillis() - eVarD.field_updateTime > eVarD.field_expire_duration) {
            ((f) n0.c(f.class)).e(str);
        }
        if (!eVarD.field_hasLiteConf) {
            if (rVar != null) {
                rVar.a(null);
            }
        } else if (rVar != null) {
            Bundle bundle = new Bundle();
            bundle.putString("appid", eVarD.field_appid);
            bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, eVarD.field_path);
            bundle.putString("wepkg_id", eVarD.field_wepkg_id);
            rVar.a(bundle);
        }
    }
}

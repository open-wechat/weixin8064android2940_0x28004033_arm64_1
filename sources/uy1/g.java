package uy1;

import android.os.Looper;
import android.os.Message;
import bv4.n0;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import ds.i0;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class g extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f376855a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, Looper looper) {
        super(looper);
        this.f376855a = kVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        k kVar = this.f376855a;
        try {
            if (kVar.f376867n.size() <= 0) {
                return;
            }
            LinkedList linkedList = kVar.f376867n;
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!"*".equals(str)) {
                    ((cs.c) ((i0) n0.c(i0.class))).getClass();
                    com.tencent.mm.pluginsdk.model.app.m mVarI = w.i(str, false, false);
                    if (mVarI == null) {
                        m2.s("MicroMsg.SubCoreExt", "appInfo is null", null);
                    } else if (x8.K0(mVarI.field_appId)) {
                        m2.s("MicroMsg.SubCoreExt", "appId is null", null);
                    } else {
                        com.tencent.mm.storage.x8 x8VarX0 = k.sa().x0(mVarI.field_appId);
                        if (x8VarX0 == null) {
                            m2.s("MicroMsg.SubCoreExt", "openMsgListener is null, appId = %s", mVarI.field_appId);
                        } else {
                            if (!x8.K0(mVarI.field_appId) && (mVarI.field_appInfoFlag & 64) > 0) {
                                if (x8VarX0.field_status != 1) {
                                    x8VarX0.field_status = 1;
                                    k.sa().G0(mVarI.field_appId, x8VarX0);
                                }
                            } else if (x8VarX0.field_status != 0) {
                                x8VarX0.field_status = 0;
                                k.sa().G0(mVarI.field_appId, x8VarX0);
                            }
                        }
                    }
                }
            }
            linkedList.clear();
        } catch (Exception e16) {
            m2.e("MicroMsg.SubCoreExt", "exception in onAppInfoStgChange, %s", e16.getMessage());
        }
    }
}

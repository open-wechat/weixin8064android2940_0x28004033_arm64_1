package vs;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.a3;
import ds.i0;
import gs.m;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes7.dex */
public final class d extends us.a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        String appId;
        String string;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        qn4.c cVar = new qn4.c();
        int i16 = simpleMsgInfo.f236587d;
        cVar.fromXml(simpleMsgInfo.getString(i16 + 13));
        bn4.b bVarM = cVar.m();
        String str = "";
        if (bVarM == null || (appId = bVarM.getString(bVarM.f437858d + 0)) == null) {
            qn4.b bVarK = cVar.k();
            appId = bVarK != null ? bVarK.getAppId() : null;
            if (appId == null) {
                appId = "";
            }
        }
        recordDataItem.j0(appId);
        bn4.b bVarM2 = cVar.m();
        if (bVarM2 != null && (string = bVarM2.getString(bVarM2.f17155e + 11)) != null) {
            str = string;
        }
        recordDataItem.k0(str);
        bn4.b bVarM3 = cVar.m();
        if (bVarM3 != null && bVarM3.getInteger(bVarM3.f17155e + 1) == 1) {
            new us.i().a(simpleMsgInfo, recordDataItem);
            return true;
        }
        Class cls = (Class) ((HashMap) ((n) ((m) n0.c(m.class)).f255560n).getValue()).get(Integer.valueOf(simpleMsgInfo.getInteger(i16 + 5)));
        if (cls != null) {
            Object objNewInstance = cls.getConstructors()[0].newInstance(new Object[0]);
            o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.mm.feature.appmsg.record.IAppMsgRecordBuildXmlApi");
            return ((qs.e) objNewInstance).a(simpleMsgInfo, recordDataItem);
        }
        i0 i0Var = (i0) n0.c(i0.class);
        String appId2 = recordDataItem.getAppId();
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = w.g(appId2);
        if (mVarG == null || !mVarG.k()) {
            new us.i().a(simpleMsgInfo, recordDataItem);
            return true;
        }
        int i17 = recordDataItem.f329097d;
        recordDataItem.set(i17 + 2, 1);
        String strJ = a3.j(R.string.f46419vc);
        o.f(strJ, "getString(...)");
        recordDataItem.set(i17 + 1, strJ);
        return true;
    }
}

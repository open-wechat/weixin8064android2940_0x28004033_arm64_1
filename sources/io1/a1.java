package io1;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class a1 {
    public a1(kotlin.jvm.internal.i iVar) {
    }

    public final List a() {
        JSONObject jSONObject = new JSONObject(r4.G().t("accSizeDetailedInfoJson", ""));
        return ph5.c0.i(Long.valueOf(jSONObject.optLong("mediaSum", -1L)), Long.valueOf(jSONObject.optLong("sizePerMsg", -1L)), Long.valueOf(jSONObject.optLong("realMsgCount", -1L)), Long.valueOf(jSONObject.optLong("otherAccountSize", -1L)), Long.valueOf(jSONObject.optLong("specialSize", -1L)), Long.valueOf(jSONObject.optLong("otherSize", -1L)));
    }

    public final boolean b() {
        return r4.G().i("ReportStorageDetailedTask_TO_RUN", false);
    }
}

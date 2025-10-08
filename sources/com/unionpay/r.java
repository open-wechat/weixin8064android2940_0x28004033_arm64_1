package com.unionpay;

import com.unionpay.utils.UPUtils;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class r implements a0 {

    /* renamed from: a */
    public final /* synthetic */ UPPayWapActivity f204694a;

    public r(UPPayWapActivity uPPayWapActivity) {
        this.f204694a = uPPayWapActivity;
    }

    @Override // com.unionpay.a0
    public final void a(String str, b0 b0Var) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                UPUtils.c(this.f204694a, jSONObject.getString(next), next);
            }
            if (b0Var != null) {
                ((y) b0Var).a(UPPayWapActivity.E6("0", oa.b.SUCCESS, null));
            }
        } catch (Exception e16) {
            if (b0Var != null) {
                ((y) b0Var).a(UPPayWapActivity.E6("1", e16.getMessage(), null));
            }
        }
    }
}

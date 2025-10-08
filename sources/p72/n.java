package p72;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import yc2.p0;
import yc2.q3;

/* loaded from: classes.dex */
public final class n implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public static final n f325625d = new n();

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException {
        if (i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            String string = "";
            for (String str : stringArrayListExtra) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string);
                if (string.length() > 0) {
                    str = ";" + str;
                }
                sb6.append(str);
                string = sb6.toString();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 6);
            jSONObject.put("share_type", 2);
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            bv4.m mVarC = n0.c(p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            p0.Ma((p0) mVarC, q3.H1, string2, 0L, null, null, null, null, null, 252, null);
        }
    }
}

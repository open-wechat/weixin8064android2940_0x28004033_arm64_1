package p72;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.ui.qc;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import yc2.p0;
import yc2.q3;

/* loaded from: classes.dex */
public final class m implements qc {

    /* renamed from: d, reason: collision with root package name */
    public static final m f325624d = new m();

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException {
        if (i17 != -1) {
            return;
        }
        ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>(0);
        }
        Iterator<T> it = stringArrayListExtra.iterator();
        String string = "";
        while (true) {
            if (!it.hasNext()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("share_username", string);
                jSONObject.put("type", 6);
                jSONObject.put("share_type", 1);
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                bv4.m mVarC = n0.c(p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                p0.Ma((p0) mVarC, q3.H1, string2, 0L, null, null, null, null, null, 252, null);
                return;
            }
            String str = (String) it.next();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            if (string.length() > 0) {
                str = ";" + str;
            }
            sb6.append(str);
            string = sb6.toString();
        }
    }
}

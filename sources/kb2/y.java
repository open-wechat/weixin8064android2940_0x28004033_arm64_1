package kb2;

import android.os.Bundle;
import androidx.lifecycle.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import zd2.k4;
import zd2.v0;

/* loaded from: classes.dex */
public final class y implements k0 {

    /* renamed from: d */
    public final /* synthetic */ b0 f288153d;

    public y(b0 b0Var) {
        this.f288153d = b0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        y yVar;
        String string;
        JSONArray jSONArray;
        Bundle bundle = (Bundle) obj;
        m2.j("MicIntercomPlugin", "micSeiLiveData: " + bundle, null);
        if (bundle != null) {
            string = bundle.getString("live_link_mic_info_in_anchor_sei_msg_mt");
            yVar = this;
        } else {
            yVar = this;
            string = null;
        }
        b0 b0Var = yVar.f288153d;
        b0Var.getClass();
        if (x8.K0(string)) {
            jSONArray = new JSONArray();
        } else {
            try {
                jSONArray = new JSONArray(string);
            } catch (JSONException unused) {
                jSONArray = new JSONArray();
            }
        }
        m2.j("MicIntercomPlugin", "anchorMicIntercomSeiHandle : " + jSONArray, null);
        if (jSONArray.length() == 0) {
            ((k4) b0Var.P0(k4.class)).I3(null);
        } else {
            LinkedList linkedList = new LinkedList();
            int length = jSONArray.length();
            boolean z16 = false;
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(DownloadInfo.UID) : null;
                if (strOptString == null) {
                    strOptString = "";
                }
                linkedList.add(new xd2.z(strOptString, "", "", "", "", !ah0.v.y(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("us") : 0, 1)));
            }
            if (!linkedList.isEmpty()) {
                Iterator it = linkedList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (kotlin.jvm.internal.o.b(((xd2.z) it.next()).f422784a, ((v0) b0Var.P0(v0.class)).k5())) {
                            z16 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            m2.j("MicIntercomPlugin", "anchorMicIntercomSeiHandle hasEnterMicInterCom: " + z16, null);
            ((k4) b0Var.P0(k4.class)).I3(linkedList);
        }
        ((k4) b0Var.P0(k4.class)).E3();
        m2.j("MicIntercomPlugin", "EVENT_ANCHOR_NOTIFY_CLOUD_MIXTURE_FOR_FINDER: mListData:" + jSONArray, null);
    }
}

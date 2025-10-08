package tk4;

import android.provider.Settings;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class m implements by0.b {

    /* renamed from: a */
    public final /* synthetic */ q f365259a;

    public m(q qVar) {
        this.f365259a = qVar;
    }

    @Override // by0.b
    public final void a(by0.a aVar, by0.a aVar2) throws JSONException {
        int i16;
        int i17 = aVar2 == null ? -1 : l.f365255a[aVar2.ordinal()];
        if (i17 == 1) {
            i16 = 90;
        } else if (i17 == 2) {
            i16 = -90;
        } else if (i17 == 3) {
            i16 = 0;
        } else if (i17 != 4) {
            return;
        } else {
            i16 = 180;
        }
        q qVar = this.f365259a;
        qVar.f365281j = i16;
        int i18 = qVar.f365281j;
        if (i18 == qVar.f365282k) {
            return;
        }
        qVar.f365282k = i18;
        m2.j(qVar.f365272a, "onOrientationsChange currentOrientation=" + qVar.f365281j, null);
        try {
            JSONObject jSONObjectC = qVar.c();
            jSONObjectC.put("newOrientation", qVar.f365281j);
            qVar.getClass();
            int i19 = Settings.System.getInt(a3.f181960a.getContentResolver(), "accelerometer_rotation", 0);
            m2.j(qVar.f365272a, "accRotation=" + i19, null);
            jSONObjectC.put("sysLock", i19 == 0 ? 1 : 0);
            qVar.a("onOrientationsChange", jSONObjectC);
        } catch (JSONException e16) {
            m2.e(qVar.f365272a, "OnXWebVideoError fail", e16);
        }
    }
}

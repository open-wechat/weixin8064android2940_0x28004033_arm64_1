package tk4;

import android.database.ContentObserver;
import android.os.Handler;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class h extends ContentObserver {

    /* renamed from: a */
    public final WeakReference f365245a;

    /* renamed from: b */
    public final String f365246b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Handler handler, WeakReference weakEventHandler) {
        super(handler);
        kotlin.jvm.internal.o.g(weakEventHandler, "weakEventHandler");
        this.f365245a = weakEventHandler;
        this.f365246b = "MicroMsg.BrightnessObserver";
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z16) throws JSONException {
        try {
            q qVar = (q) this.f365245a.get();
            if (qVar == null) {
                return;
            }
            JSONObject jSONObjectC = qVar.c();
            jSONObjectC.put("selfChange", z16);
            qVar.a("onBrightnessChange", jSONObjectC);
        } catch (JSONException e16) {
            m2.e(this.f365246b, "onBrightnessChange fail  " + e16.getMessage(), null);
        }
    }
}

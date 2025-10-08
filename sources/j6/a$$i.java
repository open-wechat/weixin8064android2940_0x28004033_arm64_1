package j6;

import android.os.Handler;
import com.tencent.mm.sdk.platformtools.r4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final /* synthetic */ class a$$i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f277437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f277438e;

    public /* synthetic */ a$$i(a aVar, String str) {
        this.f277437d = aVar;
        this.f277438e = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        int i16;
        String str = this.f277438e;
        a aVar = this.f277437d;
        aVar.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            i16 = jSONObject.getInt("action");
            try {
                jSONObject.getString("data");
            } catch (JSONException unused) {
            }
        } catch (JSONException unused2) {
            i16 = -1;
        }
        if (i16 == 0) {
            aVar.g();
            return;
        }
        Runnable runnable = aVar.f277417g;
        Handler handler = aVar.f277416f;
        if (i16 == 1) {
            aVar.c();
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, 500L);
            if (a.b.c().f21e != null) {
                r4.H("mmkv_id_amoeba_default").putString("sentinel_main_start", aVar.f277411a);
                return;
            }
            return;
        }
        if (i16 == 2) {
            aVar.c();
            return;
        }
        if (i16 == 5) {
            return;
        }
        if (i16 == 6) {
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, 500L);
        } else {
            ch5.b.a("enricwu", "unknow action : " + i16);
        }
    }
}

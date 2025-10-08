package xe;

import android.content.Context;
import android.webkit.WebResourceResponse;
import com.tencent.mapsdk.internal.rv;

/* loaded from: classes6.dex */
public class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f422834a;

    public a(Context context) {
        this.f422834a = context;
    }

    @Override // xe.c
    public WebResourceResponse a(String str) {
        try {
            return new WebResourceResponse("application/javascript", rv.f32703b, this.f422834a.getAssets().open("LuggageBridge.js"));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // xe.c
    public String b() {
        return "^luggage://bridge$";
    }
}

package b03;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlinx.coroutines.h2;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lb03/x;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class x extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        Context context;
        m2.j("LiteAppJsApiShareFinderShop", "invoke appId:" + str + ",data:" + jSONObject, null);
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        if (weakReferenceK == null || (context = (Activity) weakReferenceK.get()) == null) {
            WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
            context = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
        }
        if (context == null) {
            context = a3.f181960a;
        }
        kotlinx.coroutines.l.d(context instanceof AppCompatActivity ? us4.m.b((AppCompatActivity) context) : h2.f293122d, null, null, new w(context, jSONObject, this, null), 3, null);
    }
}

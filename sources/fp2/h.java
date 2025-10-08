package fp2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import d05.z;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import wq4.wz0;
import zk5.w;

/* loaded from: classes4.dex */
public final class h implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f232599a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f232600b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f232601c;

    public h(Context context, w wVar, i iVar) {
        this.f232599a = context;
        this.f232600b = wVar;
        this.f232601c = iVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        w wVar = this.f232600b;
        AppCompatActivity activity = (AppCompatActivity) this.f232599a;
        o.g(activity, "activity");
        LifecycleScope lifecycleScopeB3 = ((mb3.b) z.f207384a.a(activity).a(mb3.b.class)).B3();
        try {
            String string = ((wz0) fVar.f66523d).getString(12);
            if (string == null) {
                string = "";
            }
            return us4.i.d(lifecycleScopeB3, null, new f(new JSONObject(string), wVar, null), 1, null);
        } catch (Throwable unused) {
            return us4.i.d(lifecycleScopeB3, null, new g(wVar, this.f232601c, null), 1, null);
        }
    }
}

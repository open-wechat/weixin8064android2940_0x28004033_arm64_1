package at2;

import androidx.activity.ComponentActivity;
import com.tencent.mm.sdk.platformtools.m2;
import e80.g1;
import java.util.HashMap;
import kotlin.Result;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;

/* loaded from: classes10.dex */
public final class h implements androidx.activity.result.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f9116a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9117b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0 f9118c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f9119d;

    public h(ComponentActivity componentActivity, String str, h0 h0Var, q qVar) {
        this.f9116a = componentActivity;
        this.f9117b = str;
        this.f9118c = h0Var;
        this.f9119d = qVar;
    }

    @Override // androidx.activity.result.b
    public void a(Object obj) {
        g1 g1Var = (g1) obj;
        androidx.activity.result.h activityResultRegistry = this.f9116a.getActivityResultRegistry();
        kotlin.jvm.internal.o.f(activityResultRegistry, "getActivityResultRegistry(...)");
        String key = this.f9117b;
        kotlin.jvm.internal.o.g(key, "key");
        Integer num = (Integer) ((HashMap) activityResultRegistry.f4916c).get(key);
        int iIntValue = num != null ? num.intValue() : -1;
        m2.j("MicroMsg.GalleryFeatureService", "ActivityResultCallback key:" + key + " requestCode:" + iIntValue, null);
        g1Var.f219658a = iIntValue;
        androidx.activity.result.c cVar = (androidx.activity.result.c) this.f9118c.f292782d;
        if (cVar != null) {
            cVar.b();
        }
        ((r) this.f9119d).resumeWith(Result.m311constructorimpl(g1Var));
    }
}

package d80;

import androidx.activity.ComponentActivity;
import java.util.HashMap;
import kotlin.Result;

/* loaded from: classes10.dex */
public final class a2 implements androidx.activity.result.b {

    /* renamed from: a */
    public final /* synthetic */ ComponentActivity f208832a;

    /* renamed from: b */
    public final /* synthetic */ String f208833b;

    /* renamed from: c */
    public final /* synthetic */ kotlin.jvm.internal.h0 f208834c;

    /* renamed from: d */
    public final /* synthetic */ d2 f208835d;

    /* renamed from: e */
    public final /* synthetic */ kotlinx.coroutines.q f208836e;

    public a2(ComponentActivity componentActivity, String str, kotlin.jvm.internal.h0 h0Var, d2 d2Var, kotlinx.coroutines.q qVar) {
        this.f208832a = componentActivity;
        this.f208833b = str;
        this.f208834c = h0Var;
        this.f208835d = d2Var;
        this.f208836e = qVar;
    }

    @Override // androidx.activity.result.b
    public void a(Object obj) {
        e80.g1 g1Var = (e80.g1) obj;
        androidx.activity.result.h activityResultRegistry = this.f208832a.getActivityResultRegistry();
        kotlin.jvm.internal.o.f(activityResultRegistry, "getActivityResultRegistry(...)");
        String key = this.f208833b;
        kotlin.jvm.internal.o.g(key, "key");
        Integer num = (Integer) ((HashMap) activityResultRegistry.f4916c).get(key);
        int iIntValue = num != null ? num.intValue() : -1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaOptService", "ActivityResultCallback key:" + key + " requestCode:" + iIntValue, null);
        g1Var.f219658a = iIntValue;
        androidx.activity.result.c cVar = (androidx.activity.result.c) this.f208834c.f292782d;
        if (cVar != null) {
            cVar.b();
        }
        this.f208835d.f208850d.remove(key);
        ((kotlinx.coroutines.r) this.f208836e).resumeWith(Result.m311constructorimpl(g1Var));
    }
}

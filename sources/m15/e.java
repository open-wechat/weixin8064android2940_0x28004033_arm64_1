package m15;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.q3;
import f4.g;
import java.util.concurrent.Future;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class e {

    /* renamed from: f, reason: collision with root package name */
    public static final g f301996f = new g(10);

    /* renamed from: a, reason: collision with root package name */
    public final Context f301997a;

    /* renamed from: b, reason: collision with root package name */
    public final q3 f301998b;

    /* renamed from: c, reason: collision with root package name */
    public b f301999c;

    /* renamed from: d, reason: collision with root package name */
    public Future f302000d;

    /* renamed from: e, reason: collision with root package name */
    public final n3 f302001e;

    public e(Context context) {
        o.g(context, "context");
        d dVar = new d(this);
        this.f302001e = dVar;
        this.f301997a = context;
        this.f301998b = new q3(Looper.getMainLooper(), dVar);
    }
}

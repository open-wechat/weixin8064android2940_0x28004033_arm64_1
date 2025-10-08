package d4;

import android.content.Context;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class i implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f208036d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f208037e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f208038f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f208039g;

    public i(String str, Context context, f fVar, int i16) {
        this.f208036d = str;
        this.f208037e = context;
        this.f208038f = fVar;
        this.f208039g = i16;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        try {
            return l.a(this.f208036d, this.f208037e, this.f208038f, this.f208039g);
        } catch (Throwable unused) {
            return new k(-3);
        }
    }
}

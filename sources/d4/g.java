package d4;

import android.content.Context;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class g implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f208031d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f208032e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f208033f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f208034g;

    public g(String str, Context context, f fVar, int i16) {
        this.f208031d = str;
        this.f208032e = context;
        this.f208033f = fVar;
        this.f208034g = i16;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return l.a(this.f208031d, this.f208032e, this.f208033f, this.f208034g);
    }
}

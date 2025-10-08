package fe5;

import java.util.concurrent.Executors;
import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f228425d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Executors.newScheduledThreadPool(Runtime.getRuntime().availableProcessors() * 2);
    }
}

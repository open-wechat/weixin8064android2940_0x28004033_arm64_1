package m82;

import ch0.j;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final j f303331a;

    /* renamed from: b, reason: collision with root package name */
    public final CancellationException f303332b;

    public a(j jVar, CancellationException cancellationException, int i16, kotlin.jvm.internal.i iVar) {
        jVar = (i16 & 1) != 0 ? null : jVar;
        cancellationException = (i16 & 2) != 0 ? null : cancellationException;
        this.f303331a = jVar;
        this.f303332b = cancellationException;
    }

    public String toString() {
        String string;
        j jVar = this.f303331a;
        if (jVar != null && (string = jVar.toString()) != null) {
            return string;
        }
        return "cancelException: " + this.f303332b;
    }
}

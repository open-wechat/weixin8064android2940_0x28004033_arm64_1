package ai5;

import java.io.BufferedReader;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class s implements vk5.l {

    /* renamed from: a, reason: collision with root package name */
    public final BufferedReader f3728a;

    public s(BufferedReader reader) {
        kotlin.jvm.internal.o.g(reader, "reader");
        this.f3728a = reader;
    }

    @Override // vk5.l
    public Iterator iterator() {
        return new r(this);
    }
}

package ai5;

import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes8.dex */
public final class r implements Iterator, ei5.a {

    /* renamed from: d */
    public String f3725d;

    /* renamed from: e */
    public boolean f3726e;

    /* renamed from: f */
    public final /* synthetic */ s f3727f;

    public r(s sVar) {
        this.f3727f = sVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws IOException {
        if (this.f3725d == null && !this.f3726e) {
            String line = this.f3727f.f3728a.readLine();
            this.f3725d = line;
            if (line == null) {
                this.f3726e = true;
            }
        }
        return this.f3725d != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.f3725d;
        this.f3725d = null;
        kotlin.jvm.internal.o.d(str);
        return str;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

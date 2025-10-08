package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class c1 {
    private final Map<String, Object> mBagOfTags = new HashMap();
    private volatile boolean mCleared = false;

    final void clear() {
        this.mCleared = true;
        Map<String, Object> map = this.mBagOfTags;
        if (map != null) {
            synchronized (map) {
                for (Object obj : this.mBagOfTags.values()) {
                    if (obj instanceof Closeable) {
                        try {
                            ((Closeable) obj).close();
                        } catch (IOException e16) {
                            throw new RuntimeException(e16);
                        }
                    }
                }
            }
        }
        onCleared();
    }

    <T> T getTag(String str) {
        T t16;
        Map<String, Object> map = this.mBagOfTags;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            t16 = (T) this.mBagOfTags.get(str);
        }
        return t16;
    }

    public void onCleared() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T setTagIfAbsent(String str, T t16) throws IOException {
        Object obj;
        synchronized (this.mBagOfTags) {
            obj = this.mBagOfTags.get(str);
            if (obj == 0) {
                this.mBagOfTags.put(str, t16);
            }
        }
        if (obj != 0) {
            t16 = obj;
        }
        if (this.mCleared && (t16 instanceof Closeable)) {
            try {
                ((Closeable) t16).close();
            } catch (IOException e16) {
                throw new RuntimeException(e16);
            }
        }
        return t16;
    }
}

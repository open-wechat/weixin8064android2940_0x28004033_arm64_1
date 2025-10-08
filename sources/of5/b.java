package of5;

import com.tencent.shadow.core.common.ILoggerFactory;
import com.tencent.shadow.core.common.Logger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes11.dex */
public class b implements ILoggerFactory {

    /* renamed from: b, reason: collision with root package name */
    public static final b f319366b = new b();

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentMap f319367a = new ConcurrentHashMap();

    @Override // com.tencent.shadow.core.common.ILoggerFactory
    public Logger getLogger(String str) {
        ConcurrentMap concurrentMap = this.f319367a;
        Logger logger = (Logger) ((ConcurrentHashMap) concurrentMap).get(str);
        if (logger != null) {
            return logger;
        }
        a aVar = new a(this, str);
        Logger logger2 = (Logger) ((ConcurrentHashMap) concurrentMap).putIfAbsent(str, aVar);
        return logger2 == null ? aVar : logger2;
    }

    @Override // com.tencent.shadow.core.common.ILoggerFactory
    public long getNativeLogFunc() {
        return 0L;
    }

    @Override // com.tencent.shadow.core.common.ILoggerFactory
    public void init(boolean z16) {
    }
}

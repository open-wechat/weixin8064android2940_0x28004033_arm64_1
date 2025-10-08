package v55;

import com.tencent.mm.sdk.platformtools.f5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes9.dex */
public abstract class q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final f5 f378960a = new f5("MissingMessageListenerRpt", TimeUnit.HOURS.toMillis(48), false, true);

    /* renamed from: b, reason: collision with root package name */
    public static final Set f378961b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    public static final Set f378962c = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public static final Set f378963d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public static final Set f378964e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public static final Lock f378965f;

    /* renamed from: g, reason: collision with root package name */
    public static final Lock f378966g;

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        f378965f = reentrantReadWriteLock.readLock();
        f378966g = reentrantReadWriteLock.writeLock();
    }

    public static boolean a(Object obj) {
        return "NewXmlShowChatRoomAnnouncement".equals(obj) || "RecommendEmotion".equals(obj) || "SafeModuleCfg".equals(obj) || "voipmt_not_friend".equals(obj) || "ShareExtensionSendImgResp".equals(obj) || "ShareExtensionSendAppMsgResp".equals(obj);
    }

    public static void b(String str, Object obj) {
        if (obj == null || a(obj)) {
            return;
        }
        try {
            Set set = f378962c;
            if (((HashSet) set).contains(obj)) {
                return;
            }
            synchronized (set) {
                if (((HashSet) set).contains(obj)) {
                    return;
                }
                try {
                    Lock lock = f378966g;
                    lock.lock();
                    ((HashSet) set).add(obj);
                    lock.unlock();
                } catch (Throwable th6) {
                    f378966g.unlock();
                    throw th6;
                }
            }
        } catch (Throwable th7) {
            m2.n("MicroMsg.MissingMessageListenerReporter", th7, "fail to call reportMissingINewXmlReceived(%s,%s)", str, obj);
        }
    }

    public static void c(String str, Object obj) {
        if (obj == null || a(obj)) {
            return;
        }
        try {
            Set set = f378963d;
            if (((HashSet) set).contains(obj)) {
                return;
            }
            synchronized (set) {
                if (((HashSet) set).contains(obj)) {
                    return;
                }
                ((HashSet) set).add(obj);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.MissingMessageListenerReporter", th6, "fail to call reportMissingISysCmdMsgNewXmlListener(%s,%s)", str, obj);
        }
    }
}

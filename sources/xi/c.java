package xi;

import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.util.SparseBooleanArray;
import com.tencent.matrix.trace.core.AppMethodBeat;
import com.tencent.mm.sdk.platformtools.m2;
import de5.j;
import java.lang.reflect.Field;
import ql3.f;

/* loaded from: classes11.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f423926a = false;

    /* renamed from: b, reason: collision with root package name */
    public static int f423927b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static j f423928c = null;

    /* renamed from: d, reason: collision with root package name */
    public static String f423929d = "";

    /* renamed from: e, reason: collision with root package name */
    public static volatile SparseBooleanArray f423930e = new SparseBooleanArray(5);

    /* renamed from: f, reason: collision with root package name */
    public static int f423931f = -1;

    /* renamed from: g, reason: collision with root package name */
    public static volatile boolean f423932g = true;

    public static void a(int i16) throws InterruptedException {
        f423927b = 0;
        int i17 = 0;
        while (i17 < 10) {
            m2.j("SyncBarrierWatchDogPlus", "startCheckStrictly, token = %d, checkCount = %d ", Integer.valueOf(i16), Integer.valueOf(i17));
            i17++;
            if (i16 != b()) {
                m2.j("SyncBarrierWatchDogPlus", "token != lastToken, just break", null);
                return;
            }
            b bVar = new b(Looper.getMainLooper());
            Message messageObtain = Message.obtain();
            boolean z16 = true;
            messageObtain.setAsynchronous(true);
            messageObtain.setTarget(bVar);
            messageObtain.arg1 = 0;
            Message messageObtain2 = Message.obtain();
            messageObtain2.arg1 = 1;
            bVar.sendMessage(messageObtain);
            bVar.sendMessage(messageObtain2);
            if (f423927b > 3) {
                m2.j("SyncBarrierWatchDogPlus", "Maybe happens a barrier leak, token = %d, barrierCount = barrierCount", Integer.valueOf(i16), Integer.valueOf(f423927b));
                if (i16 == b()) {
                    c(i16, 21, 11);
                } else {
                    c(i16, 20, 10);
                }
            } else {
                z16 = false;
            }
            if (z16) {
                return;
            } else {
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public static int b() throws NoSuchFieldException, SecurityException {
        try {
            MessageQueue queue = Looper.getMainLooper().getQueue();
            Field declaredField = queue.getClass().getDeclaredField("mMessages");
            declaredField.setAccessible(true);
            Message message = (Message) declaredField.get(queue);
            if (message == null || message.getTarget() != null) {
                return -1;
            }
            return message.arg1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static void c(int i16, int i17, int i18) {
        if (f423930e.get(i16)) {
            return;
        }
        f423930e.put(i16, true);
        f fVar = f.INSTANCE;
        fVar.idkeyStat(1470L, i17, 1L, true);
        String visibleScene = AppMethodBeat.getVisibleScene();
        if (visibleScene == null) {
            visibleScene = "";
        }
        m2.j("SyncBarrierWatchDogPlus", "sync barrier leak happens in scene : %s, type : %d", visibleScene, Integer.valueOf(i18));
        fVar.c(20739, visibleScene, Integer.valueOf(i18));
    }
}

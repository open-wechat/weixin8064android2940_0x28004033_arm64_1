package cd3;

import android.os.Handler;
import android.os.Message;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public final class k implements Handler.Callback {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f23083d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler.Callback f23084e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f23085f;

    public k(u uVar, Object obj, Handler.Callback callback) {
        this.f23085f = uVar;
        this.f23083d = new WeakReference(obj);
        this.f23084e = callback;
    }

    public final boolean a(Message message) {
        Handler.Callback callback = this.f23084e;
        if (callback != null) {
            return callback.handleMessage(message);
        }
        return false;
    }

    public final int b(Message message) {
        int i16 = message.what;
        switch (i16) {
            case 1:
            case 2:
            case 4:
            case 6:
                break;
            case 3:
            case 5:
                return ((Integer) k0.e(message.obj, "argi1")).intValue();
            default:
                switch (i16) {
                    case TXLiveConstants.PUSH_EVT_ROOM_USERLIST /* 1020 */:
                        break;
                    case TXLiveConstants.PUSH_EVT_ROOM_NEED_REENTER /* 1021 */:
                    case TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED /* 1022 */:
                        return message.arg2;
                    case 1023:
                        return ((Integer) k0.e(message.obj, "argi2")).intValue();
                    default:
                        return 0;
                }
        }
        return ((Integer) k0.e(message.obj, "argi3")).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[Catch: all -> 0x017f, TRY_ENTER, TryCatch #0 {all -> 0x017f, blocks: (B:6:0x0017, B:8:0x0024, B:10:0x002e, B:20:0x0055, B:22:0x0069, B:24:0x0073, B:26:0x007b, B:28:0x0085, B:35:0x0096, B:37:0x009a, B:50:0x00e6, B:52:0x00fa, B:54:0x0110, B:55:0x0112, B:56:0x0115, B:58:0x0119, B:59:0x0130, B:60:0x0133, B:63:0x013d, B:62:0x0137, B:64:0x0140, B:69:0x0158, B:71:0x0162, B:68:0x014c, B:43:0x00a9, B:49:0x00cf, B:45:0x00ae, B:46:0x00bb, B:47:0x00be, B:48:0x00c1, B:16:0x0045, B:15:0x003c, B:17:0x004a), top: B:77:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a A[Catch: all -> 0x017f, TryCatch #0 {all -> 0x017f, blocks: (B:6:0x0017, B:8:0x0024, B:10:0x002e, B:20:0x0055, B:22:0x0069, B:24:0x0073, B:26:0x007b, B:28:0x0085, B:35:0x0096, B:37:0x009a, B:50:0x00e6, B:52:0x00fa, B:54:0x0110, B:55:0x0112, B:56:0x0115, B:58:0x0119, B:59:0x0130, B:60:0x0133, B:63:0x013d, B:62:0x0137, B:64:0x0140, B:69:0x0158, B:71:0x0162, B:68:0x014c, B:43:0x00a9, B:49:0x00cf, B:45:0x00ae, B:46:0x00bb, B:47:0x00be, B:48:0x00c1, B:16:0x0045, B:15:0x003c, B:17:0x004a), top: B:77:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1 A[Catch: all -> 0x017f, TryCatch #0 {all -> 0x017f, blocks: (B:6:0x0017, B:8:0x0024, B:10:0x002e, B:20:0x0055, B:22:0x0069, B:24:0x0073, B:26:0x007b, B:28:0x0085, B:35:0x0096, B:37:0x009a, B:50:0x00e6, B:52:0x00fa, B:54:0x0110, B:55:0x0112, B:56:0x0115, B:58:0x0119, B:59:0x0130, B:60:0x0133, B:63:0x013d, B:62:0x0137, B:64:0x0140, B:69:0x0158, B:71:0x0162, B:68:0x014c, B:43:0x00a9, B:49:0x00cf, B:45:0x00ae, B:46:0x00bb, B:47:0x00be, B:48:0x00c1, B:16:0x0045, B:15:0x003c, B:17:0x004a), top: B:77:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0119 A[Catch: all -> 0x017f, TryCatch #0 {all -> 0x017f, blocks: (B:6:0x0017, B:8:0x0024, B:10:0x002e, B:20:0x0055, B:22:0x0069, B:24:0x0073, B:26:0x007b, B:28:0x0085, B:35:0x0096, B:37:0x009a, B:50:0x00e6, B:52:0x00fa, B:54:0x0110, B:55:0x0112, B:56:0x0115, B:58:0x0119, B:59:0x0130, B:60:0x0133, B:63:0x013d, B:62:0x0137, B:64:0x0140, B:69:0x0158, B:71:0x0162, B:68:0x014c, B:43:0x00a9, B:49:0x00cf, B:45:0x00ae, B:46:0x00bb, B:47:0x00be, B:48:0x00c1, B:16:0x0045, B:15:0x003c, B:17:0x004a), top: B:77:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0137 A[Catch: all -> 0x017f, TryCatch #0 {all -> 0x017f, blocks: (B:6:0x0017, B:8:0x0024, B:10:0x002e, B:20:0x0055, B:22:0x0069, B:24:0x0073, B:26:0x007b, B:28:0x0085, B:35:0x0096, B:37:0x009a, B:50:0x00e6, B:52:0x00fa, B:54:0x0110, B:55:0x0112, B:56:0x0115, B:58:0x0119, B:59:0x0130, B:60:0x0133, B:63:0x013d, B:62:0x0137, B:64:0x0140, B:69:0x0158, B:71:0x0162, B:68:0x014c, B:43:0x00a9, B:49:0x00cf, B:45:0x00ae, B:46:0x00bb, B:47:0x00be, B:48:0x00c1, B:16:0x0045, B:15:0x003c, B:17:0x004a), top: B:77:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0140 A[Catch: all -> 0x017f, TryCatch #0 {all -> 0x017f, blocks: (B:6:0x0017, B:8:0x0024, B:10:0x002e, B:20:0x0055, B:22:0x0069, B:24:0x0073, B:26:0x007b, B:28:0x0085, B:35:0x0096, B:37:0x009a, B:50:0x00e6, B:52:0x00fa, B:54:0x0110, B:55:0x0112, B:56:0x0115, B:58:0x0119, B:59:0x0130, B:60:0x0133, B:63:0x013d, B:62:0x0137, B:64:0x0140, B:69:0x0158, B:71:0x0162, B:68:0x014c, B:43:0x00a9, B:49:0x00cf, B:45:0x00ae, B:46:0x00bb, B:47:0x00be, B:48:0x00c1, B:16:0x0045, B:15:0x003c, B:17:0x004a), top: B:77:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0146  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean handleMessage(android.os.Message r15) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cd3.k.handleMessage(android.os.Message):boolean");
    }
}

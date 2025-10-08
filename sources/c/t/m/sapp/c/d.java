package c.t.m.sapp.c;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public static d f18864a;

    /* renamed from: b, reason: collision with root package name */
    public Context f18865b;

    /* renamed from: c, reason: collision with root package name */
    public Map<String, FileChannel> f18866c;

    public d(Context context) {
        this.f18866c = null;
        this.f18865b = context;
        this.f18866c = new HashMap(5);
    }

    public static synchronized d a(Context context) {
        if (f18864a == null) {
            f18864a = new d(context);
        }
        return f18864a;
    }

    public synchronized boolean b(String str) {
        if (str != null) {
            if (str.trim().length() > 0) {
                File fileA = a(str);
                if (fileA == null) {
                    return true;
                }
                try {
                    FileChannel channel = this.f18866c.get(str);
                    if (channel == null || !channel.isOpen()) {
                        channel = new FileOutputStream(fileA).getChannel();
                        this.f18866c.put(str, channel);
                    }
                    FileLock fileLockLock = channel.lock();
                    if (fileLockLock != null) {
                        if (fileLockLock.isValid()) {
                            return true;
                        }
                    }
                } catch (Throwable unused) {
                }
                return false;
            }
        }
        return false;
    }

    public synchronized void c(String str) {
        if (str != null) {
            if (str.trim().length() > 0) {
                try {
                    FileChannel fileChannel = this.f18866c.get(str);
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public synchronized File a(String str) {
        File file;
        try {
            file = new File(this.f18865b.getFilesDir(), "TencentLocationCoverSDK_sapp_" + str + ".lock");
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException unused) {
            file = null;
        }
        return file;
    }
}

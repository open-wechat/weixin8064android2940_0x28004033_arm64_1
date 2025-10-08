package ql;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.HandlerThread;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import vn.v1;

/* loaded from: classes10.dex */
public class o {

    /* renamed from: e */
    public q3 f337883e;

    /* renamed from: a */
    public boolean f337879a = false;

    /* renamed from: b */
    public MediaPlayer f337880b = null;

    /* renamed from: d */
    public final q3 f337882d = new f(this, Looper.getMainLooper());

    /* renamed from: c */
    public Context f337881c = a3.f181960a;

    public o() throws Throwable {
        String str = null;
        String str2 = z2.f184811a + "deviceconfig.cfg";
        m2.j("MicroMsg.ServerConfigInfoStorage", "readConfigFromLocalFile, path: %s, isExist: %s", str2, Boolean.valueOf(w6.k(str2)));
        if (w6.k(str2)) {
            byte[] bArrO = w6.O(str2, 0, -1);
            if (!x8.M0(bArrO)) {
                String str3 = new String(bArrO, Charset.defaultCharset());
                if (!x8.K0(str3)) {
                    str = str3;
                }
            }
        }
        v1.a(str);
    }

    public synchronized void a(String str, boolean z16, boolean z17) {
        if (this.f337883e == null) {
            m2.j("MicroMsg.Notification.Tool.Sound", "playSound playHandler == null", null);
            int i16 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a("playSoundThread", 0);
            handlerThreadA.start();
            this.f337883e = new q3(handlerThreadA.getLooper());
        }
        this.f337883e.post(new g(this, str, z16, z17));
    }

    public final void b(MediaPlayer mediaPlayer, String str, boolean z16, boolean z17) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Uri uriB;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (x8.K0(str)) {
            uriB = RingtoneManager.getDefaultUri(2);
        } else if (z17) {
            uriB = i1.b(this.f337881c, r6.j(new File(str)));
        } else if (z16) {
            AssetFileDescriptor assetFileDescriptorOpenFd = this.f337881c.getAssets().openFd(str);
            mediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
            assetFileDescriptorOpenFd.close();
            uriB = null;
        } else {
            uriB = Uri.parse(str);
        }
        if (uriB != null) {
            try {
                mediaPlayer.setDataSource(this.f337881c, uriB);
            } catch (IOException unused) {
                if (x8.K0(str)) {
                    m2.j("MicroMsg.Notification.Tool.Sound", "setPlayerDataSource IOException soundUri:%s, isAsset:%s", str, Boolean.valueOf(z16));
                } else {
                    mediaPlayer.setDataSource(this.f337881c, RingtoneManager.getDefaultUri(2));
                }
            }
        }
        m2.j("MicroMsg.Notification.Tool.Sound", "summeranrt setPlayerDataSource tid[%d] [%d]ms", Long.valueOf(Thread.currentThread().getId()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}

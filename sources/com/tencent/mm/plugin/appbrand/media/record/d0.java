package com.tencent.mm.plugin.appbrand.media.record;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;

/* loaded from: classes11.dex */
public abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static c0 f80867a = new b0();

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return "aac".equalsIgnoreCase(str) || "mp3".equalsIgnoreCase(str) || "wav".equalsIgnoreCase(str) || "pcm".equalsIgnoreCase(str);
    }

    public static boolean b(String str) {
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m()) {
            try {
                m2.j("MicroMsg.Record.AudioRecordUtil", "new audio file", null);
                return r6Var.k();
            } catch (IOException e16) {
                m2.n("MicroMsg.Record.AudioRecordUtil", e16, "prepareCacheFile", new Object[0]);
                return false;
            } catch (Exception e17) {
                m2.n("MicroMsg.Record.AudioRecordUtil", e17, "prepareCacheFile", new Object[0]);
                return false;
            }
        }
        m2.j("MicroMsg.Record.AudioRecordUtil", "delete audio file", null);
        r6Var.l();
        try {
            return r6Var.k();
        } catch (IOException e18) {
            m2.n("MicroMsg.Record.AudioRecordUtil", e18, "prepareCacheFile", new Object[0]);
            return false;
        } catch (Exception e19) {
            m2.n("MicroMsg.Record.AudioRecordUtil", e19, "prepareCacheFile", new Object[0]);
            return false;
        }
    }
}

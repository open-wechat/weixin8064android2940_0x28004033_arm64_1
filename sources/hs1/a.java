package hs1;

import android.os.FileObserver;
import com.tencent.mm.plugin.appbrand.jsapi.y9;
import com.tencent.mm.sdk.platformtools.m2;
import rj.w;

/* loaded from: classes8.dex */
public class a extends FileObserver {

    /* renamed from: a, reason: collision with root package name */
    public final String f264687a;

    public a(String str) {
        super(w.a(str, false), y9.CTRL_INDEX);
        this.f264687a = str;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i16, String str) {
        if (str == null) {
            m2.e("DownloadsObserver", "path should be null", null);
            return;
        }
        String str2 = this.f264687a + str;
        if (i16 == 8) {
            m2.j("DownloadsObserver", "close write file: %s", str2);
            return;
        }
        if (i16 == 32) {
            m2.j("DownloadsObserver", "open file: %s", str2);
        } else if (i16 == 64) {
            m2.j("DownloadsObserver", "move from file: %s", str2);
        } else {
            if (i16 != 512) {
                return;
            }
            m2.j("DownloadsObserver", "delete file: %s", str2);
        }
    }
}

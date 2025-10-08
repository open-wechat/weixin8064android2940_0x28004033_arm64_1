package kk3;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* loaded from: classes7.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f290960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f290961e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f290962f;

    public o(String str, String str2, long j16) {
        this.f290960d = str;
        this.f290961e = str2;
        this.f290962f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterable<x1> iterableT;
        StringBuilder sb6;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
        String str = this.f290960d;
        if (TextUtils.isEmpty(str) || !w6.k(str) || (iterableT = w6.t(str, false)) == null) {
            return;
        }
        for (x1 x1Var : iterableT) {
            String relPath = x1Var.f199917a;
            kotlin.jvm.internal.o.f(relPath, "relPath");
            if (wk5.n0.y(relPath, this.f290961e, false)) {
                long j16 = x1Var.f199921e;
                Date date = new Date(j16);
                String str2 = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis() - j16));
                char cX0 = wk5.p0.x0(str);
                String str3 = x1Var.f199917a;
                if (cX0 == '/') {
                    sb6 = new StringBuilder();
                    sb6.append(str);
                } else {
                    sb6 = new StringBuilder();
                    sb6.append(str);
                    sb6.append(File.separator);
                }
                sb6.append(str3);
                String string = sb6.toString();
                m2.j("MicroMsg.MediaFileUtil", "print file path:" + string + " data:" + date + " time:" + j16 + " exist:" + str2, null);
                if (System.currentTimeMillis() - j16 >= this.f290962f) {
                    m2.j("MicroMsg.MediaFileUtil", "delete file path:" + string, null);
                    c0.f290904a.j(string);
                }
            }
        }
    }
}

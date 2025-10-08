package e70;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.tencent.mm.app.r2;
import com.tencent.mm.feature.performance.c2;
import com.tencent.mm.plugin.battery.BackgroundActivationsListener;
import com.tencent.mm.plugin.performance.elf.MainProcessChecker;
import com.tencent.mm.plugin.performance.watchdogs.b0;
import com.tencent.mm.plugin.performance.watchdogs.v0;
import com.tencent.mm.sdk.platformtools.a3;
import s3.l1;

/* loaded from: classes6.dex */
public class n implements r2 {
    @Override // com.tencent.mm.app.r2
    public Handler getHandler() {
        return null;
    }

    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        boolean zContains = false;
        oe3.i.a(MainProcessChecker.class).j(false);
        b0.A.l(false);
        v0.f144334g.f144335d = false;
        if (c2.f63589g != null) {
            c2.f63589g.onAppBackground(str);
        }
        Context context = a3.f181960a;
        if (vs4.c.a()) {
            try {
                zContains = l1.b(context).contains(context.getPackageName());
            } catch (Exception unused) {
            }
            if (zContains) {
                try {
                    context.startService(new Intent(context, (Class<?>) BackgroundActivationsListener.class));
                } catch (Exception unused2) {
                }
            }
        }
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        boolean zContains;
        oe3.i.a(MainProcessChecker.class).j(true);
        b0.A.l(true);
        v0.f144334g.f144335d = true;
        if (c2.f63589g != null) {
            c2.f63589g.onAppForeground(str);
        }
        Context context = a3.f181960a;
        if (vs4.c.a()) {
            try {
                zContains = l1.b(context).contains(context.getPackageName());
            } catch (Exception unused) {
                zContains = false;
            }
            if (zContains) {
                try {
                    context.stopService(new Intent(context, (Class<?>) BackgroundActivationsListener.class));
                } catch (Exception unused2) {
                }
            }
        }
    }
}

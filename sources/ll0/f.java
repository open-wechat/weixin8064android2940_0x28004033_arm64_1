package ll0;

import com.tencent.matrix.lifecycle.p;
import com.tencent.matrix.lifecycle.q;
import com.tencent.matrix.lifecycle.supervisor.j0;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;
import ph5.c0;

/* loaded from: classes11.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final q f298676a;

    static {
        String pkgName = a3.f181961b;
        boolean zI = pg.a.i("clicfg_matrix_lifecycle_process_supervisor_enable", true);
        o.f(pkgName, "pkgName");
        f298676a = new q(new j0(zI, false, c0.d(pkgName, pkgName.concat(":push"), pkgName.concat(":tools"), pkgName.concat(":appbrand0"), pkgName.concat(":appbrand1"), pkgName.concat(":appbrand2"), pkgName.concat(":appbrand3"), pkgName.concat(":appbrand4"), pkgName.concat(":sandbox"), pkgName.concat(":exdevice"), pkgName.concat(":support"), pkgName.concat(":cuploader"), pkgName.concat(":patch"), pkgName.concat(":hotpot.."), pkgName.concat(":fallback"), pkgName.concat(":dexopt"), pkgName.concat(":recovery"), pkgName.concat(":nospace"), pkgName.concat(":jectl"), pkgName.concat(":opengl_detector"), pkgName.concat(":rubbishbin"), pkgName.concat(":isolated_process0"), pkgName.concat(":isolated_process1"), pkgName.concat(":res_can_worker"), pkgName.concat(":extmig"), pkgName.concat(":backtrace__"), pkgName.concat(":TMAssistantDownloadSDKService"), pkgName.concat(":switch"), pkgName.concat(":hld"), pkgName.concat(":playcore_missing_splits_activity"), pkgName.concat(":hldfl"), pkgName.concat(":magic_emoji"))), true, true, new p(!((Boolean) ((n) h.a(a.f298672d)).getValue()).booleanValue() ? null : new b(new LinkedBlockingQueue(), new rd5.d()), 5, 30L, c.f298673d, d.f298674d), true);
    }
}

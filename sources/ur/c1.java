package ur;

import com.tencent.mm.console.CommandLine;
import com.tencent.mm.plugin.zero.LoadProtocolJNIService;
import com.tencent.mm.sdk.platformtools.a3;
import nt0.w7;

@cv4.b(dependencies = {com.tencent.mm.plugin.zero.n1.class, LoadProtocolJNIService.class})
/* loaded from: classes9.dex */
public class c1 extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public volatile w7 f375170d;

    /* renamed from: e, reason: collision with root package name */
    public final CommandLine f375171e = new CommandLine();

    public w7 aa() {
        if (this.f375170d == null) {
            synchronized (this) {
                if (this.f375170d == null) {
                    this.f375170d = new com.tencent.mm.booter.notification.x(a3.f181960a.getApplicationContext());
                }
            }
        }
        return this.f375170d;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0613 A[Catch: all -> 0x0620, TRY_LEAVE, TryCatch #1 {all -> 0x0620, blocks: (B:138:0x05fe, B:141:0x0613), top: B:158:0x05fe }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0683 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[SYNTHETIC] */
    @Override // bv4.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.content.Context r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1681
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ur.c1.onCreate(android.content.Context):void");
    }
}

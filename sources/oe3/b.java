package oe3;

import android.content.Intent;
import android.os.Process;
import com.tencent.mm.app.z;
import com.tencent.mm.plugin.performance.elf.AbstractProcessChecker;
import com.tencent.mm.plugin.performance.elf.ElfCheckRequest;
import com.tencent.mm.plugin.performance.elf.ToolProcessChecker;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;

/* loaded from: classes6.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f319177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractProcessChecker f319178e;

    public b(AbstractProcessChecker abstractProcessChecker, Intent intent) {
        this.f319178e = abstractProcessChecker;
        this.f319177d = intent;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        Intent intent = this.f319177d;
        if ("ACTION_ELF_CHECK".equals(intent.getAction())) {
            ElfCheckRequest elfCheckRequest = (ElfCheckRequest) intent.getParcelableExtra("MicroMsg.ElfCheckRequest");
            if (elfCheckRequest == null) {
                m2.s("MicroMsg.AbstractProcessChecker", "pass this check,because request is null! ????", null);
                return;
            }
            long jMyPid = Process.myPid();
            long j16 = elfCheckRequest.f144165d;
            AbstractProcessChecker abstractProcessChecker = this.f319178e;
            boolean zL = abstractProcessChecker.l(jMyPid, j16);
            abstractProcessChecker.getClass();
            String str = z.f51272c;
            Boolean boolValueOf = Boolean.valueOf(zL);
            abstractProcessChecker.getClass();
            m2.j("MicroMsg.AbstractProcessChecker", "[onReceive] begin to check process[%s] isCanKill:%s isNeedReCall:%s", str, boolValueOf, Boolean.valueOf(!(abstractProcessChecker instanceof ToolProcessChecker)));
            if (zL) {
                abstractProcessChecker.i();
            } else {
                abstractProcessChecker.o(false);
            }
        }
    }
}

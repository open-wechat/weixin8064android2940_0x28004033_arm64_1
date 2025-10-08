package com.tencent.mm.plugin.performance.elf;

import android.app.ActivityManager;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Debug;
import android.os.Process;
import com.tencent.mm.plugin.performance.elf.AbstractProcessChecker;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import d70.a;
import d70.g;
import di5.l;
import di5.p;
import iw1.d0;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import oe3.c;
import oe3.j;
import ol0.b;
import ql3.f;

/* loaded from: classes11.dex */
public abstract class AbstractProcessChecker extends BroadcastReceiver {

    /* renamed from: j */
    public static final /* synthetic */ int f144154j = 0;

    /* renamed from: a */
    public q3 f144155a;

    /* renamed from: b */
    public final c f144156b;

    /* renamed from: c */
    public int f144157c;

    /* renamed from: d */
    public long f144158d;

    /* renamed from: e */
    public String f144159e;

    /* renamed from: f */
    public int f144160f;

    /* renamed from: g */
    public long f144161g;

    /* renamed from: h */
    public String f144162h;

    /* renamed from: i */
    public boolean f144163i;

    public AbstractProcessChecker() {
        c cVar = new c(this, null);
        this.f144156b = cVar;
        this.f144157c = 0;
        this.f144158d = 0L;
        this.f144159e = null;
        this.f144160f = 0;
        this.f144161g = 0L;
        this.f144162h = null;
        this.f144163i = true;
        ((Application) a3.f181960a).registerActivityLifecycleCallbacks(cVar);
        if (ElfCallUpReceiver.f144164a > 0) {
            k(Process.myPid(), ElfCallUpReceiver.f144164a);
        } else {
            m2.s(e(), "not processElf call up!", null);
        }
    }

    public static long b() throws Throwable {
        try {
            String strD = d(String.format("/proc/%s/schedstat", Integer.valueOf(Process.myPid())));
            if (strD == null) {
                return -1L;
            }
            return x8.E1(strD.replaceAll("\n", "").split(" ")[2]);
        } catch (Exception unused) {
            return -2L;
        }
    }

    public static String d(String str) throws Throwable {
        Throwable th6;
        InputStream inputStreamE;
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        BufferedReader bufferedReader = null;
        try {
            inputStreamE = w6.E(z7VarA, com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null));
            try {
                StringBuilder sb6 = new StringBuilder();
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStreamE));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            sb6.append(line);
                            sb6.append('\n');
                        } catch (Throwable th7) {
                            th = th7;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                    String string = sb6.toString();
                    if (inputStreamE != null) {
                        inputStreamE.close();
                    }
                    return string;
                } catch (Throwable th8) {
                    th = th8;
                }
            } catch (Throwable th9) {
                th6 = th9;
                if (inputStreamE != null) {
                    inputStreamE.close();
                }
                throw th6;
            }
        } catch (Throwable th10) {
            th6 = th10;
            inputStreamE = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0039, code lost:
    
        r5 = r1[12];
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long f() {
        /*
            java.lang.String r0 = "\\d+"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            int r1 = android.os.Process.myPid()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "/proc/%s/status"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r2 = 0
            java.lang.String r1 = d(r1)     // Catch: java.lang.Exception -> L3e
            java.lang.String r1 = r1.trim()     // Catch: java.lang.Exception -> L3e
            java.lang.String r3 = "\n"
            java.lang.String[] r1 = r1.split(r3)     // Catch: java.lang.Exception -> L3e
            int r3 = r1.length     // Catch: java.lang.Exception -> L3e
            r4 = r2
        L29:
            if (r4 >= r3) goto L39
            r5 = r1[r4]     // Catch: java.lang.Exception -> L3e
            java.lang.String r6 = "VmSize"
            boolean r6 = r5.startsWith(r6)     // Catch: java.lang.Exception -> L3e
            if (r6 == 0) goto L36
            goto L40
        L36:
            int r4 = r4 + 1
            goto L29
        L39:
            r3 = 12
            r5 = r1[r3]     // Catch: java.lang.Exception -> L3e
            goto L40
        L3e:
            java.lang.String r5 = ""
        L40:
            java.util.regex.Matcher r0 = r0.matcher(r5)
            boolean r1 = r0.find()
            if (r1 == 0) goto L57
            java.lang.String r0 = r0.group()
            int r0 = com.tencent.mm.sdk.platformtools.x8.D1(r0, r2)
            long r0 = (long) r0
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r2
            return r0
        L57:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.performance.elf.AbstractProcessChecker.f():long");
    }

    public abstract long a();

    public String c() {
        long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize();
        if (nativeHeapAllocatedSize == 0) {
            nativeHeapAllocatedSize = Debug.getNativeHeapSize() - Debug.getNativeHeapFreeSize();
        }
        return String.format("ProcessEfl found exception!kill process[%s] %s %s %s", Integer.valueOf(Process.myPid()), Long.valueOf(f()), Long.valueOf(nativeHeapAllocatedSize), Long.valueOf(Runtime.getRuntime().totalMemory()));
    }

    public String e() {
        return "AbstractProcessChecker";
    }

    public abstract boolean g();

    public boolean h() throws SecurityException {
        ActivityManager activityManager = (ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager == null) {
            m2.e("MicroMsg.AbstractProcessChecker", "[isHighPriorityProcess] mActivityManager is null.", null);
            return false;
        }
        List<ActivityManager.RunningServiceInfo> runningServices = activityManager.getRunningServices(50);
        if (runningServices != null) {
            for (ActivityManager.RunningServiceInfo runningServiceInfo : runningServices) {
                if (runningServiceInfo.foreground) {
                    m2.j(e(), "foreground service:%s process:%s ", runningServiceInfo.service, runningServiceInfo.process);
                    return true;
                }
            }
        }
        return false;
    }

    public void i() throws IOException {
        if (this.f144163i || this.f144156b.f319181f) {
            m2.s("MicroMsg.AbstractProcessChecker", "pass this kill! app is on foreground!", null);
            f.INSTANCE.idkeyStat(959L, 6L, 1L, true);
            o(false);
            return;
        }
        try {
            g.b(new p() { // from class: oe3.a$$a
                @Override // di5.p
                public final Object invoke(Object obj, Object obj2) {
                    String str = (String) obj;
                    a aVar = (a) obj2;
                    AbstractProcessChecker abstractProcessChecker = this.f319175d;
                    abstractProcessChecker.f144157c += aVar.size();
                    abstractProcessChecker.f144158d += aVar.a();
                    if (abstractProcessChecker.f144159e == null) {
                        abstractProcessChecker.f144159e = str;
                        abstractProcessChecker.f144160f = aVar.size();
                        abstractProcessChecker.f144161g = aVar.a();
                    }
                    m2.j("DUMP_BITMAP.kill", "count: %s, sum byte count: %s, %s\n trace: %s", Integer.valueOf(aVar.size()), Long.valueOf(aVar.a()), aVar, str);
                    return null;
                }
            });
            long jFreeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
            long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize();
            if (nativeHeapAllocatedSize == 0) {
                m2.s("MicroMsg.AbstractProcessChecker", "fallback getting native heap", null);
                nativeHeapAllocatedSize = Debug.getNativeHeapSize() - Debug.getNativeHeapFreeSize();
            }
            b.f320421d.b(true, 400, new l() { // from class: oe3.a$$b
                @Override // di5.l
                public final Object invoke(Object obj) {
                    int i16 = AbstractProcessChecker.f144154j;
                    AbstractProcessChecker abstractProcessChecker = this.f319176d;
                    abstractProcessChecker.getClass();
                    abstractProcessChecker.f144162h = (String) obj;
                    return null;
                }
            });
            j.a(jFreeMemory, nativeHeapAllocatedSize, this.f144157c, this.f144158d, this.f144159e, this.f144160f, this.f144161g, this.f144162h);
            m2.j("DUMP_BITMAP.kill", "total bitmap count = %s, size = %s", Integer.valueOf(this.f144157c), Long.valueOf(this.f144158d));
            if (!pg.a.g(d0.clicfg_matrix_memory_trigger_mem_hook_enable, true)) {
                String str = z.f182616a;
            }
            me3.c cVar = (me3.c) ke3.a.INSTANCE.a(me3.c.class);
            if (cVar.f304458g.e()) {
                m2.j("MicroMsg.triggers.MemoryHook", "MemoryHookTrigger: ", null);
                cVar.y(400);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.AbstractProcessChecker", th6, "", new Object[0]);
        }
        o(true);
        m2.e("MicroMsg.AbstractProcessChecker", "[MAPPINGS]", null);
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/maps"), 1024);
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        m2.e("MicroMsg.AbstractProcessChecker", line, null);
                    }
                } finally {
                }
            }
            bufferedReader.close();
        } catch (IOException e16) {
            m2.n("MicroMsg.AbstractProcessChecker", e16, "Cannot print maps file.", new Object[0]);
        }
        m2.b();
        throw new RuntimeException(c());
    }

    public void j(boolean z16) {
        this.f144163i = z16;
    }

    public void k(int i16, int i17) {
    }

    public abstract boolean l(long j16, long j17);

    public abstract void m();

    public abstract void n();

    public final void o(boolean z16) {
        ElfCheckResponse elfCheckResponse = new ElfCheckResponse(g(), a(), z16, !(this instanceof ToolProcessChecker), com.tencent.mm.app.z.f51272c, ElfCallUpReceiver.class.getName(), 1000L);
        Bundle bundle = new Bundle();
        bundle.putInt("processId", Process.myPid());
        elfCheckResponse.f144174o = bundle;
        Intent intent = new Intent("ACTION_ELF_CHECK_RESPONSE");
        intent.putExtra("MicroMsg.ElfCheckResponse", elfCheckResponse);
        a3.f181960a.sendBroadcast(intent);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("ACTION_ELF_CHECK".equals(intent.getAction())) {
            q3 q3Var = this.f144155a;
            if (q3Var == null || q3Var.isQuit()) {
                this.f144155a = new q3("ProcessChecker");
            }
            this.f144155a.post(new oe3.b(this, intent));
            return;
        }
        if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            m();
        } else if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
            n();
        }
    }
}

package qg;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import android.os.Process;
import com.tencent.matrix.backtrace.WeChatBacktraceNative;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f336601d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f336602e;

    public c(m mVar, CancellationSignal cancellationSignal) {
        this.f336602e = mVar;
        this.f336601d = cancellationSignal;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        boolean z16;
        c0 c0Var;
        s sVar = s.WarmUp;
        vi.j.c("Matrix.WarmUpDelegate", "Going to warm up.", new Object[0]);
        n nVarA = null;
        try {
            c0Var = this.f336602e.f336660f;
            c0Var.getClass();
        } catch (OperationCanceledException unused) {
            if (0 != 0) {
                m.c(this.f336602e, null);
            }
            z16 = true;
        } catch (Throwable th6) {
            try {
                vi.j.d("Matrix.WarmUpDelegate", th6, "", new Object[0]);
                if (0 != 0) {
                }
            } finally {
                if (0 != 0) {
                    m.c(this.f336602e, null);
                }
            }
        }
        if (!new File(a0.b(c0Var)).isDirectory()) {
            vi.j.f("Matrix.WarmUpDelegate", "Saving path is not a directory.", new Object[0]);
            this.f336602e.f336659e.a(sVar);
            return;
        }
        nVarA = m.a(this.f336602e);
        if (nVarA == null) {
            vi.j.f("Matrix.WarmUpDelegate", "Failed to acquire warm-up invoker", new Object[0]);
            if (nVarA != null) {
                return;
            } else {
                return;
            }
        }
        Iterator it = this.f336602e.f336660f.f336604b.iterator();
        while (it.hasNext()) {
            a0.e(new File((String) it.next()), this.f336601d, new b(this, nVarA));
        }
        m.c(this.f336602e, nVarA);
        z16 = false;
        if (z16) {
            vi.j.c("Matrix.WarmUpDelegate", "Warm-up cancelled.", new Object[0]);
            return;
        }
        this.f336602e.f336659e.a(sVar);
        m mVar = this.f336602e;
        Context context = mVar.f336660f.f336603a;
        try {
            File fileL = a0.l(context);
            fileL.createNewFile();
            a0.m(fileL, context.getApplicationInfo().nativeLibraryDir);
        } catch (IOException e16) {
            vi.j.d("Matrix.WarmUpDelegate", e16, "", new Object[0]);
        }
        WeChatBacktraceNative.setWarmedUp(true);
        d0 d0Var = mVar.f336660f.f336605c;
        if (d0Var == d0.FpUntilQuickenWarmedUp || d0Var == d0.DwarfUntilQuickenWarmedUp) {
            WeChatBacktraceNative.setBacktraceMode(1);
        }
        vi.j.c("Matrix.WarmUpDelegate", "Broadcast warmed up message to other processes.", new Object[0]);
        Intent intent = new Intent("action.backtrace.warmed-up");
        if (Build.VERSION.SDK_INT >= 33 && context.getApplicationInfo().targetSdkVersion >= 34) {
            intent.setPackage(context.getPackageName());
        }
        intent.putExtra("pid", Process.myPid());
        context.sendBroadcast(intent, context.getPackageName() + ".backtrace.warmed_up");
        p pVar = m.f336654h;
        if (pVar != null) {
            ((com.tencent.mm.plugin.performance.diagnostic.c) pVar).a(o.WarmedUp, new Object[0]);
        }
        vi.j.c("Matrix.WarmUpDelegate", "Warm-up done.", new Object[0]);
    }
}

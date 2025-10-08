package hq1;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.crashfix.jni.JNIEnvNewWeakGlobalRefHook;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import dq1.e;
import iw1.d0;
import iw1.e0;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class a implements e {
    @Override // dq1.f
    public boolean a(int i16) {
        if (i16 != 24 && i16 != 25) {
            return false;
        }
        m2.j("MicroMsg.WeakGlobalRefFix", "api " + i16, null);
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_weakglobal_fix, 1);
        m2.j("MicroMsg.WeakGlobalRefFix", "Expt : " + iSa, null);
        if (iSa == 0) {
            return false;
        }
        if (iSa == 2) {
            r4 r4VarM = r4.M("weakglobal_fix");
            r4VarM.putBoolean("SYSTEM_CRASH_PROTECT_WEAK_GLOBAL_REF_END_BOOLEAN", false);
            r4VarM.putBoolean("SYSTEM_CRASH_PROTECT_WEAK_GLOBAL_REF_START_BOOLEAN", false);
        }
        return true;
    }

    @Override // dq1.f
    public boolean b() {
        JNIEnvNewWeakGlobalRefHook.init();
        try {
            JNIEnvNewWeakGlobalRefHook.calculateOffset();
            new View(a3.f181960a);
            m2.j("MicroMsg.WeakGlobalRefFix", "init finish", null);
            Method declaredMethod = Class.forName("android.view.RenderNode").getDeclaredMethod("nCreate", String.class);
            Method method = JNIEnvNewWeakGlobalRefHook.class.getMethod("calculateOffset", new Class[0]);
            m2.j("MicroMsg.WeakGlobalRefFix", "reflect finish", null);
            JNIEnvNewWeakGlobalRefHook.hook(declaredMethod, method);
            new View(a3.f181960a);
            m2.j("MicroMsg.WeakGlobalRefFix", "succ", null);
        } catch (Exception unused) {
            r4.M("weakglobal_fix").putInt("SYSTEM_CRASH_PROTECT_WEAKGLOBALREF_HOOK_RESULT", -5);
        }
        return true;
    }
}

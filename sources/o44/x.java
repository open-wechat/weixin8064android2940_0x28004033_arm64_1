package o44;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM;
import com.tencent.mm.repairer.config.global.RepairConfigTeenModeFollowSys;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.tc;
import java.util.Calendar;
import kotlin.coroutines.Continuation;
import l44.a0;
import pp2.f5;
import rg0.j1;
import tw4.e1;
import wq4.qq2;

/* loaded from: classes7.dex */
public final class x {

    /* renamed from: a */
    public static final x f316524a = new x();

    /* renamed from: b */
    public static boolean f316525b;

    /* JADX WARN: Removed duplicated region for block: B:123:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(o44.x r13, com.tencent.mm.ui.MMFragmentActivity r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o44.x.a(o44.x, com.tencent.mm.ui.MMFragmentActivity, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final boolean d() {
        return qy1.d.g().c(new RepairConfigTeenModeFollowSys()) == 1;
    }

    public final void b(Activity context, di5.a onContinue, di5.a aVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onContinue, "onContinue");
        if (!a0.getService().A2()) {
            onContinue.invoke();
        } else {
            m2.j("MicroMsg.TeenModeUtil", "[checkNeedShowDialogAfterVerifyPwd] show dialog", null);
            e1.A(context, context.getString(R.string.o_y), "", context.getString(R.string.sq), context.getString(R.string.sg), new p(context, onContinue, aVar), new q(aVar), R.color.a5);
        }
    }

    public final Object c(MMFragmentActivity mMFragmentActivity, Intent intent, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        intent.putExtra("Intent_UseResult", true);
        m2.j("MicroMsg.TeenModeUtil", "[checkTeenPwd] startActivityForResult", null);
        ((tc) mMFragmentActivity.startActivityForResult(intent)).f196675a = new t(rVar, mMFragmentActivity);
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final int e(int i16) {
        if (i16 == 1) {
            return 1;
        }
        if (i16 == 2) {
            return 3;
        }
        if (i16 == 3) {
            return 8;
        }
        if (i16 != 4) {
            return i16 != 5 ? 18 : 16;
        }
        return 12;
    }

    public final int f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        try {
            boolean z16 = true;
            if (Settings.Secure.getInt(a3.f181960a.getContentResolver(), "minors_mode", 0) != 1) {
                z16 = false;
            }
            if (z16) {
                return Settings.Secure.getInt(context.getContentResolver(), "minors_mode_age_range", 0);
            }
            return 0;
        } catch (Exception e16) {
            m2.e("MicroMsg.TeenModeUtil", "Setting not found: " + e16.getMessage(), null);
            return 0;
        }
    }

    public final boolean g(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        int iF = f(context);
        if (f(context) != 0) {
            qq2 qq2VarB3 = ((FinderTeenModeLimitVM) ((yp2.c) d05.u.f207372a.e(f5.class).c(yp2.c.class))).B3();
            Calendar calendar = Calendar.getInstance();
            kotlin.jvm.internal.o.f(calendar, "getInstance(...)");
            int integer = calendar.get(1) - qq2VarB3.getInteger(0);
            int iE = e(iF);
            m2.j("MicroMsg.TeenModeUtil", "age change isNeedToShowNotice finderAge: " + integer + ", sysAge: " + iE, null);
            if (integer != iE) {
                return true;
            }
        }
        return false;
    }

    public final void h(Context context) {
        b32.r rVar = b32.r.f11603a;
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.TeenModeUtil", "age change updateTeenModeFinderAge", null);
        int iF = f(context);
        int iE = e(iF);
        m2.j("MicroMsg.TeenModeUtil", "updateTeenModeFinderAge sysAge: " + iF + ", curAge: " + iE, null);
        try {
            qq2 qq2Var = new qq2();
            String strV = j1.u().d().v(y2.USERINFO_FINDER_SYNC_TEEN_MODE_MANAGE_CONFIG_STRING_SYNC, "");
            kotlin.jvm.internal.o.d(strV);
            if (strV.length() > 0) {
                qq2Var.parseFrom(x8.h(strV));
            }
            Calendar calendar = Calendar.getInstance();
            kotlin.jvm.internal.o.f(calendar, "getInstance(...)");
            int i16 = calendar.get(1);
            int i17 = calendar.get(2);
            qq2Var.set(0, Integer.valueOf(i16 - iE));
            qq2Var.set(1, Integer.valueOf(i17));
            ((f5) n0.c(f5.class)).getClass();
            rVar.e(qq2Var.getInteger(0), qq2Var.getInteger(1), qq2Var.getLong(3));
            ((FinderTeenModeLimitVM) ((yp2.c) d05.u.f207372a.e(f5.class).c(yp2.c.class))).K3(qq2Var, "systemUpdate");
        } catch (Throwable th6) {
            int iE2 = e(f(context));
            qq2 qq2Var2 = new qq2();
            Calendar calendar2 = Calendar.getInstance();
            kotlin.jvm.internal.o.f(calendar2, "getInstance(...)");
            int i18 = calendar2.get(1);
            int i19 = calendar2.get(2) + 1;
            qq2Var2.set(0, Integer.valueOf((i18 - iE2) + 1));
            qq2Var2.set(1, Integer.valueOf(i19));
            ((f5) n0.c(f5.class)).getClass();
            rVar.e(qq2Var2.getInteger(0), qq2Var2.getInteger(1), qq2Var2.getLong(3));
            j1.u().d().x(y2.USERINFO_FINDER_SYNC_TEEN_MODE_MANAGE_CONFIG_STRING_SYNC, x8.l(qq2Var2.toByteArray()));
            m2.n("MicroMsg.TeenModeUtil", th6, "getTeenModeManageInfo: parse teen mode config fail, ", new Object[0]);
        }
    }
}

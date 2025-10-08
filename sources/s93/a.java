package s93;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.oj;
import iw1.d0;
import iw1.e0;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f354095a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static String f354096b;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f354097c;

    /* renamed from: d, reason: collision with root package name */
    public static Integer f354098d;

    public static final int b(Context context) {
        if (!oj.u(context, false)) {
            return 0;
        }
        if (f354098d == null) {
            f354098d = Integer.valueOf(b(context));
        }
        Integer num = f354098d;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final Rect c(View view) {
        if (view == null) {
            return new Rect();
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        return new Rect(i16, i17, view.getWidth() + i16, view.getHeight() + i17);
    }

    public final boolean a(int i16) {
        String str = z.f182616a;
        if (f354096b == null) {
            try {
                ((p1) ((l0) n0.c(l0.class))).getClass();
                String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_multitask_disable_snapshot_mode, "", true);
                f354096b = strFa;
                m2.j("MicroMsg.BaseMultiTaskUtil", "disableMultiTaskTypeInfo: %s", strFa);
            } catch (Exception e16) {
                m2.n("MicroMsg.BaseMultiTaskUtil", e16, "disableMultiTaskTypeInfo", new Object[0]);
            }
        }
        String str2 = f354096b;
        if (str2 != null) {
            if (wk5.n0.y(str2, "" + i16, false)) {
                m2.j("MicroMsg.BaseMultiTaskUtil", "disableMultiTaskTypeInfo ture!!!", null);
                return true;
            }
        }
        return false;
    }
}

package ah;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.DisplayMetrics;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.R;
import dh.s;
import dh.t0;
import xg.f0;
import yg.o2;

/* loaded from: classes11.dex */
public final class o {

    /* renamed from: l */
    public static final o f3238l = new o();

    /* renamed from: e */
    public View f3243e;

    /* renamed from: f */
    public f0 f3244f;

    /* renamed from: g */
    public o2 f3245g;

    /* renamed from: a */
    public final DisplayMetrics f3239a = new DisplayMetrics();

    /* renamed from: b */
    public final Handler f3240b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public final SparseBooleanArray f3241c = new SparseBooleanArray();

    /* renamed from: d */
    public f4.d f3242d = new f4.d(Integer.valueOf(Process.myPid()), c(dh.m.s()));

    /* renamed from: h */
    public boolean f3246h = false;

    /* renamed from: i */
    public s f3247i = new s();

    /* renamed from: j */
    public t0 f3248j = new a(this);

    /* renamed from: k */
    public Runnable f3249k = new b(this);

    public static void a(o oVar, TextView textView, int i16) {
        oVar.getClass();
        textView.setTextColor(textView.getResources().getColor(i16 == 2 ? R.color.aj2 : i16 == 1 ? R.color.aj1 : R.color.aiz));
    }

    public static String c(String str) {
        return str.contains(":") ? str.substring(str.lastIndexOf(":") + 1) : FlattProperty.PROC_MM;
    }

    public void b() {
        View view = this.f3243e;
        if (view != null) {
            ((WindowManager) view.getContext().getApplicationContext().getSystemService("window")).removeView(this.f3243e);
            this.f3243e = null;
        }
    }
}

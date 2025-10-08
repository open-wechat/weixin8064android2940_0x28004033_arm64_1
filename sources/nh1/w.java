package nh1;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.dialog.v1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.g0;

/* loaded from: classes7.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final w f311502a = new w();

    public final void a(Activity activity, int i16, String str, long j16, boolean z16, di5.l dismissCallback) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(dismissCallback, "dismissCallback");
        f0 f0Var = new f0();
        f0Var.f292775d = i16;
        g0 g0Var = new g0();
        g0Var.f292780d = j16 >= 0 ? xg1.a.f423373a.a(j16) : 0L;
        v1 v1Var = new v1(activity);
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.dpy, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.rci);
        TextView textView = (TextView) viewInflate.findViewById(R.id.rcj);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.rck);
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) viewInflate.findViewById(R.id.rch);
        MMSwitchBtn mMSwitchBtn2 = (MMSwitchBtn) viewInflate.findViewById(R.id.rcl);
        MMSwitchBtn mMSwitchBtn3 = (MMSwitchBtn) viewInflate.findViewById(R.id.rcm);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.rcn);
        v1Var.f198628s = new a(i16, f0Var, g0Var, dismissCallback);
        imageView.setOnClickListener(new b(v1Var));
        textView.setText(str == null || str.length() == 0 ? activity.getString(R.string.f48658my0) : activity.getString(R.string.f48659my1, str));
        i iVar = new i(f0Var, linearLayout, mMSwitchBtn, g0Var, textView2, activity, mMSwitchBtn2, mMSwitchBtn3);
        iVar.invoke();
        mMSwitchBtn.setSwitchListener(new f(z16, v1Var, f0Var, g0Var, j16, iVar));
        mMSwitchBtn2.setSwitchListener(new g(f0Var));
        mMSwitchBtn3.setSwitchListener(new h(f0Var));
        v1Var.k(viewInflate);
        v1Var.q();
    }
}

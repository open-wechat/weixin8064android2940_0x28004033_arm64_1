package ue1;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.WindowManager;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.x;
import com.tencent.mm.plugin.appbrand.jsapi.share.c0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final Context f372576a;

    /* renamed from: b, reason: collision with root package name */
    public ViewManager f372577b;

    /* renamed from: c, reason: collision with root package name */
    public View f372578c;

    /* renamed from: d, reason: collision with root package name */
    public int f372579d;

    /* renamed from: e, reason: collision with root package name */
    public Animator f372580e;

    /* renamed from: f, reason: collision with root package name */
    public String f372581f;

    /* renamed from: g, reason: collision with root package name */
    public String f372582g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f372583h;

    /* renamed from: i, reason: collision with root package name */
    public a f372584i;

    /* renamed from: j, reason: collision with root package name */
    public final c f372585j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f372586k;

    public m(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f372576a = context;
        this.f372581f = "";
        this.f372582g = "";
        this.f372585j = new c(this);
    }

    public final void a(boolean z16, boolean z17) {
        m2.j("MicroMsg.WMPFVoip.WMPFVoipCallInPopupWindow", "dismissCard() called with: quickHide = " + z16, null);
        if (!z17) {
            x.INSTANCE.p(this.f372585j);
        }
        View view = this.f372578c;
        if (view != null) {
            f fVar = new f(this);
            if (z16) {
                fVar.invoke();
                return;
            }
            Animator animator = this.f372580e;
            if (animator != null) {
                animator.cancel();
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, -this.f372579d);
            valueAnimatorOfInt.addUpdateListener(new d(view, this));
            valueAnimatorOfInt.addListener(new e(fVar));
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.start();
            this.f372580e = valueAnimatorOfInt;
        }
    }

    public final void b(boolean z16) {
        x.INSTANCE.a(this.f372585j);
        ViewManager viewManager = this.f372577b;
        Context context = this.f372576a;
        if (viewManager == null) {
            Object systemService = context.getSystemService("window");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            this.f372577b = new n((WindowManager) systemService);
        }
        if (this.f372578c == null) {
            this.f372578c = LayoutInflater.from(context).inflate(R.layout.f44245ik, (ViewGroup) null, false);
        }
        View view = this.f372578c;
        kotlin.jvm.internal.o.d(view);
        ((TextView) view.findViewById(R.id.kg6)).setText(this.f372582g);
        View view2 = this.f372578c;
        kotlin.jvm.internal.o.d(view2);
        ((TextView) view2.findViewById(R.id.kg8)).setText(this.f372581f);
        View view3 = this.f372578c;
        kotlin.jvm.internal.o.d(view3);
        view3.findViewById(R.id.f41518g91).setOnClickListener(new g(this));
        View view4 = this.f372578c;
        kotlin.jvm.internal.o.d(view4);
        view4.findViewById(R.id.kfp).setOnClickListener(new h(this));
        View view5 = this.f372578c;
        kotlin.jvm.internal.o.d(view5);
        view5.findViewById(R.id.f42519kg4).setOnClickListener(new i(this));
        if (this.f372583h) {
            View view6 = this.f372578c;
            kotlin.jvm.internal.o.d(view6);
            view6.findViewById(R.id.kfp).setBackground(context.getResources().getDrawable(R.drawable.bci));
        } else {
            View view7 = this.f372578c;
            kotlin.jvm.internal.o.d(view7);
            view7.findViewById(R.id.kfp).setBackground(context.getResources().getDrawable(R.drawable.bch));
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = eo.h.c(26) ? 2038 : 2002;
        layoutParams.flags = c0.CTRL_INDEX;
        layoutParams.format = 1;
        layoutParams.packageName = context.getPackageName();
        layoutParams.gravity = 49;
        layoutParams.width = -1;
        layoutParams.height = -2;
        View view8 = this.f372578c;
        if (view8 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view8, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/wmpfvoip/notify/ui/WMPFVoipCallInPopupWindow", "show", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/appbrand/wmpfvoip/notify/ui/WMPFVoipCallInPopupWindow", "show", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewManager viewManager2 = this.f372577b;
            if (viewManager2 != null) {
                viewManager2.addView(view8, layoutParams);
            }
            view8.post(new l(z16, view8, this));
        }
    }
}

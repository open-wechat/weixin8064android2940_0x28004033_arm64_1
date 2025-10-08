package ph1;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class k1 {

    /* renamed from: a, reason: collision with root package name */
    public static final k1 f327230a = new k1();

    /* renamed from: b, reason: collision with root package name */
    public static WeakReference f327231b;

    public final void a(String str) {
        if (!Settings.canDrawOverlays(a3.f181960a)) {
            m2.s("MicroMsg.RoamFloatWindowHelper", "Float window permission is denied, return directly.", null);
            return;
        }
        m2.j("MicroMsg.RoamFloatWindowHelper", "Start float window service to show SAF guide", null);
        Context context = a3.f181960a;
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.eaz, (ViewGroup) null);
        if (viewInflate == null) {
            m2.e("MicroMsg.RoamFloatWindowHelper", "Fail to inflate container view", null);
            return;
        }
        f327231b = new WeakReference(viewInflate);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.t6m);
        frameLayout.removeAllViews();
        Context context2 = a3.f181960a;
        View viewInflate2 = LayoutInflater.from(context2).inflate(R.layout.f45432eb0, (ViewGroup) null);
        if (str != null) {
            ((TextView) viewInflate2.findViewById(R.id.f43500u14)).setText(context2.getString(R.string.o5k, str));
        }
        kotlin.jvm.internal.o.d(viewInflate2);
        frameLayout.addView(viewInflate2);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, Build.VERSION.SDK_INT >= 26 ? 2038 : 2002, 8, -3);
        layoutParams.gravity = 8388693;
        layoutParams.x = is4.a.f(a3.f181960a, R.dimen.f36506cn);
        layoutParams.y = is4.a.f(a3.f181960a, R.dimen.f36466bo);
        windowManager.addView(viewInflate, layoutParams);
        viewInflate.setOnTouchListener(new i1(layoutParams, windowManager, viewInflate));
        View viewFindViewById = viewInflate.findViewById(R.id.t6l);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((WeImageView) viewFindViewById).setOnClickListener(new j1(windowManager, viewInflate));
    }
}

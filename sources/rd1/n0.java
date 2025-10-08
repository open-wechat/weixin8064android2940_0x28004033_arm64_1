package rd1;

import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class n0 extends PopupWindow {

    /* renamed from: a, reason: collision with root package name */
    public final Context f344428a;

    /* renamed from: b, reason: collision with root package name */
    public final WindowManager f344429b;

    /* renamed from: c, reason: collision with root package name */
    public View f344430c;

    /* renamed from: d, reason: collision with root package name */
    public FrameLayout f344431d;

    public n0(Context context) {
        super(context);
        this.f344428a = null;
        this.f344428a = context;
        this.f344429b = (WindowManager) context.getSystemService("window");
        this.f344431d = new FrameLayout(context);
    }

    public void a(View view, FrameLayout.LayoutParams layoutParams) {
        this.f344431d.addView(view, layoutParams);
        super.setContentView(this.f344431d);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        View view = this.f344430c;
        if (view != null) {
            try {
                this.f344429b.removeViewImmediate(view);
            } catch (IllegalArgumentException e16) {
                m2.n("MicroMsg.AppBrand.MMPopupWindowWithMask", e16, "removeMask protected", new Object[0]);
            }
            this.f344430c = null;
        }
        super.dismiss();
    }

    @Override // android.widget.PopupWindow
    public void setContentView(View view) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        Context context = this.f344428a;
        layoutParams.topMargin = is4.a.f(context, R.dimen.f36844m4);
        layoutParams.rightMargin = is4.a.f(context, R.dimen.f36843m3);
        layoutParams.leftMargin = is4.a.f(context, R.dimen.f36843m3);
        this.f344431d.addView(view, layoutParams);
        super.setContentView(this.f344431d);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        IBinder windowToken = view.getWindowToken();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.type = 1000;
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        layoutParams.token = windowToken;
        View view2 = new View(this.f344428a);
        this.f344430c = view2;
        view2.setBackgroundColor(2130706432);
        this.f344430c.setFitsSystemWindows(false);
        this.f344430c.setOnTouchListener(new l0(this));
        this.f344430c.setOnKeyListener(new m0(this));
        this.f344429b.addView(this.f344430c, layoutParams);
        super.showAsDropDown(view);
    }
}

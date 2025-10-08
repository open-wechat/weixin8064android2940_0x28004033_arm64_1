package f03;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.input.t4;
import com.tencent.mm.plugin.lite.keyboard.LiteAppPayKeyboardView;
import com.tencent.mm.ui.ck;
import com.tencent.mm.ui.nk;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class p0 extends LinearLayout implements t4 {

    /* renamed from: o */
    public static final /* synthetic */ int f224869o = 0;

    /* renamed from: d */
    public boolean f224870d;

    /* renamed from: e */
    public String f224871e;

    /* renamed from: f */
    public int f224872f;

    /* renamed from: g */
    public int f224873g;

    /* renamed from: h */
    public boolean f224874h;

    /* renamed from: i */
    public ee1.b f224875i;

    /* renamed from: m */
    public int f224876m;

    /* renamed from: n */
    public LiteAppPayKeyboardView f224877n;

    public p0(Context context) {
        super(context);
        this.f224870d = false;
        this.f224871e = null;
        this.f224872f = 0;
        this.f224873g = 0;
        this.f224874h = true;
        this.f224875i = null;
        this.f224876m = 2;
        u();
    }

    @Override // android.view.View
    public int getMinimumHeight() {
        return 0;
    }

    public int getPanelHeight() {
        return is4.a.b(getContext(), 240);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f224870d) {
            return;
        }
        removeAllViews();
        u();
        String str = this.f224871e;
        if (str != null) {
            this.f224877n.setActionText(str);
        }
        int i16 = this.f224872f;
        if (i16 != 0) {
            this.f224877n.setConfirmColor(i16);
        }
        int i17 = this.f224873g;
        if (i17 != 0) {
            this.f224877n.setConfirmBgColor(i17);
        }
        LiteAppPayKeyboardView liteAppPayKeyboardView = this.f224877n;
        liteAppPayKeyboardView.f135251r.setEnabled(this.f224874h);
        ee1.b bVar = this.f224875i;
        if (bVar != null) {
            this.f224877n.c(bVar);
        }
        this.f224877n.setXMode(this.f224876m);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeAllViews();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t4
    public boolean q() {
        WeakHashMap weakHashMap = o1.f235921a;
        return a1.c(this);
    }

    public void setConfirmBgColor(int i16) {
        this.f224873g = i16;
        this.f224877n.setConfirmBgColor(i16);
    }

    public void setConfirmColor(int i16) {
        this.f224872f = i16;
        this.f224877n.setConfirmColor(i16);
    }

    public void setConfirmText(String str) {
        this.f224871e = str;
        this.f224877n.setActionText(str);
    }

    public void setForceLight(boolean z16) {
        this.f224870d = z16;
        this.f224877n.setForceLight(z16);
    }

    @Override // android.view.View
    public void setId(int i16) {
    }

    public <_InputEventReceiver extends ee1.b> void setInputEventReceiver(_InputEventReceiver _inputeventreceiver) {
        this.f224875i = _inputeventreceiver;
        this.f224877n.c(_inputeventreceiver);
    }

    public void setIsOnlySupportInteger(boolean z16) {
        this.f224877n.setIsOnlySupportInteger(z16);
    }

    public void setOnDoneListener(o0 o0Var) {
    }

    public void setXMode(int i16) {
        this.f224876m = i16;
        this.f224877n.setXMode(i16);
    }

    public final void u() {
        super.setId(R.id.i43);
        setVisibility(4);
        setOrientation(1);
        setBackgroundColor(getResources().getColor(R.color.b));
        Activity activity = (Activity) getContext();
        WindowInsets windowInsetsB = ck.b(activity);
        int iC = (Build.VERSION.SDK_INT < 30 || windowInsetsB == null) ? nk.c(activity) : windowInsetsB.getInsets(WindowInsets.Type.navigationBars()).bottom;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, is4.a.b(getContext(), 240));
        layoutParams.setMargins(0, 0, 0, iC - 20);
        LiteAppPayKeyboardView liteAppPayKeyboardView = new LiteAppPayKeyboardView(getContext());
        this.f224877n = liteAppPayKeyboardView;
        addView(liteAppPayKeyboardView, layoutParams);
        this.f224877n.setActionText(activity.getString(R.string.gbi));
    }
}

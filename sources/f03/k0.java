package f03;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.input.t4;
import com.tencent.mm.plugin.lite.keyboard.LiteAppNumberKeyboardView;
import com.tencent.mm.ui.ck;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class k0 extends LinearLayout implements t4 {

    /* renamed from: o */
    public static final /* synthetic */ int f224842o = 0;

    /* renamed from: d */
    public View f224843d;

    /* renamed from: e */
    public boolean f224844e;

    /* renamed from: f */
    public boolean f224845f;

    /* renamed from: g */
    public j0 f224846g;

    /* renamed from: h */
    public LiteAppNumberKeyboardView f224847h;

    /* renamed from: i */
    public EditText f224848i;

    /* renamed from: m */
    public ee1.b f224849m;

    /* renamed from: n */
    public int f224850n;

    public k0(Context context) {
        super(context);
        this.f224844e = false;
        this.f224845f = false;
        this.f224850n = 0;
        u();
    }

    public EditText getAttachedEditText() {
        return this.f224848i;
    }

    @Override // android.view.View
    public int getMinimumHeight() {
        return 0;
    }

    public int getPanelHeight() {
        return is4.a.b(getContext(), 270);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f224844e) {
            return;
        }
        removeAllViews();
        u();
        ee1.b bVar = this.f224849m;
        if (bVar != null) {
            this.f224847h.e(bVar);
        }
        KeyEvent.Callback callback = this.f224848i;
        if (callback != null) {
            this.f224847h.e((ee1.b) callback);
        }
        int i16 = this.f224850n;
        if (i16 != 0) {
            this.f224847h.setXMode(i16);
        }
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

    public void setForceLight(boolean z16) {
        this.f224844e = z16;
        if (z16 && oj.C()) {
            this.f224843d.setBackgroundResource(R.color.BW_BG_100);
            this.f224843d.findViewById(R.id.d0v).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
            this.f224843d.findViewById(R.id.b3f).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
            this.f224847h.a();
        }
    }

    @Override // android.view.View
    public void setId(int i16) {
    }

    public <_Input extends EditText & ee1.b> void setInputEditText(_Input _input) {
        this.f224848i = _input;
        this.f224847h.e(_input);
    }

    public <_InputEventReceiver extends ee1.b> void setInputEventReceiver(_InputEventReceiver _inputeventreceiver) {
        this.f224849m = _inputeventreceiver;
        this.f224847h.e(_inputeventreceiver);
    }

    public void setOnDoneListener(j0 j0Var) {
        this.f224846g = j0Var;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        if (getVisibility() == i16 && (getVisibility() == 0 || getVisibility() == 8)) {
            return;
        }
        if (i16 == 0) {
            super.setVisibility(i16);
        } else {
            super.setVisibility(8);
            v();
        }
    }

    public void setXMode(int i16) {
        this.f224850n = i16;
        this.f224847h.setXMode(i16);
    }

    public final void u() {
        super.setId(R.id.y6);
        setOrientation(1);
        setBackgroundColor(getResources().getColor(R.color.c));
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, is4.a.b(getContext(), 30));
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.i9, (ViewGroup) null);
        this.f224843d = viewInflate;
        viewInflate.setOnClickListener(new i0(this));
        addView(this.f224843d, layoutParams);
        Activity activity = (Activity) getContext();
        WindowInsets windowInsetsB = ck.b(activity);
        int iC = (Build.VERSION.SDK_INT < 30 || windowInsetsB == null) ? nk.c(activity) : windowInsetsB.getInsets(WindowInsets.Type.navigationBars()).bottom;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, is4.a.b(getContext(), 240));
        layoutParams2.setMargins(0, 0, 0, iC);
        LiteAppNumberKeyboardView liteAppNumberKeyboardView = new LiteAppNumberKeyboardView(getContext());
        this.f224847h = liteAppNumberKeyboardView;
        addView(liteAppNumberKeyboardView, layoutParams2);
    }

    public final void v() {
        j0 j0Var;
        if (this.f224845f || (j0Var = this.f224846g) == null) {
            return;
        }
        this.f224845f = true;
        t tVar = ((r) j0Var).f224889a;
        tVar.hideKeyboard();
        tVar.getClass();
        this.f224845f = false;
    }
}

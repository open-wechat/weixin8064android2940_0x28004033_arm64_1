package o91;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.nc;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import g4.a1;
import g4.o1;
import ib1.j0;
import java.util.WeakHashMap;
import wk5.n0;

/* loaded from: classes6.dex */
public final class i0 extends s35.h implements j0 {
    public boolean A;

    /* renamed from: w, reason: collision with root package name */
    public final TextView f317401w;

    /* renamed from: x, reason: collision with root package name */
    public final TextView f317402x;

    /* renamed from: y, reason: collision with root package name */
    public String f317403y;

    /* renamed from: z, reason: collision with root package name */
    public String f317404z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        LayoutInflater.from(context).inflate(R.layout.f44126eu, (ViewGroup) this, true);
        Object obj = u3.j.f369215a;
        setBackgroundColor(u3.f.a(context, R.color.aaw));
        C(false);
        View viewFindViewById = findViewById(R.id.l5h);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f317401w = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.l5g);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f317402x = (TextView) viewFindViewById2;
        WeImageView weImageView = (WeImageView) findViewById(R.id.f39252gj);
        weImageView.setIconColor(u3.f.a(context, R.color.BW_0_Alpha_0_9));
        weImageView.setOnClickListener(new d0(this));
    }

    public final void G() {
        if (this.A) {
            return;
        }
        this.A = true;
        animate().cancel();
        Animation animation = getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), nc.f196248d);
        animationLoadAnimation.setAnimationListener(new e0(this));
        startAnimation(animationLoadAnimation);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        WeakHashMap weakHashMap = o1.f235921a;
        if (a1.b(this)) {
            boolean z16 = false;
            if (keyEvent != null && 4 == keyEvent.getKeyCode()) {
                z16 = true;
            }
            if (z16 && (keyDispatcherState = getKeyDispatcherState()) != null) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    keyDispatcherState.startTracking(keyEvent, this);
                    return true;
                }
                if (1 == keyEvent.getAction() && !keyEvent.isCanceled() && keyDispatcherState.isTracking(keyEvent)) {
                    G();
                    return true;
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    public final String getExplainContent() {
        return this.f317404z;
    }

    public final String getExplainTitle() {
        return this.f317403y;
    }

    @Override // ib1.i0
    public void l(com.tencent.mm.plugin.appbrand.y component) {
        ViewGroup viewGroup;
        kotlin.jvm.internal.o.g(component, "component");
        Context context = component.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (viewGroup = (ViewGroup) activity.findViewById(android.R.id.content)) == null) {
            return;
        }
        viewGroup.addView(this, new ViewGroup.LayoutParams(-1, -1));
        bringToFront();
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        getViewTreeObserver().addOnPreDrawListener(new g0(this, this));
    }

    public final void setExplainContent(String str) {
        this.f317404z = str;
        boolean z16 = str == null || n0.K(str);
        TextView textView = this.f317402x;
        if (z16) {
            textView.setText("");
            return;
        }
        textView.setText(bd1.d.a(str, false, new f0(this)));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setLinkTextColor(Color.parseColor("#FF576B95"));
    }

    public final void setExplainTitle(String str) {
        if (str == null || str.length() == 0) {
            str = getContext().getString(R.string.a3c);
        }
        this.f317403y = str;
        this.f317401w.setText(str);
    }
}

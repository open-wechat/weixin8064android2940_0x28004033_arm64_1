package androidx.appcompat.app;

import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class i0 extends Dialog implements n {

    /* renamed from: d */
    public o f5004d;

    /* renamed from: e */
    public final g4.w f5005e;

    public i0(Context context, int i16) {
        if (i16 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.e0, typedValue, true);
            i16 = typedValue.resourceId;
        }
        super(context, i16);
        this.f5005e = new h0(this);
        s().e(null);
        s().a();
    }

    public Context I() {
        return getContext();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        g0 g0Var = (g0) s();
        g0Var.p();
        ((ViewGroup) g0Var.f4979y.findViewById(android.R.id.content)).addView(view, layoutParams);
        g0Var.f4964g.onContentChanged();
    }

    public void b(Bundle bundle) {
        cancel();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return g4.x.b(this.f5005e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public View findViewById(int i16) {
        g0 g0Var = (g0) s();
        g0Var.p();
        return g0Var.f4963f.findViewById(i16);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        s().d();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        g0 g0Var = (g0) s();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(g0Var.f4962e);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(g0Var);
        } else {
            boolean z16 = layoutInflaterFrom.getFactory2() instanceof g0;
        }
        super.onCreate(bundle);
        s().e(bundle);
    }

    @Override // android.app.Dialog
    public void onStop() {
        BroadcastReceiver broadcastReceiver;
        super.onStop();
        g0 g0Var = (g0) s();
        g0Var.s();
        b bVar = g0Var.f4967m;
        if (bVar != null) {
            bVar.J(false);
        }
        b0 b0Var = g0Var.Q;
        if (b0Var == null || (broadcastReceiver = b0Var.f4932c) == null) {
            return;
        }
        b0Var.f4934e.f4962e.unregisterReceiver(broadcastReceiver);
        b0Var.f4932c = null;
    }

    @Override // androidx.appcompat.app.n
    public void onSupportActionModeFinished(k0.b bVar) {
    }

    @Override // androidx.appcompat.app.n
    public void onSupportActionModeStarted(k0.b bVar) {
    }

    @Override // androidx.appcompat.app.n
    public k0.b onWindowStartingSupportActionMode(k0.a aVar) {
        return null;
    }

    public o s() {
        if (this.f5004d == null) {
            this.f5004d = new g0(getContext(), getWindow(), this);
        }
        return this.f5004d;
    }

    @Override // android.app.Dialog
    public void setContentView(int i16) {
        s().g(i16);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        s().h(charSequence);
    }

    public void t() {
        cancel();
    }

    boolean u(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean v(int i16) {
        return s().f(i16);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        g0 g0Var = (g0) s();
        g0Var.p();
        ViewGroup viewGroup = (ViewGroup) g0Var.f4979y.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        g0Var.f4964g.onContentChanged();
    }

    @Override // android.app.Dialog
    public void setTitle(int i16) {
        super.setTitle(i16);
        s().h(getContext().getString(i16));
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        g0 g0Var = (g0) s();
        g0Var.p();
        ViewGroup viewGroup = (ViewGroup) g0Var.f4979y.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        g0Var.f4964g.onContentChanged();
    }
}

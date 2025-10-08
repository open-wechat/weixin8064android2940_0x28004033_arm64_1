package fk2;

import android.view.View;
import android.view.ViewParent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class p3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.v0 f230552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewParent f230553e;

    public p3(c75.v0 v0Var, ViewParent viewParent) {
        this.f230552d = v0Var;
        this.f230553e = viewParent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WxRecyclerAdapter wxRecyclerAdapter;
        int top = ((View) this.f230553e).getTop();
        c75.v0 v0Var = this.f230552d;
        v0Var.f20457g = top;
        if ((v0Var.f20456f - v0Var.f20455e) - v0Var.f20454d <= v0Var.f20457g) {
            if (v0Var.f20458h) {
                v0Var.f20458h = false;
                v0Var.f20459i = true;
                return;
            }
            return;
        }
        if (v0Var.f20458h) {
            return;
        }
        v0Var.f20458h = true;
        WeakReference weakReference = v0Var.f20461k;
        if (weakReference == null || (wxRecyclerAdapter = (WxRecyclerAdapter) weakReference.get()) == null) {
            return;
        }
        wxRecyclerAdapter.w0();
    }
}

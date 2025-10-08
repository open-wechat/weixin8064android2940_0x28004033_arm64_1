package bd0;

import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.flutter.ui.FlutterPageInfo;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.flutter.ui.FlutterViewEngine;

/* loaded from: classes12.dex */
public final class r1 implements r0, b1 {

    /* renamed from: d */
    public final ViewGroup f14423d;

    /* renamed from: e */
    public final androidx.lifecycle.o f14424e;

    /* renamed from: f */
    public final FlutterPageStyle f14425f;

    /* renamed from: g */
    public final AppCompatActivity f14426g;

    /* renamed from: h */
    public final FlutterPageInfo f14427h;

    /* renamed from: i */
    public final FlutterViewEngine f14428i;

    public r1(p1 instance, ViewGroup parent, androidx.lifecycle.o flutterLifeCycle, FlutterPageStyle style, AppCompatActivity appCompatActivity) {
        kotlin.jvm.internal.o.g(instance, "instance");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(flutterLifeCycle, "flutterLifeCycle");
        kotlin.jvm.internal.o.g(style, "style");
        this.f14423d = parent;
        this.f14424e = flutterLifeCycle;
        this.f14425f = style;
        this.f14426g = appCompatActivity;
        this.f14427h = new FlutterPageInfo(instance.f14378d, instance.f14375a.f14402i, instance.f14376b, "");
        FlutterViewEngine flutterViewEngine = new FlutterViewEngine(this);
        this.f14428i = flutterViewEngine;
        flutterViewEngine.g();
    }

    @Override // bd0.r0
    public void L5(boolean z16) {
    }

    @Override // bd0.r0
    public md0.u M1() {
        return null;
    }

    @Override // bd0.r0
    public ViewGroup O2() {
        return this.f14423d;
    }

    @Override // bd0.r0
    public FlutterPageStyle R3() {
        return this.f14425f;
    }

    @Override // bd0.b1
    public void Y3(b1 host) {
        kotlin.jvm.internal.o.g(host, "host");
        this.f14428i.onDestroy();
    }

    public final void a() {
        this.f14428i.onDestroy();
    }

    @Override // bd0.r0
    public AppCompatActivity getActivity() {
        return this.f14426g;
    }

    @Override // bd0.r0
    public androidx.lifecycle.o p6() {
        return this.f14424e;
    }

    @Override // bd0.r0
    public void pop() {
    }

    @Override // bd0.r0
    public FlutterPageInfo z5() {
        return this.f14427h;
    }
}

package ar2;

import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.view.MMPAGView;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import kotlin.jvm.internal.h0;

/* loaded from: classes9.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f8795d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f8796e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MethodChannel f8797f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f8798g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f8799h;

    public a(h0 h0Var, h0 h0Var2, MethodChannel methodChannel, h0 h0Var3, e eVar) {
        this.f8795d = h0Var;
        this.f8796e = h0Var2;
        this.f8797f = methodChannel;
        this.f8798g = h0Var3;
        this.f8799h = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map = e.f8808e;
        Map map2 = e.f8808e;
        Object obj = this.f8795d.f292782d;
        h0 h0Var = this.f8796e;
        map2.put(obj, h0Var.f292782d);
        MethodChannel methodChannel = this.f8797f;
        if (methodChannel != null) {
            methodChannel.invokeMethod("refresh", null);
        }
        RfxPagFile rfxPagFileLoad = RfxPagFile.Load((String) h0Var.f292782d);
        h0 h0Var2 = this.f8798g;
        h0Var2.f292782d = rfxPagFileLoad;
        e eVar = this.f8799h;
        MMPAGView mMPAGView = eVar.f8809d;
        if (mMPAGView != null) {
            mMPAGView.setComposition((RfxPagFile) h0Var2.f292782d);
        }
        MMPAGView mMPAGView2 = eVar.f8809d;
        if (mMPAGView2 != null) {
            mMPAGView2.setRepeatCount(-1);
        }
        MMPAGView mMPAGView3 = eVar.f8809d;
        if (mMPAGView3 != null) {
            mMPAGView3.g();
        }
    }
}

package qq2;

import bd0.n0;
import bd0.o0;
import com.tencent.mm.flutter.ui.FlutterViewEngine;
import io.flutter.Log;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final i f339064d = new i();

    public i() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        n0 n0VarA;
        Iterator it = ((HashSet) l.f339069a).iterator();
        while (it.hasNext()) {
            FlutterViewEngine flutterViewEngine = ((md0.g) ((o0) it.next())).f303900a;
            Log.i(flutterViewEngine.D, "onEnterBackground " + flutterViewEngine.f64142q);
            if (flutterViewEngine.f64142q && (n0VarA = n0.f14352c.a(flutterViewEngine.f64134f)) != null) {
                n0VarA.a("HybridNavPageState.EnterBackground");
            }
        }
        return oh5.f0.f319900a;
    }
}

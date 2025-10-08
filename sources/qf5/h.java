package qf5;

import android.content.Context;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import io.flutter.embedding.android.FlutterActivityLaunchConfigs;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.engine.FlutterShellArgs;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes12.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public String f336571a = FlattProperty.PROC_MM;

    /* renamed from: b, reason: collision with root package name */
    public FlutterShellArgs f336572b;

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f336573c;

    /* renamed from: d, reason: collision with root package name */
    public tf5.b f336574d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f336575e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f336576f;

    /* renamed from: g, reason: collision with root package name */
    public List f336577g;

    static {
        FlutterActivityLaunchConfigs.BackgroundMode.opaque.name();
    }

    public h(Context context) {
        RenderMode renderMode = RenderMode.surface;
        this.f336572b = new FlutterShellArgs(new String[0]);
        this.f336573c = new HashSet();
        this.f336575e = new HashSet();
        this.f336576f = context;
    }
}

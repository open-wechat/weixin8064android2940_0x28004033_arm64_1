package eg;

import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f221178a;

    /* renamed from: b, reason: collision with root package name */
    public int f221179b;

    /* renamed from: c, reason: collision with root package name */
    public final OrientationEventListener f221180c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f221181d = new ArrayList();

    public c(Context context) {
        this.f221178a = context;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this.f221179b = windowManager.getDefaultDisplay().getRotation();
        this.f221180c = new a(this, context, windowManager);
    }
}

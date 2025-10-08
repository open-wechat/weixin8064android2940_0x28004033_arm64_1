package s71;

import android.content.Context;
import android.view.GestureDetector;
import android.view.View;
import c71.x1;

/* loaded from: classes14.dex */
public class e {

    /* renamed from: a */
    public final Context f352749a;

    /* renamed from: b */
    public final View f352750b;

    /* renamed from: d */
    public GestureDetector f352752d;

    /* renamed from: e */
    public final d f352753e;

    /* renamed from: f */
    public float f352754f;

    /* renamed from: c */
    public c f352751c = c.None;

    /* renamed from: g */
    public int f352755g = 0;

    /* renamed from: h */
    public float f352756h = 0.0f;

    /* renamed from: i */
    public int f352757i = -1;

    /* renamed from: j */
    public int f352758j = 0;

    /* renamed from: k */
    public final Runnable f352759k = new a(this);

    public e(Context context, View view, d dVar) {
        this.f352754f = 0.0f;
        this.f352749a = context;
        this.f352753e = dVar;
        this.f352750b = view;
        this.f352752d = new GestureDetector(context, new b(this));
        this.f352754f = x1.b(context);
    }
}

package tc;

import android.content.Context;
import android.view.OrientationEventListener;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class j {

    /* renamed from: a */
    public long f363431a = 300;

    /* renamed from: b */
    public int f363432b = -1;

    /* renamed from: c */
    public int f363433c = -1;

    /* renamed from: d */
    public WeakReference f363434d;

    /* renamed from: e */
    public final OrientationEventListener f363435e;

    public j(Context context, int i16) {
        this.f363434d = new WeakReference(context);
        i iVar = new i(this, context.getApplicationContext(), i16, new WeakReference(this));
        this.f363435e = iVar;
        iVar.enable();
    }
}

package uf;

import android.content.Context;
import android.view.GestureDetector;
import android.view.ViewConfiguration;

/* loaded from: classes6.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final Context f372609a;

    /* renamed from: b, reason: collision with root package name */
    public GestureDetector f372610b;

    public k(Context context, j jVar) {
        this.f372609a = context;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        viewConfiguration.getScaledTouchSlop();
        viewConfiguration.getScaledMinimumScalingSpan();
        if (context.getApplicationInfo().targetSdkVersion <= 18 || this.f372610b != null) {
            return;
        }
        this.f372610b = new GestureDetector(context, new i(this), null);
    }
}

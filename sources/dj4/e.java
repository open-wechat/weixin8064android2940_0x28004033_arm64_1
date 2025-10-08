package dj4;

import android.content.Context;
import android.view.GestureDetector;
import android.view.View;

/* loaded from: classes13.dex */
public class e {

    /* renamed from: a */
    public final Context f211989a;

    /* renamed from: b */
    public final View f211990b;

    /* renamed from: d */
    public GestureDetector f211992d;

    /* renamed from: e */
    public final d f211993e;

    /* renamed from: f */
    public float f211994f;

    /* renamed from: c */
    public c f211991c = c.None;

    /* renamed from: g */
    public int f211995g = 0;

    /* renamed from: h */
    public float f211996h = 0.0f;

    /* renamed from: i */
    public int f211997i = -1;

    /* renamed from: j */
    public int f211998j = 0;

    /* renamed from: k */
    public final Runnable f211999k = new a(this);

    public e(Context context, View view, d dVar) {
        this.f211994f = 0.0f;
        this.f211989a = context;
        this.f211993e = dVar;
        this.f211990b = view;
        this.f211992d = new GestureDetector(context, new b(this));
        this.f211994f = ej4.h.b(context);
    }
}

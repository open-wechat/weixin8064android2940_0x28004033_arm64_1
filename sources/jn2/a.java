package jn2;

import android.graphics.Rect;
import android.view.MotionEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: k, reason: collision with root package name */
    public static final double f281410k = a3.f181960a.getResources().getDisplayMetrics().xdpi / 2.54d;

    /* renamed from: a, reason: collision with root package name */
    public float f281411a;

    /* renamed from: b, reason: collision with root package name */
    public float f281412b;

    /* renamed from: c, reason: collision with root package name */
    public float f281413c = 1.0f;

    /* renamed from: d, reason: collision with root package name */
    public Rect f281414d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f281415e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f281416f;

    /* renamed from: g, reason: collision with root package name */
    public l f281417g;

    /* renamed from: h, reason: collision with root package name */
    public di5.a f281418h;

    /* renamed from: i, reason: collision with root package name */
    public di5.a f281419i;

    /* renamed from: j, reason: collision with root package name */
    public di5.a f281420j;

    public static final void a(a aVar, MotionEvent motionEvent, float f16, float f17) {
        aVar.f281413c = f16;
        l lVar = aVar.f281417g;
        if (lVar != null) {
            lVar.invoke(Float.valueOf(f16));
        }
        aVar.f281411a = f17;
        m2.j("FinderSpeedGestureDetector", "onSpeedChange " + motionEvent.getX(0), null);
    }
}

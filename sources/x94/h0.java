package x94;

import android.content.Context;
import android.media.AudioManager;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f421677a;

    /* renamed from: b, reason: collision with root package name */
    public final View f421678b;

    /* renamed from: d, reason: collision with root package name */
    public GestureDetector f421680d;

    /* renamed from: e, reason: collision with root package name */
    public final c f421681e;

    /* renamed from: f, reason: collision with root package name */
    public float f421682f;

    /* renamed from: c, reason: collision with root package name */
    public g0 f421679c = g0.None;

    /* renamed from: g, reason: collision with root package name */
    public int f421683g = 0;

    /* renamed from: h, reason: collision with root package name */
    public float f421684h = 0.0f;

    /* renamed from: i, reason: collision with root package name */
    public int f421685i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f421686j = 0;

    /* renamed from: k, reason: collision with root package name */
    public final Runnable f421687k = new e0(this);

    public h0(Context context, View view, c cVar) {
        this.f421682f = 0.0f;
        this.f421677a = context;
        this.f421681e = cVar;
        this.f421678b = view;
        this.f421680d = new GestureDetector(context, new f0(this));
        this.f421682f = oi4.i1.b(context);
    }

    public void a(MotionEvent motionEvent) {
        c cVar = this.f421681e;
        boolean zG = cVar.g();
        g0 g0Var = g0.None;
        if (!zG) {
            this.f421679c = g0Var;
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        Context context = this.f421677a;
        if (actionMasked == 0) {
            this.f421684h = motionEvent.getRawX();
            this.f421683g = ((AudioManager) context.getSystemService("audio")).getStreamVolume(3);
            this.f421682f = oi4.i1.b(context);
        }
        GestureDetector gestureDetector = this.f421680d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/TopStoryGestureController", "handleTouchEvent", "(Landroid/view/MotionEvent;)V", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/topstory/ui/video/TopStoryGestureController", "handleTouchEvent", "(Landroid/view/MotionEvent;)V", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if (actionMasked == 1 || actionMasked == 3) {
            g0 g0Var2 = this.f421679c;
            if (g0Var2 == g0.FastBackwardOrForward) {
                cVar.f(this.f421686j, motionEvent.getRawX() - this.f421684h);
                this.f421685i = -1;
                this.f421686j = 0;
                this.f421684h = 0.0f;
            } else if (g0Var2 == g0.Volume) {
                cVar.b(this.f421683g / ((AudioManager) context.getSystemService("audio")).getStreamMaxVolume(3));
            } else if (g0Var2 == g0.Brightness) {
                cVar.e(this.f421682f);
            }
            this.f421679c = g0Var;
        }
    }
}

package md2;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.SeekBar;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class f3 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SeekBar f304038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f304039e;

    public f3(SeekBar seekBar, int i16) {
        this.f304038d = seekBar;
        this.f304039e = i16;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil$setSeekBarTouchDelegate$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        Rect rect = new Rect();
        SeekBar seekBar = this.f304038d;
        seekBar.getHitRect(rect);
        float y16 = motionEvent.getY();
        int i16 = rect.top;
        int i17 = this.f304039e;
        if (y16 < i16 - i17 || motionEvent.getY() > rect.bottom + i17 || motionEvent.getX() < rect.left || motionEvent.getX() > rect.right) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil$setSeekBarTouchDelegate$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), motionEvent.getX() - rect.left, rect.top + (rect.height() / 2.0f), motionEvent.getMetaState());
        kotlin.jvm.internal.o.f(motionEventObtain, "obtain(...)");
        boolean zOnTouchEvent = seekBar.onTouchEvent(motionEventObtain);
        ie0.a.i(zOnTouchEvent, this, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil$setSeekBarTouchDelegate$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zOnTouchEvent;
    }
}

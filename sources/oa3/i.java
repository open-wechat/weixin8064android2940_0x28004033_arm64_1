package oa3;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.music.ui.view.MusicMainSeekBar;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ MusicMainSeekBar f317528d;

    public i(MusicMainSeekBar musicMainSeekBar) {
        this.f317528d = musicMainSeekBar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/music/ui/view/MusicMainSeekBar$initView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        Rect rect = new Rect();
        MusicMainSeekBar musicMainSeekBar = this.f317528d;
        wc0.a aVar = musicMainSeekBar.f142003g;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("seekBarBinding");
            throw null;
        }
        aVar.f390421c.getHitRect(rect);
        if (motionEvent.getY() < rect.top - 500 || motionEvent.getY() > rect.bottom + 500) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/music/ui/view/MusicMainSeekBar$initView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        float fHeight = rect.top + (rect.height() / 2);
        float x16 = motionEvent.getX() - rect.left;
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), x16 < 0.0f ? 0.0f : x16 > ((float) rect.width()) ? rect.width() : x16, fHeight, motionEvent.getMetaState());
        wc0.a aVar2 = musicMainSeekBar.f142003g;
        if (aVar2 == null) {
            kotlin.jvm.internal.o.o("seekBarBinding");
            throw null;
        }
        boolean zOnTouchEvent = aVar2.f390421c.onTouchEvent(motionEventObtain);
        ie0.a.i(zOnTouchEvent, this, "com/tencent/mm/plugin/music/ui/view/MusicMainSeekBar$initView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zOnTouchEvent;
    }
}

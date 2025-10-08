package oa3;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.plugin.music.ui.view.MusicPlayerLyricView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class m extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ MusicPlayerLyricView f317535d;

    public m(MusicPlayerLyricView musicPlayerLyricView) {
        this.f317535d = musicPlayerLyricView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/music/ui/view/MusicPlayerLyricView$2", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/music/ui/view/MusicPlayerLyricView$2", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/music/ui/view/MusicPlayerLyricView$2", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/plugin/music/ui/view/MusicPlayerLyricView$2", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        MusicPlayerLyricView musicPlayerLyricView = this.f317535d;
        if (musicPlayerLyricView.g()) {
            musicPlayerLyricView.getClass();
        }
        return super.onDown(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        MusicPlayerLyricView musicPlayerLyricView = this.f317535d;
        if (!musicPlayerLyricView.g()) {
            return super.onFling(motionEvent, motionEvent2, f16, f17);
        }
        musicPlayerLyricView.C.fling(0, (int) musicPlayerLyricView.D, 0, (int) f17, 0, 0, (int) musicPlayerLyricView.f(((ArrayList) musicPlayerLyricView.f142008h).size() - 1), (int) musicPlayerLyricView.f(0));
        musicPlayerLyricView.H = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/music/ui/view/MusicPlayerLyricView$2", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        super.onLongPress(motionEvent);
        ie0.a.h(this, "com/tencent/mm/plugin/music/ui/view/MusicPlayerLyricView$2", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        MusicPlayerLyricView musicPlayerLyricView = this.f317535d;
        if (!musicPlayerLyricView.g()) {
            return super.onScroll(motionEvent, motionEvent2, f16, f17);
        }
        float f18 = musicPlayerLyricView.D + (-f17);
        musicPlayerLyricView.D = f18;
        musicPlayerLyricView.D = Math.min(f18, musicPlayerLyricView.f(0));
        musicPlayerLyricView.D = Math.max(musicPlayerLyricView.D, musicPlayerLyricView.f(((ArrayList) musicPlayerLyricView.f142008h).size() - 1));
        musicPlayerLyricView.invalidate();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        MusicPlayerLyricView musicPlayerLyricView = this.f317535d;
        if (musicPlayerLyricView.g() && musicPlayerLyricView.F) {
            int y16 = musicPlayerLyricView.N - ((int) motionEvent.getY());
            float fAbs = Float.MAX_VALUE;
            int i16 = 0;
            for (int i17 = 0; i17 < ((ArrayList) musicPlayerLyricView.f142008h).size(); i17++) {
                float f16 = y16;
                if (Math.abs((musicPlayerLyricView.D + f16) - musicPlayerLyricView.f(i17)) < fAbs) {
                    fAbs = Math.abs((musicPlayerLyricView.D + f16) - musicPlayerLyricView.f(i17));
                    i16 = i17;
                }
            }
            long j16 = ((p) ((ArrayList) musicPlayerLyricView.f142008h).get(i16)).f317538d;
            musicPlayerLyricView.a();
            musicPlayerLyricView.getClass();
        }
        return super.onSingleTapConfirmed(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/music/ui/view/MusicPlayerLyricView$2", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/music/ui/view/MusicPlayerLyricView$2", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return zOnSingleTapUp;
    }
}

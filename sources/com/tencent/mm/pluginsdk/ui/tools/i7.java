package com.tencent.mm.pluginsdk.ui.tools;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class i7 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ VideoPlayerSeekBar f181267d;

    public i7(VideoPlayerSeekBar videoPlayerSeekBar) {
        this.f181267d = videoPlayerSeekBar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/VideoPlayerSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        VideoPlayerSeekBar videoPlayerSeekBar = this.f181267d;
        if (action == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayerSeekBar", "ontouch down", null);
            int i16 = VideoPlayerSeekBar.D;
            videoPlayerSeekBar.f152731s = false;
            videoPlayerSeekBar.f152732t = motionEvent.getX();
            oq3.e eVar = videoPlayerSeekBar.f152719d;
            if (eVar != null) {
                eVar.b();
            }
        } else if (motionEvent.getAction() == 2) {
            float x16 = motionEvent.getX();
            int i17 = VideoPlayerSeekBar.D;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) videoPlayerSeekBar.f152723h.getLayoutParams();
            int iW = VideoPlayerSeekBar.w(videoPlayerSeekBar, layoutParams.leftMargin + ((int) (x16 - videoPlayerSeekBar.f152732t)), videoPlayerSeekBar.f181003y);
            layoutParams.leftMargin = iW;
            videoPlayerSeekBar.f152723h.setLayoutParams(layoutParams);
            int i18 = videoPlayerSeekBar.f181003y.value;
            if (videoPlayerSeekBar.f152727o > 0) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) videoPlayerSeekBar.f152721f.getLayoutParams();
                layoutParams2.width = iW;
                videoPlayerSeekBar.f152721f.setLayoutParams(layoutParams2);
            }
            videoPlayerSeekBar.setPlayTimeText(i18);
            oq3.e eVar2 = videoPlayerSeekBar.f152719d;
            if (eVar2 != null) {
                eVar2.d(i18);
            }
            videoPlayerSeekBar.f152731s = true;
        } else {
            int i19 = VideoPlayerSeekBar.D;
            int i26 = videoPlayerSeekBar.f152728p;
            if (videoPlayerSeekBar.f152731s) {
                i26 = videoPlayerSeekBar.f181003y.value;
                videoPlayerSeekBar.f152728p = i26;
            }
            if (videoPlayerSeekBar.f152719d != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayerSeekBar", "current time : " + i26, null);
                videoPlayerSeekBar.f152719d.a(i26);
            }
            videoPlayerSeekBar.f152731s = false;
        }
        ie0.a.i(true, this, "com/tencent/mm/pluginsdk/ui/tools/VideoPlayerSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}

package f42;

import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.plugin.finder.edit.FinderLiveFixRatioPhoneEditPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ Button f225859d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveFixRatioPhoneEditPluginLayout f225860e;

    public f(Button button, FinderLiveFixRatioPhoneEditPluginLayout finderLiveFixRatioPhoneEditPluginLayout) {
        this.f225859d = button;
        this.f225860e = finderLiveFixRatioPhoneEditPluginLayout;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/edit/FinderLiveFixRatioPhoneEditPluginLayout$setLiveEditLayout$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        m2.j("MicroMsg.EditPhotoPluginLayout", "action " + motionEvent.getAction(), null);
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            this.f225859d.setVisibility(0);
        }
        int i16 = FinderLiveFixRatioPhoneEditPluginLayout.f99536x;
        boolean zOnTouchEvent = this.f225860e.onTouchEvent(motionEvent);
        ie0.a.i(zOnTouchEvent, this, "com/tencent/mm/plugin/finder/edit/FinderLiveFixRatioPhoneEditPluginLayout$setLiveEditLayout$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zOnTouchEvent;
    }
}

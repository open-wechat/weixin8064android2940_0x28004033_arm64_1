package ui3;

import android.widget.CompoundButton;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordPluginLayout;

/* loaded from: classes13.dex */
public final class p1 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecordPluginLayout f373172a;

    public p1(RecordPluginLayout recordPluginLayout) {
        this.f373172a = recordPluginLayout;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        buttonView.setVisibility(0);
        dn0.j recordController = this.f373172a.getRecordController();
        if (recordController != null) {
            recordController.n("cameraeffect.request.stabilization", z16);
        }
    }
}

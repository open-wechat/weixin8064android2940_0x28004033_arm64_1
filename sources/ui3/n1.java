package ui3;

import android.widget.CompoundButton;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordPluginLayout;

/* loaded from: classes13.dex */
public final class n1 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecordPluginLayout f373161a;

    public n1(RecordPluginLayout recordPluginLayout) {
        this.f373161a = recordPluginLayout;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        buttonView.setVisibility(0);
        dn0.j recordController = this.f373161a.getRecordController();
        if (recordController != null) {
            recordController.n("cameraeffect.request.hdrchecker", z16);
        }
    }
}

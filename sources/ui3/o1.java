package ui3;

import android.widget.CompoundButton;
import android.widget.Switch;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordPluginLayout;

/* loaded from: classes13.dex */
public final class o1 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecordPluginLayout f373167a;

    public o1(RecordPluginLayout recordPluginLayout) {
        this.f373167a = recordPluginLayout;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        buttonView.setVisibility(0);
        RecordPluginLayout recordPluginLayout = this.f373167a;
        if (((Switch) recordPluginLayout.findViewById(R.id.f40664cu1)).isChecked() && z16) {
            ((Switch) recordPluginLayout.findViewById(R.id.f40664cu1)).setChecked(false);
        }
        dn0.j recordController = recordPluginLayout.getRecordController();
        if (recordController != null) {
            recordController.n("cameraeffect.request.hdr", z16);
        }
    }
}

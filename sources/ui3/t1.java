package ui3;

import android.widget.Switch;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordPluginLayout;

/* loaded from: classes13.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordPluginLayout f373193d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(RecordPluginLayout recordPluginLayout) {
        super(1);
        this.f373193d = recordPluginLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        RecordPluginLayout recordPluginLayout = this.f373193d;
        if (zBooleanValue) {
            ((Switch) recordPluginLayout.findViewById(R.id.gxj)).setChecked(true);
            ((Switch) recordPluginLayout.findViewById(R.id.f40664cu1)).setChecked(false);
        } else {
            ((Switch) recordPluginLayout.findViewById(R.id.gxj)).setChecked(false);
            ((Switch) recordPluginLayout.findViewById(R.id.f40664cu1)).setChecked(true);
        }
        return oh5.f0.f319900a;
    }
}

package fn2;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.autogen.mmdata.rpt.FinderShowInWXProfileStruct;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.plugin.vlog.model.v0;

/* loaded from: classes13.dex */
public final class z extends gc4.h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(BasePluginLayout pluginLayout) {
        super(pluginLayout);
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
    }

    @Override // gc4.h, gc4.k
    public void a(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        super.a(intent);
        FinderShowInWXProfileStruct finderShowInWXProfileStruct = (FinderShowInWXProfileStruct) this.f237277d;
        if (finderShowInWXProfileStruct == null) {
            return;
        }
        finderShowInWXProfileStruct.p("99");
    }

    @Override // gc4.h, ui3.z
    public void l(ui3.y status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        BasePluginLayout basePluginLayout = this.f237267e;
        if (iOrdinal != 48) {
            if (iOrdinal == 50) {
                cn2.e eVar = (cn2.e) basePluginLayout.j(cn2.e.class);
                if (eVar != null) {
                    EditorAudioView editorAudioView = eVar.f25435g;
                    if (editorAudioView != null ? editorAudioView.isShowFinderSelectPanel() : false) {
                        EditorAudioView editorAudioView2 = eVar.f25435g;
                        i(editorAudioView2 != null ? editorAudioView2.f146742y0 : false);
                        return;
                    }
                    return;
                }
                return;
            }
            if (iOrdinal != 94 && iOrdinal != 95) {
                return;
            }
        }
        cn2.e eVar2 = (cn2.e) basePluginLayout.j(cn2.e.class);
        if (eVar2 == null || !v0.a()) {
            return;
        }
        EditorAudioView editorAudioView3 = eVar2.f25435g;
        j(editorAudioView3 != null ? editorAudioView3.isShowFinderRedDot() : false);
    }
}

package com.tencent.mm.plugin.recordvideo.plugin.parent;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import bv4.n0;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import f12.o2;
import fn0.b;
import gi3.e;
import jb0.v;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import st2.p;
import uh3.y;
import ui3.b1;
import yi3.h;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/MusicMvEditVideoPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/EditorVideoPluginLayoutNew;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MusicMvEditVideoPluginLayout extends EditorVideoPluginLayoutNew {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMvEditVideoPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) throws Resources.NotFoundException {
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        super.k(navigator, configProvider);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.EditorVideoPluginLayoutNew, com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, ui3.z
    public void l(ui3.y status, Bundle bundle) throws JSONException {
        o.g(status, "status");
        if (b1.f373094a[status.ordinal()] == 1) {
            super.l(ui3.y.f373248u1, bundle);
        } else {
            super.l(status, bundle);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.EditorVideoPluginLayoutNew, com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(b bVar) {
        if (bVar != null) {
            v vVar = (v) n0.c(v.class);
            String str = bVar.f231923a;
            ((o2) vVar).getClass();
            com.tencent.mm.plugin.sight.base.b bVarC = p.f358923a.c(str);
            RecordConfigProvider configProvider = getConfigProvider();
            String str2 = configProvider != null ? configProvider.B : null;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            m2.j("MicroMsg.MusicMvEditVideoPluginLayout", "videoInfo:" + bVarC + ", path:" + bVar.f231923a + ',' + w6.k(bVar.f231923a) + ", thumb:" + bVar.f231924b + ',' + w6.k(bVar.f231924b) + ", outputVideoPath:" + str3, null);
            if (!x8.K0(str3)) {
                w6.c(bVar.f231923a, str3);
            }
            e.f247261c.a(getContext(), new CaptureDataManager$CaptureVideoNormalModel(Boolean.TRUE, str3, bVar.f231924b, Long.valueOf(bVarC.f152630a), Boolean.FALSE, h.f437076a.l()));
        }
    }
}

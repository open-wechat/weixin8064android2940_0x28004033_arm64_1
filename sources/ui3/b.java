package ui3;

import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout;

/* loaded from: classes13.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseEditVideoPluginLayout f373092d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(BaseEditVideoPluginLayout baseEditVideoPluginLayout) {
        super(0);
        this.f373092d = baseEditVideoPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        Bundle bundle;
        BaseEditVideoPluginLayout baseEditVideoPluginLayout = this.f373092d;
        RecordConfigProvider recordConfigProvider = baseEditVideoPluginLayout.configProvider;
        ti3.e eVar = new ti3.e(baseEditVideoPluginLayout, baseEditVideoPluginLayout, (recordConfigProvider == null || (bundle = recordConfigProvider.M) == null) ? true : bundle.getBoolean("key_use_music_panel_v2"));
        baseEditVideoPluginLayout.getPluginList().add(eVar);
        return eVar;
    }
}

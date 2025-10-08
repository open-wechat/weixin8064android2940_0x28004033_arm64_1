package ks0;

import com.tencent.mm.plugin.recordvideo.ui.editor.music.drawer.TemplateClipMusicPickerComponentLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f293848d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f293848d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        e eVar = this.f293848d;
        TemplateClipMusicPickerComponentLayout templateClipMusicPickerComponentLayout = (TemplateClipMusicPickerComponentLayout) eVar.f293850b.invoke();
        templateClipMusicPickerComponentLayout.getClass();
        m2.j("MicroMsg.AutoRegisterComponentLayout", "setupConfig: ", null);
        templateClipMusicPickerComponentLayout.setupLyricsGroup(false);
        templateClipMusicPickerComponentLayout.n(true, false);
        templateClipMusicPickerComponentLayout.setBehaviorCallback(new c(eVar));
        return templateClipMusicPickerComponentLayout;
    }
}

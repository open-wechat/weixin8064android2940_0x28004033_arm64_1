package xs0;

import com.tencent.maas.model.MJMusicInfo;
import j1.d5;

/* loaded from: classes6.dex */
public final /* synthetic */ class l0 extends kotlin.jvm.internal.m implements di5.p {
    public l0(Object obj) {
        super(2, obj, b2.class, "performSwitchMusicV2", "performSwitchMusicV2(Ljava/lang/String;Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/component/IMaasSnsMusicPickerBizNotify;)V", 0);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d5 d5Var;
        MJMusicInfo mJMusicInfo;
        String p06 = (String) obj;
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c cVar = (com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c) obj2;
        kotlin.jvm.internal.o.g(p06, "p0");
        b2 b2Var = (b2) this.receiver;
        es0.b1 b1Var = b2Var.f427301m;
        String musicID = (b1Var == null || (d5Var = b1Var.f223351b) == null || (mJMusicInfo = (MJMusicInfo) d5Var.getValue()) == null) ? null : mJMusicInfo.getMusicID();
        if (musicID == null) {
            musicID = "";
        }
        if (kotlin.jvm.internal.o.b(p06, musicID)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "same music, no need to switch", null);
            if (cVar != null) {
                ((com.tencent.mm.plugin.recordvideo.ui.editor.music.component.e1) cVar).a(new jk3.h(null, 1, null), p06);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "performSwitchMusicV2: musicId " + p06 + " ready", null);
            kotlinx.coroutines.l.d(b2Var.getMainScope(), null, null, new s1(p06, b2Var, cVar, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}

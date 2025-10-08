package xs0;

import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.R;
import j1.d5;

/* loaded from: classes6.dex */
public final /* synthetic */ class t extends kotlin.jvm.internal.m implements di5.l {
    public t(Object obj) {
        super(1, obj, b2.class, "performSwitchMusic", "performSwitchMusic(Ljava/lang/String;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d5 d5Var;
        MJMusicInfo mJMusicInfo;
        String p06 = (String) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        b2 b2Var = (b2) this.receiver;
        es0.b1 b1Var = b2Var.f427301m;
        String musicID = (b1Var == null || (d5Var = b1Var.f223351b) == null || (mJMusicInfo = (MJMusicInfo) d5Var.getValue()) == null) ? null : mJMusicInfo.getMusicID();
        if (musicID == null) {
            musicID = "";
        }
        if (kotlin.jvm.internal.o.b(p06, musicID)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "same music, no need to switch", null);
        } else {
            as0.f0 f0VarT3 = b2Var.T3();
            f0VarT3.d(b2Var.getString(R.string.gvu));
            f0VarT3.e(false);
            kotlinx.coroutines.l.d(b2Var.getMainScope(), null, null, new n1(b2Var, p06, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}

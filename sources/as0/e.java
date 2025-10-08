package as0;

import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import es0.b1;
import j1.d5;

/* loaded from: classes6.dex */
public final /* synthetic */ class e extends kotlin.jvm.internal.m implements di5.l {
    public e(Object obj) {
        super(1, obj, y.class, "performSwitchMusic", "performSwitchMusic(Ljava/lang/String;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d5 d5Var;
        MJMusicInfo mJMusicInfo;
        String p06 = (String) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        y yVar = (y) this.receiver;
        yVar.getClass();
        b1 b1Var = yVar.f8906h;
        String musicID = (b1Var == null || (d5Var = b1Var.f223351b) == null || (mJMusicInfo = (MJMusicInfo) d5Var.getValue()) == null) ? null : mJMusicInfo.getMusicID();
        if (musicID == null) {
            musicID = "";
        }
        if (kotlin.jvm.internal.o.b(p06, musicID)) {
            m2.j("MaasBaseUILogicUIC", "same music, no need to switch", null);
        } else {
            f0 f0VarC3 = yVar.C3();
            f0VarC3.d(yVar.getString(R.string.gvu));
            f0VarC3.e(false);
            kotlinx.coroutines.l.d(yVar.getMainScope(), null, null, new s(yVar, p06, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}

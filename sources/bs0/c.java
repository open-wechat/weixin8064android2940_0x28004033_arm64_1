package bs0;

import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.mj_template.album_template.multi_template.MMMusicManager;
import com.tencent.mm.sdk.platformtools.m2;
import j1.p4;

/* loaded from: classes6.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ MMMusicManager f17594d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(MMMusicManager mMMusicManager) {
        super(1);
        this.f17594d = mMMusicManager;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String musicId = (String) obj;
        kotlin.jvm.internal.o.g(musicId, "musicId");
        MMMusicManager mMMusicManager = this.f17594d;
        if (kotlin.jvm.internal.o.b(musicId, ((MJMusicInfo) ((p4) mMMusicManager.f65639g).getValue()).getMusicID())) {
            m2.s("MicroMsg.MMMusicManager", "switch music: current play music is " + musicId + ", no need to switch", null);
        } else {
            mMMusicManager.a(musicId);
        }
        return oh5.f0.f319900a;
    }
}

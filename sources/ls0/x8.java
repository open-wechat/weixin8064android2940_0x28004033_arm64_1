package ls0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.model.MJMusicInfo;

/* loaded from: classes15.dex */
public final class x8 implements com.tencent.maas.camstudio.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f300166a;

    public x8(di5.p pVar) {
        this.f300166a = pVar;
    }

    @Override // com.tencent.maas.camstudio.s
    public final void a(MJMusicInfo mJMusicInfo, MJError mJError) {
        this.f300166a.invoke(mJMusicInfo != null ? mJMusicInfo.getMusicID() : null, mJError);
    }
}

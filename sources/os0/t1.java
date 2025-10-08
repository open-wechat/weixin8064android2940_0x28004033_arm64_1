package os0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.MJMusicOptions;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import ls0.l7;

/* loaded from: classes6.dex */
public final class t1 implements MJMovieSession.OnComplete {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f322039a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l7 f322040b;

    public t1(MaasSdkUIC maasSdkUIC, l7 l7Var) {
        this.f322039a = maasSdkUIC;
        this.f322040b = l7Var;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.OnComplete
    public final void onComplete(MJError mJError) {
        MJMusicInfo musicInfo;
        String musicID = null;
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "performCreationWithTemplate: onComplete " + mJError, null);
        if (mJError == null) {
            MaasSdkUIC maasSdkUIC = this.f322039a;
            maasSdkUIC.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "triggerRecommend: ", null);
            l7 l7Var = this.f322040b;
            d05.e.launch$default(maasSdkUIC, null, null, new p2(l7Var, maasSdkUIC, null), 3, null);
            MJMusicOptions currentMusicOptions = l7Var.f299793a.getCurrentMusicOptions();
            if (currentMusicOptions != null && (musicInfo = currentMusicOptions.getMusicInfo()) != null) {
                musicID = musicInfo.getMusicID();
            }
            if (musicID == null) {
                musicID = "";
            }
            String str = maasSdkUIC.f65688r;
            String str2 = maasSdkUIC.f65689s;
            maasSdkUIC.f65691u.put(str + '-' + str2, musicID);
        }
    }
}

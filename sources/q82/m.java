package q82;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.trtc.TXChorusMusicPlayer;
import java.nio.ByteBuffer;
import java.util.List;
import s82.u;

/* loaded from: classes14.dex */
public final class m implements TXChorusMusicPlayer.ITXChorusPlayerListener {

    /* renamed from: a */
    public final /* synthetic */ o f333657a;

    public m(o oVar) {
        this.f333657a = oVar;
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer.ITXChorusPlayerListener
    public void onChorusError(TXChorusMusicPlayer.TXChorusError tXChorusError, String str) {
        o oVar = this.f333657a;
        m2.j(oVar.f333661c, "onChorusError errorType: " + tXChorusError + ", errorMsg: " + str, null);
        b bVar = oVar.f333663e;
        if (bVar != null) {
            ae2.q qVar = oVar.f333660b;
            bVar.Q2(qVar != null ? qVar.a() : "", tXChorusError != null ? tXChorusError.ordinal() : 0);
        }
        oVar.f333668j = false;
        oVar.f333667i = true;
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer.ITXChorusPlayerListener
    public void onChorusMusicLoadProgress(String str, float f16) {
        m2.j(this.f333657a.f333661c, "onChorusMusicLoadProgress p0: " + str + ", p1: " + f16, null);
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer.ITXChorusPlayerListener
    public void onChorusMusicLoadSucceed(String str, List list, List list2) {
        m2.j(this.f333657a.f333661c, "onChorusMusicLoadSucceed musicId: " + str + ", lyricList: " + list + ", pitchList: " + list2, null);
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer.ITXChorusPlayerListener
    public void onChorusPaused() {
        o oVar = this.f333657a;
        m2.j(oVar.f333661c, "onChorusPaused", null);
        oVar.f333668j = false;
        oVar.f333667i = false;
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer.ITXChorusPlayerListener
    public void onChorusRequireLoadMusic(String str) {
        ae2.o oVar;
        ae2.o oVar2;
        ae2.o oVar3;
        o oVar4 = this.f333657a;
        String str2 = oVar4.f333661c;
        StringBuilder sb6 = new StringBuilder("onChorusRequireLoadMusic musicId: ");
        sb6.append(str);
        sb6.append(" path: ");
        ae2.q qVar = oVar4.f333660b;
        String str3 = null;
        sb6.append((qVar == null || (oVar3 = qVar.f2679c) == null) ? null : oVar3.f2672b);
        m2.j(str2, sb6.toString(), null);
        if (oVar4.f333669k != TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger) {
            TXChorusMusicPlayer.TXChorusExternalMusicParams tXChorusExternalMusicParams = new TXChorusMusicPlayer.TXChorusExternalMusicParams();
            ae2.q qVar2 = oVar4.f333660b;
            tXChorusExternalMusicParams.musicUrl = (qVar2 == null || (oVar2 = qVar2.f2679c) == null) ? null : oVar2.f2673c;
            tXChorusExternalMusicParams.musicId = str;
            if (qVar2 != null && (oVar = qVar2.f2679c) != null) {
                str3 = oVar.f2672b;
            }
            tXChorusExternalMusicParams.accompanyUrl = str3;
            tXChorusExternalMusicParams.isEncrypted = false;
            TXChorusMusicPlayer tXChorusMusicPlayer = oVar4.f333662d;
            if (tXChorusMusicPlayer != null) {
                tXChorusMusicPlayer.loadExternalMusic(tXChorusExternalMusicParams);
            }
            oVar4.e(((u) oVar4.f333659a).d() ? p.f333671e : p.f333670d);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer.ITXChorusPlayerListener
    public void onChorusResumed() {
        o oVar = this.f333657a;
        m2.j(oVar.f333661c, "onChorusResumed", null);
        b bVar = oVar.f333663e;
        if (bVar != null) {
            ae2.q qVar = oVar.f333660b;
            bVar.X(qVar != null ? qVar.a() : "", oVar.f());
        }
        oVar.f333668j = true;
        oVar.f333667i = false;
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer.ITXChorusPlayerListener
    public void onChorusStarted() {
        o oVar = this.f333657a;
        m2.j(oVar.f333661c, "onChorusStarted", null);
        b bVar = oVar.f333663e;
        if (bVar != null) {
            ae2.q qVar = oVar.f333660b;
            bVar.H(qVar != null ? qVar.a() : "", 0);
        }
        oVar.f333668j = true;
        oVar.f333667i = false;
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer.ITXChorusPlayerListener
    public void onChorusStopped() {
        o oVar = this.f333657a;
        m2.j(oVar.f333661c, "onChorusStopped", null);
        b bVar = oVar.f333663e;
        if (bVar != null) {
            ae2.q qVar = oVar.f333660b;
            bVar.f1(qVar != null ? qVar.a() : "", 0);
        }
        oVar.f333668j = false;
        oVar.f333667i = true;
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer.ITXChorusPlayerListener
    public void onMusicProgressUpdated(long j16, long j17) {
        o oVar = this.f333657a;
        oVar.f333665g = j16;
        b bVar = oVar.f333663e;
        if (bVar != null) {
            ae2.q qVar = oVar.f333660b;
            bVar.B1(qVar != null ? qVar.a() : "", j16, j17);
        }
        if (j16 >= j17) {
            m2.j(oVar.f333661c, "onChorusCompleted", null);
            b bVar2 = oVar.f333663e;
            if (bVar2 != null) {
                ae2.q qVar2 = oVar.f333660b;
                bVar2.f1(qVar2 != null ? qVar2.a() : "", 0);
            }
            oVar.f333668j = false;
            oVar.f333667i = true;
        }
        oVar.f333666h = System.currentTimeMillis();
        String str = oVar.f333661c;
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer.ITXChorusPlayerListener
    public void onNetworkQualityUpdated(int i16, int i17, int i18) {
        m2.j(this.f333657a.f333661c, "onNetworkQualityUpdated quality: " + i16 + ", rtt: " + i17 + ", loss: " + i18, null);
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer.ITXChorusPlayerListener
    public void onVoicePitchUpdated(int i16, boolean z16, long j16) {
        m2.j(this.f333657a.f333661c, "onVoicePitchUpdated \u6f14\u5531\u97f3\u9ad8\uff1a" + i16 + ", " + z16 + ", " + j16, null);
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer.ITXChorusPlayerListener
    public void onVoiceScoreUpdated(int i16, int i17, int i18) {
        m2.j(this.f333657a.f333661c, "onVoiceScoreUpdated \u4e0a\u4e00\u53e5\u7684\u5206\u6570\uff1a" + i16 + ", \u5e73\u5747\u5206\uff1a" + i17, null);
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer.ITXChorusPlayerListener
    public void shouldDecryptAudioData(ByteBuffer byteBuffer) {
        m2.j(this.f333657a.f333661c, "shouldDecryptAudioData", null);
    }
}

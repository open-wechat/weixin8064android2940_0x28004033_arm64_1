package vg5;

import com.tme.karaoke.lib_singscore.IScoreResultCallback;
import com.tme.karaoke.lib_singscore.ScoreResult;

/* loaded from: classes6.dex */
public final class j implements IScoreResultCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f381586a;

    public j(h hVar) {
        this.f381586a = hVar;
    }

    @Override // com.tme.karaoke.lib_singscore.IScoreResultCallback
    public void scoreResultCallback(ScoreResult scoreResult, float f16) {
        IScoreResultCallback iScoreResultCallback = this.f381586a.f381568h;
        if (iScoreResultCallback != null) {
            iScoreResultCallback.scoreResultCallback(scoreResult, f16);
        }
    }
}

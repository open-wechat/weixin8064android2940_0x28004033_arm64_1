package ra3;

import com.tencent.pigeon.mm_foundation.FlutterMusicInfo;
import com.tencent.pigeon.mm_foundation.MusicCallbackApi;
import gf5.kb0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f343818d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f343819e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kb0 f343820f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i16, g gVar, kb0 kb0Var) {
        super(0);
        this.f343818d = i16;
        this.f343819e = gVar;
        this.f343820f = kb0Var;
    }

    @Override // di5.a
    public Object invoke() {
        FlutterMusicInfo flutterMusicInfoC;
        int i16 = this.f343818d;
        kb0 kb0Var = this.f343820f;
        g gVar = this.f343819e;
        switch (i16) {
            case 3:
                flutterMusicInfoC = kb0Var != null ? gVar.c(kb0Var) : null;
                if (flutterMusicInfoC == null) {
                    gVar.getClass();
                    break;
                } else {
                    MusicCallbackApi musicCallbackApi = gVar.f343831d;
                    if (musicCallbackApi != null) {
                        musicCallbackApi.onStartPlay(flutterMusicInfoC, new j(gVar));
                        break;
                    }
                }
                break;
            case 4:
                flutterMusicInfoC = kb0Var != null ? gVar.c(kb0Var) : null;
                if (flutterMusicInfoC == null) {
                    gVar.getClass();
                    break;
                } else {
                    MusicCallbackApi musicCallbackApi2 = gVar.f343831d;
                    if (musicCallbackApi2 != null) {
                        musicCallbackApi2.onEndedPlay(flutterMusicInfoC, new j(gVar));
                        break;
                    }
                }
                break;
            case 5:
                flutterMusicInfoC = kb0Var != null ? gVar.c(kb0Var) : null;
                if (flutterMusicInfoC == null) {
                    gVar.getClass();
                    break;
                } else {
                    MusicCallbackApi musicCallbackApi3 = gVar.f343831d;
                    if (musicCallbackApi3 != null) {
                        musicCallbackApi3.onPausePlay(flutterMusicInfoC, l.f343829d);
                        break;
                    }
                }
                break;
            case 6:
                flutterMusicInfoC = kb0Var != null ? gVar.c(kb0Var) : null;
                if (flutterMusicInfoC == null) {
                    gVar.getClass();
                    break;
                } else {
                    MusicCallbackApi musicCallbackApi4 = gVar.f343831d;
                    if (musicCallbackApi4 != null) {
                        musicCallbackApi4.onResumePlay(flutterMusicInfoC, new j(gVar));
                        break;
                    }
                }
                break;
            case 9:
                flutterMusicInfoC = kb0Var != null ? gVar.c(kb0Var) : null;
                if (flutterMusicInfoC == null) {
                    gVar.getClass();
                    break;
                } else {
                    MusicCallbackApi musicCallbackApi5 = gVar.f343831d;
                    if (musicCallbackApi5 != null) {
                        musicCallbackApi5.onSeeking(flutterMusicInfoC, new j(gVar));
                        break;
                    }
                }
                break;
            case 10:
                flutterMusicInfoC = kb0Var != null ? gVar.c(kb0Var) : null;
                if (flutterMusicInfoC == null) {
                    gVar.getClass();
                    break;
                } else {
                    MusicCallbackApi musicCallbackApi6 = gVar.f343831d;
                    if (musicCallbackApi6 != null) {
                        musicCallbackApi6.onSeeked(flutterMusicInfoC, new j(gVar));
                        break;
                    }
                }
                break;
            case 11:
                flutterMusicInfoC = kb0Var != null ? gVar.c(kb0Var) : null;
                if (flutterMusicInfoC == null) {
                    gVar.getClass();
                    break;
                } else {
                    MusicCallbackApi musicCallbackApi7 = gVar.f343831d;
                    if (musicCallbackApi7 != null) {
                        musicCallbackApi7.onStopPlay(flutterMusicInfoC, new j(gVar));
                        break;
                    }
                }
                break;
        }
        return f0.f319900a;
    }
}

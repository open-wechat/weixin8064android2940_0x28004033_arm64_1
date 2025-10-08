package rq0;

import android.os.Bundle;
import com.tencent.mm.mj_publisher.finder.movie_composing.uic.MovieComposingConfig;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class t5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MovieComposingConfig f348349d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(MovieComposingConfig movieComposingConfig) {
        super(0);
        this.f348349d = movieComposingConfig;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        String string2;
        String string3;
        RecordConfigProvider recordConfigProvider = this.f348349d.f65266m;
        if (recordConfigProvider == null) {
            return null;
        }
        Bundle bundle = recordConfigProvider.M;
        String string4 = bundle != null ? bundle.getString("KEY_ORIGIN_MUSIC_PATH") : null;
        if (com.tencent.mm.sdk.platformtools.x8.K0(string4)) {
            Bundle bundle2 = recordConfigProvider.M;
            if (bundle2 != null) {
                return (AudioCacheInfo) bundle2.getParcelable("KEY_SELECT_AUDIO_INFO");
            }
            return null;
        }
        Bundle bundle3 = recordConfigProvider.M;
        int i16 = bundle3 != null ? bundle3.getInt("KEY_ORIGIN_MUSIC_PLAY_DURATION", 0) : 0;
        if (i16 <= 0) {
            i16 = 1;
        }
        Bundle bundle4 = recordConfigProvider.M;
        if (bundle4 == null || (string = bundle4.getString("KEY_ORIGIN_MUSIC_AUTHOR")) == null) {
            string = "";
        }
        ArrayList arrayListD = !kotlin.jvm.internal.o.b(string, "") ? ph5.c0.d(string) : new ArrayList();
        Bundle bundle5 = recordConfigProvider.M;
        if (bundle5 == null || (string2 = bundle5.getString("KEY_ORIGIN_MUSIC_COVER_URL")) == null) {
            string2 = "";
        }
        Bundle bundle6 = recordConfigProvider.M;
        if (bundle6 == null || (string3 = bundle6.getString("KEY_ORIGIN_MUSIC_NAME")) == null) {
            string3 = "";
        }
        AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
        String string5 = recordConfigProvider.M.getString("KEY_FINDER_POST_MUSIC_FEEDID");
        audioCacheInfo.C = string5 != null ? string5 : "";
        audioCacheInfo.f146496e = (int) System.currentTimeMillis();
        Bundle bundle7 = recordConfigProvider.M;
        audioCacheInfo.f146504p = bundle7 != null ? bundle7.getBoolean("KEY_BGM_IF_ORIGIN") : false ? 1 : 2;
        audioCacheInfo.f146501m = true;
        audioCacheInfo.f146507s = true;
        audioCacheInfo.f146500i = string4;
        audioCacheInfo.f146508t = string3;
        audioCacheInfo.f146505q = i16;
        audioCacheInfo.f146510v = string2;
        audioCacheInfo.f146499h = arrayListD;
        audioCacheInfo.G = 10000;
        return audioCacheInfo;
    }
}

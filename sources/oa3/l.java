package oa3;

import com.tencent.mm.plugin.music.ui.view.MusicPlayerLyricView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f317533d;

    /* renamed from: e */
    public final /* synthetic */ MusicPlayerLyricView f317534e;

    public l(MusicPlayerLyricView musicPlayerLyricView, long j16) {
        this.f317534e = musicPlayerLyricView;
        this.f317533d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        MusicPlayerLyricView musicPlayerLyricView = this.f317534e;
        if (musicPlayerLyricView.g()) {
            ArrayList arrayList = (ArrayList) musicPlayerLyricView.f142008h;
            int size = arrayList.size();
            int i16 = 0;
            int i17 = 0;
            while (i17 <= size) {
                int i18 = (i17 + size) / 2;
                long j16 = ((p) arrayList.get(i18)).f317538d;
                long j17 = this.f317533d;
                if (j17 < j16) {
                    size = i18 - 1;
                } else {
                    i17 = i18 + 1;
                    if (i17 >= arrayList.size() || j17 < ((p) arrayList.get(i17)).f317538d) {
                        i16 = i18;
                        break;
                    }
                }
            }
            if (i16 != musicPlayerLyricView.E) {
                musicPlayerLyricView.E = i16;
                if (musicPlayerLyricView.F) {
                    musicPlayerLyricView.invalidate();
                } else {
                    musicPlayerLyricView.j(i16, musicPlayerLyricView.f142012o);
                }
            }
        }
    }
}

package u13;

import android.media.SoundPool;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class b implements SoundPool.OnLoadCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f368956a;

    public b(c cVar) {
        this.f368956a = cVar;
    }

    @Override // android.media.SoundPool.OnLoadCompleteListener
    public void onLoadComplete(SoundPool soundPool, int i16, int i17) {
        c cVar = this.f368956a;
        if (i17 == 0) {
            ((HashMap) cVar.f368959c).put(Integer.valueOf(i16), Boolean.TRUE);
        } else {
            ((HashMap) cVar.f368959c).put(Integer.valueOf(i16), Boolean.FALSE);
        }
    }
}

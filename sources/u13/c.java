package u13;

import android.media.SoundPool;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import jk.g;
import jt.s0;

/* loaded from: classes10.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final SoundPool f368957a;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f368960d = false;

    /* renamed from: b, reason: collision with root package name */
    public final Hashtable f368958b = new Hashtable();

    /* renamed from: c, reason: collision with root package name */
    public final Map f368959c = new HashMap();

    public c(int i16, int i17) {
        this.f368957a = new SoundPool(i16, i17, 0);
    }

    public void a(String str) {
        int iIntValue;
        if (((g) ((s0) n0.c(s0.class))).Fa()) {
            m2.j("AsyncSoundPool", "do not play: system is mute", null);
            return;
        }
        Hashtable hashtable = this.f368958b;
        if (!hashtable.containsKey(str) || (iIntValue = ((Integer) hashtable.get(str)).intValue()) < 0) {
            return;
        }
        Map map = this.f368959c;
        if (((HashMap) map).containsKey(Integer.valueOf(iIntValue))) {
            if (((Boolean) ((HashMap) map).get(Integer.valueOf(iIntValue))).booleanValue()) {
                this.f368957a.play(iIntValue, 1.0f, 1.0f, 0, 0, 1.0f);
            }
        }
    }
}

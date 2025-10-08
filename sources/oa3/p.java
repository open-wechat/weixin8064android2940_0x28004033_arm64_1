package oa3;

import android.text.StaticLayout;
import com.tencent.mm.plugin.music.ui.view.MusicPlayerLyricView;

/* loaded from: classes12.dex */
public class p implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final long f317538d;

    /* renamed from: e, reason: collision with root package name */
    public StaticLayout f317539e;

    /* renamed from: f, reason: collision with root package name */
    public float f317540f = Float.MIN_VALUE;

    public p(MusicPlayerLyricView musicPlayerLyricView, long j16, String str) {
        this.f317538d = j16;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        p pVar = (p) obj;
        if (pVar == null) {
            return -1;
        }
        return (int) (this.f317538d - pVar.f317538d);
    }
}

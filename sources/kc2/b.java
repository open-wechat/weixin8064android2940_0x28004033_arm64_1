package kc2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import us4.n;

/* loaded from: classes12.dex */
public final class b implements ITPPlayerListener.IOnPreparedListener {

    /* renamed from: d */
    public final /* synthetic */ c f288374d;

    /* renamed from: e */
    public final /* synthetic */ String f288375e;

    /* renamed from: f */
    public final /* synthetic */ String f288376f;

    /* renamed from: g */
    public final /* synthetic */ n f288377g;

    public b(c cVar, String str, String str2, n nVar) {
        this.f288374d = cVar;
        this.f288375e = str;
        this.f288376f = str2;
        this.f288377g = nVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public final void onPrepared(ITPPlayer iTPPlayer) {
        this.f288374d.getClass();
        m2.j("Finder.FinderLiveBgmPlayer", "prepareAsync done  " + this.f288375e + ", " + this.f288376f, null);
        this.f288377g.a(Boolean.TRUE);
    }
}

package k72;

import com.tencent.mm.sdk.platformtools.m2;
import qb2.nc;

/* loaded from: classes.dex */
public final class d implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f286753d;

    public d(f fVar) {
        this.f286753d = fVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str = (String) obj;
        m2.j("FinderLiveAnchorMusicSingSongController", "anchor openSongList songName: " + str, null);
        if ((str == null || str.length() == 0) || !nc.f334689e) {
            return;
        }
        this.f286753d.S3(false);
    }
}

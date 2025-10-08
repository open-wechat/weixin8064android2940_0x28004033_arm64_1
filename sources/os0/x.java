package os0;

import com.tencent.maas.model.MJMusicInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes6.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.j0 f322075a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.j0 f322076b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.g0 f322077c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.g0 f322078d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.j0 f322079e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.j0 f322080f;

    /* renamed from: g, reason: collision with root package name */
    public String f322081g;

    public x() {
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0(ph5.p0.f327427d);
        this.f322075a = j0Var;
        androidx.lifecycle.j0 j0Var2 = new androidx.lifecycle.j0();
        this.f322076b = j0Var2;
        this.f322077c = j0Var;
        this.f322078d = j0Var2;
        Boolean bool = Boolean.FALSE;
        this.f322079e = new androidx.lifecycle.j0(bool);
        this.f322080f = new androidx.lifecycle.j0(bool);
        this.f322081g = "";
    }

    public final void a(MJMusicInfo musicInfo) {
        kotlin.jvm.internal.o.g(musicInfo, "musicInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "updateMusicInfo: " + musicInfo.getMusicID() + ", " + musicInfo.getSongName(), null);
        ((rd5.t0) rd5.t0.f344539d).B(new w(this, musicInfo));
    }

    public final void b(List musicInfoList) {
        kotlin.jvm.internal.o.g(musicInfoList, "musicInfoList");
        StringBuilder sb6 = new StringBuilder("updateMusicInfoList: size=");
        sb6.append(musicInfoList.size());
        sb6.append(", first=");
        MJMusicInfo mJMusicInfo = (MJMusicInfo) ph5.n0.Y(musicInfoList, 0);
        sb6.append(mJMusicInfo != null ? mJMusicInfo.getSongName() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", sb6.toString(), null);
        androidx.lifecycle.j0 j0Var = this.f322075a;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : musicInfoList) {
            if (hashSet.add(((MJMusicInfo) obj).getMusicID())) {
                arrayList.add(obj);
            }
        }
        j0Var.postValue(arrayList);
    }
}

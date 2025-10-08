package d74;

import com.tencent.mm.plugin.thumbplayer.view.MMMvVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class k implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMMvVideoLayout f208607a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y64.v f208608b;

    public k(MMMvVideoLayout mMMvVideoLayout, y64.v vVar) {
        this.f208607a = mMMvVideoLayout;
        this.f208608b = vVar;
    }

    @Override // d74.v
    public void a(r64.a aVar, long j16) {
        MMMvVideoLayout mMMvVideoLayout = this.f208607a;
        MMMvVideoLayout.d(mMMvVideoLayout, false, false, 3, null);
        y64.v vVar = this.f208608b;
        r64.a aVar2 = vVar.f432461d;
        long j17 = aVar2 != null ? aVar2.f342879o : 0L;
        long j18 = aVar2 != null ? aVar2.f342880p : 0L;
        String str = mMMvVideoLayout.f164517d;
        StringBuilder sb6 = new StringBuilder("timeMs=");
        sb6.append(j16);
        sb6.append(", originOffset=");
        r64.a aVar3 = vVar.f432461d;
        sb6.append(aVar3 != null ? Long.valueOf(aVar3.f342880p) : null);
        sb6.append(", length=");
        r64.a aVar4 = vVar.f432461d;
        sb6.append(aVar4 != null ? Long.valueOf(aVar4.f342879o) : null);
        sb6.append(", media=");
        sb6.append(aVar != null ? aVar.hashCode() : 0);
        m2.s(str, sb6.toString(), null);
        di5.p onProgressUpdate = mMMvVideoLayout.getOnProgressUpdate();
        if (onProgressUpdate != null) {
            onProgressUpdate.invoke(Long.valueOf(j16 - j18), Long.valueOf(j17));
        }
    }
}

package hh2;

import com.tencent.mm.sdk.platformtools.m2;
import s00.u0;
import sf2.f1;
import wq4.a21;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class c implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f1 f261641a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f261642b;

    public c(f1 f1Var, z zVar) {
        this.f261641a = f1Var;
        this.f261642b = zVar;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        jp1 liveInfo;
        f1 f1Var = this.f261641a;
        jp1 liveInfo2 = f1Var.getFeedObject().getLiveInfo();
        long j17 = liveInfo2 != null ? liveInfo2.getLong(0) : 0L;
        z zVar = this.f261642b;
        if (j17 != j16 || !(obj instanceof a21)) {
            String str = zVar.f261695e;
            StringBuilder sb6 = new StringBuilder("#refreshLiveStatus, local liveId:");
            jp1 liveInfo3 = f1Var.getFeedObject().getLiveInfo();
            sb6.append(liveInfo3 != null ? Long.valueOf(liveInfo3.getLong(0)) : null);
            sb6.append(" resp live id ");
            sb6.append(j16);
            sb6.append(",liveInfoResp:");
            sb6.append(obj);
            sb6.append('!');
            m2.j(str, sb6.toString(), null);
            return;
        }
        String str2 = zVar.f261695e;
        StringBuilder sb7 = new StringBuilder("change liveStatus,cur feed:");
        sb7.append(f1Var.getFeedObject().getNickName());
        sb7.append(" status:");
        jp1 liveInfo4 = f1Var.getFeedObject().getLiveInfo();
        sb7.append(liveInfo4 != null ? Integer.valueOf(liveInfo4.getInteger(2)) : null);
        sb7.append(", liveStatus:");
        sb7.append(i16);
        m2.j(str2, sb7.toString(), null);
        if (i16 <= 0 || (liveInfo = f1Var.getFeedObject().getLiveInfo()) == null) {
            return;
        }
        liveInfo.set(2, Integer.valueOf(i16));
    }
}

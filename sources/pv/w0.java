package pv;

import com.tencent.pigeon.biz.NotifyMsgCallbackApi;

/* loaded from: classes12.dex */
public final class w0 implements xp4.m3 {

    /* renamed from: a */
    public final /* synthetic */ z0 f331017a;

    /* renamed from: b */
    public final /* synthetic */ String f331018b;

    public w0(z0 z0Var, String str) {
        this.f331017a = z0Var;
        this.f331018b = str;
    }

    @Override // xp4.m3
    public final void a(int i16) {
        NotifyMsgCallbackApi notifyMsgCallbackApi;
        if ((i16 == -2 || i16 == 1) && (notifyMsgCallbackApi = this.f331017a.f331040e) != null) {
            notifyMsgCallbackApi.onContactAdded(this.f331018b, v0.f331012d);
        }
    }
}

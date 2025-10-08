package com.tencent.mm.ui.chatting;

import android.os.Looper;

/* loaded from: classes7.dex */
public class n9 implements d30.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d02.b f189781d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f189782e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q9 f189783f;

    public n9(q9 q9Var, d02.b bVar, Object obj) {
        this.f189783f = q9Var;
        this.f189781d = bVar;
        this.f189782e = obj;
    }

    @Override // d30.a0
    public void f(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, String str2, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavMsgHandle", "oreh downloadImreportHandler.removeMessagesreportHandler.removeMessagesgAndFav taskEnd image succed: %s, msgID:%d, errType: %s, errCode:%s", Boolean.valueOf(i18 == 0 && i19 == 0), Long.valueOf(this.f189781d.f207338d.getMsgId()), Integer.valueOf(i18), Integer.valueOf(i19));
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new m9(this));
    }

    @Override // d30.a0
    public void p(long j16, long j17, String str, int i16, int i17, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavMsgHandle", "oreh downloadImgAndFav download image taskcancel: msgID:%d", Long.valueOf(this.f189781d.f207338d.getMsgId()));
    }

    @Override // d30.a0
    public void q(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, com.tencent.mm.modelbase.n1 n1Var) {
    }
}

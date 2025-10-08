package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.i8;

/* loaded from: classes3.dex */
public class e1 implements com.tencent.mm.pluginsdk.model.app.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i8 f189889a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u1 f189890b;

    public e1(u1 u1Var, i8 i8Var) {
        this.f189890b = u1Var;
        this.f189889a = i8Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.s0
    public void S(long j16, long j17, com.tencent.mm.modelbase.n1 n1Var) {
        if (j16 == j17) {
            i8 i8Var = this.f189889a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[onSceneProgressEnd] MsgId:%s", Long.valueOf(i8Var.getMsgId()));
            u1 u1Var = this.f189890b;
            u1Var.f190024p--;
            if (!com.tencent.mm.ui.chatting.gallery.n0.j(u1Var.f190017f, i8Var, false)) {
                u1Var.f190026r = true;
            }
            if (u1Var.e()) {
                boolean z16 = u1Var.f190026r;
                q3 q3Var = u1Var.f190025q;
                if (z16) {
                    q3Var.post(new d1(this));
                } else {
                    q3Var.post(new c1(this));
                }
            }
        }
    }
}

package com.tencent.mm.plugin.game.chatroom.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import rd5.t0;

/* loaded from: classes13.dex */
public class e implements du2.i {

    /* renamed from: a */
    public final /* synthetic */ GameImagePreviewUI f130437a;

    public e(GameImagePreviewUI gameImagePreviewUI) {
        this.f130437a = gameImagePreviewUI;
    }

    @Override // du2.i
    public void a(int i16, String str) {
        m2.j("MicroMsg.GameImagePreviewUI", "percent:%d", Integer.valueOf(i16));
    }

    @Override // du2.i
    public void b(boolean z16, int i16, String str, final String str2) {
        m2.j("MicroMsg.GameImagePreviewUI", "success:%b, errCode:%d, filePath:%s", Boolean.valueOf(z16), Integer.valueOf(i16), str2);
        this.f130437a.f130423n = false;
        if (z16 && w6.k(str2)) {
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.game.chatroom.ui.e$$a
                @Override // java.lang.Runnable
                public final void run() {
                    e eVar = this.f130438d;
                    eVar.getClass();
                    int i17 = GameImagePreviewUI.f130416r;
                    eVar.f130437a.L6(str2, false);
                }
            });
        } else {
            ((t0) t0.f344539d).B(new f(this));
        }
    }
}

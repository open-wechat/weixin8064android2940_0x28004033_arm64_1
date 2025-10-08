package fq;

import gq.x0;

/* loaded from: classes10.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f232682d;

    public a(x0 x0Var) {
        this.f232682d = x0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r4 = this;
            gq.x0 r0 = r4.f232682d
            r0.getClass()
            java.lang.String r1 = "MicroMsg.SimilarEmoji"
            java.lang.String r2 = "loadGif"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            dq.u0 r1 = r0.f255256e
            dq.g r1 = (dq.g) r1
            if (r1 == 0) goto L3f
            com.tencent.mm.emoji.view.EmojiStatusView r0 = r0.f255288g
            com.tencent.mm.api.IEmojiInfo r2 = r0.getEmojiInfo()
            com.tencent.mm.api.IEmojiInfo r1 = r1.f215331b
            if (r2 == 0) goto L2f
            java.lang.String r2 = r2.getMd5()
            if (r2 == 0) goto L2f
            java.lang.String r3 = r1.getMd5()
            boolean r2 = r2.equals(r3)
            r3 = 1
            if (r2 != r3) goto L2f
            goto L30
        L2f:
            r3 = 0
        L30:
            if (r3 == 0) goto L3c
            boolean r1 = r0.r()
            if (r1 != 0) goto L3f
            r0.resume()
            goto L3f
        L3c:
            r0.setEmojiInfo(r1)
        L3f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fq.a.run():void");
    }
}

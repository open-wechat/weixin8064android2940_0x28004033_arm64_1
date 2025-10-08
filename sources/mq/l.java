package mq;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.view.AbsEmojiView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import yp.p;

/* loaded from: classes10.dex */
public class l implements a, p {

    /* renamed from: a, reason: collision with root package name */
    public final AbsEmojiView f306174a;

    /* renamed from: b, reason: collision with root package name */
    public final String f306175b;

    /* renamed from: c, reason: collision with root package name */
    public IEmojiInfo f306176c;

    public l(AbsEmojiView view) {
        o.g(view, "view");
        this.f306174a = view;
        this.f306175b = "MicroMsg.EmojiViewDelegate";
    }

    @Override // yp.p
    public void a(boolean z16) {
        AbsEmojiView absEmojiView = this.f306174a;
        absEmojiView.getClass();
        absEmojiView.setStatusNotify(z16 ? 1 : -1);
    }

    @Override // mq.a
    public void destroy() {
        StringBuilder sb6 = new StringBuilder("destroy: ");
        sb6.append(this);
        sb6.append(' ');
        AbsEmojiView absEmojiView = this.f306174a;
        sb6.append(absEmojiView);
        m2.j(this.f306175b, sb6.toString(), null);
        up.h.f374649a.b(absEmojiView);
        absEmojiView.setStatusListener(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r1 != 49) goto L13;
     */
    @Override // mq.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void reload() {
        /*
            r6 = this;
            com.tencent.mm.api.IEmojiInfo r0 = r6.f306176c
            com.tencent.mm.storage.emotion.EmojiInfo r0 = (com.tencent.mm.storage.emotion.EmojiInfo) r0
            java.lang.String r1 = r6.f306175b
            r2 = 0
            com.tencent.mm.emoji.view.AbsEmojiView r3 = r6.f306174a
            if (r0 == 0) goto L5c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "reload: "
            r4.<init>(r5)
            java.lang.String r5 = r0.getMd5()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r2)
            boolean r1 = r3.getGameUseCover()
            r4 = 1
            if (r1 == 0) goto L48
            int r1 = r0.field_catalog
            r5 = 18
            if (r1 == r5) goto L37
            ht4.e0 r5 = com.tencent.mm.storage.emotion.EmojiInfo.f183366z2
            r5 = 50
            if (r1 == r5) goto L37
            r5 = 49
            if (r1 != r5) goto L48
        L37:
            r3.setStatusNotify(r4)
            android.content.Context r1 = r3.getContext()
            r2 = 300(0x12c, float:4.2E-43)
            android.graphics.Bitmap r0 = r0.g0(r1, r2)
            r3.setImageBitmap(r0)
            goto L66
        L48:
            r1 = 0
            r3.setStatusNotify(r1)
            up.h r5 = up.h.f374649a
            java.lang.String r5 = "emojiView"
            kotlin.jvm.internal.o.g(r3, r5)
            yp.o r5 = new yp.o
            r5.<init>(r0, r3, r6)
            yp.r.g(r5, r1, r4, r2)
            goto L66
        L5c:
            java.lang.String r0 = "reload: emojiInfo is null"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            up.h r0 = up.h.f374649a
            r0.b(r3)
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mq.l.reload():void");
    }
}

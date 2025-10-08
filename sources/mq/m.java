package mq;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.view.AbsEmojiView;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class m extends l {

    /* renamed from: d */
    public final AbsEmojiView f306177d;

    /* renamed from: e */
    public final String f306178e;

    /* renamed from: f */
    public final p f306179f;

    /* renamed from: g */
    public long f306180g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AbsEmojiView emojiView, p downloadListener) {
        super(emojiView);
        o.g(emojiView, "emojiView");
        o.g(downloadListener, "downloadListener");
        this.f306177d = emojiView;
        this.f306178e = "MicroMsg.FinderEmojiViewDelegate";
        this.f306179f = downloadListener;
    }

    @Override // mq.l, yp.p
    public void a(boolean z16) {
        super.a(z16);
        if (this.f306180g != 0) {
            this.f306179f.invoke(Boolean.valueOf(z16), Long.valueOf(System.currentTimeMillis() - this.f306180g));
            this.f306180g = 0L;
        }
        this.f306177d.requestLayout();
    }

    @Override // mq.l, mq.a
    public void destroy() {
        StringBuilder sb6 = new StringBuilder("destroy: md5=");
        IEmojiInfo iEmojiInfo = this.f306176c;
        sb6.append(iEmojiInfo != null ? iEmojiInfo.getMd5() : null);
        sb6.append(' ');
        sb6.append(this);
        sb6.append(' ');
        AbsEmojiView absEmojiView = this.f306174a;
        sb6.append(absEmojiView);
        m2.j(this.f306178e, sb6.toString(), null);
        up.h.f374649a.b(absEmojiView);
    }

    @Override // mq.l, mq.a
    public void reload() {
        IEmojiInfo iEmojiInfo = this.f306176c;
        if (iEmojiInfo != null) {
            boolean z16 = false;
            if (iEmojiInfo != null && !iEmojiInfo.H0()) {
                z16 = true;
            }
            if (z16) {
                this.f306180g = System.currentTimeMillis();
            }
        }
        super.reload();
    }
}

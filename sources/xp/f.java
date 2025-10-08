package xp;

import com.tencent.mm.storage.emotion.EmojiInfo;
import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes10.dex */
public final class f extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ di5.l f425757d;

    /* renamed from: e */
    public final /* synthetic */ h f425758e;

    /* renamed from: f */
    public final /* synthetic */ EmojiInfo f425759f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(di5.l lVar, h hVar, EmojiInfo emojiInfo) {
        super(2);
        this.f425757d = lVar;
        this.f425758e = hVar;
        this.f425759f = emojiInfo;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        j jVar = (j) obj2;
        di5.l lVar = this.f425757d;
        if (zBooleanValue && jVar != null) {
            this.f425758e.a(this.f425759f, lVar);
        } else if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        return f0.f319900a;
    }
}

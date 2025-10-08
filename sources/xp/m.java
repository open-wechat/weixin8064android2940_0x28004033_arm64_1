package xp;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes10.dex */
public final class m extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiInfo f425774d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f425775e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(EmojiInfo emojiInfo, di5.l lVar) {
        super(2);
        this.f425774d = emojiInfo;
        this.f425775e = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        j jVar = (j) obj2;
        di5.l lVar = this.f425775e;
        if (!zBooleanValue || jVar == null) {
            m2.j("MicroMsg.EmojiLoader.FetcherFactory", "fetch: get config fail " + this.f425774d.getMd5(), null);
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
        } else {
            StringBuilder sb6 = new StringBuilder();
            int i16 = jVar.f425767e;
            sb6.append(i16);
            sb6.append(' ');
            sb6.append(jVar.f425763a.getMd5());
            m2.j("MicroMsg.EmojiLoader.FetcherFactory", sb6.toString(), null);
            (i16 == 3 ? new b() : new d()).a(jVar, lVar);
        }
        return f0.f319900a;
    }
}

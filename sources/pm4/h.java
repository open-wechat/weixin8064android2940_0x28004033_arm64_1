package pm4;

import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.SnsCommentFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class h extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f328928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f328929e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EmojiInfo f328930f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f328931g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i16, b bVar, EmojiInfo emojiInfo, g gVar, Continuation continuation) {
        super(2, continuation);
        this.f328928d = i16;
        this.f328929e = bVar;
        this.f328930f = emojiInfo;
        this.f328931g = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f328928d, this.f328929e, this.f328930f, this.f328931g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (this.f328928d == 0) {
            EmojiInfo emojiInfo = this.f328930f;
            o.f(emojiInfo, "$emojiInfo");
            SnsCommentFooter snsCommentFooter = (SnsCommentFooter) this.f328929e;
            snsCommentFooter.getClass();
            SnsMethodCalculate.markStartTimeMs("onReceiveImeEmoji", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            m2.j("MicroMsg.SnsCommentFooter", "onReceiveImeEmoji -> %s", emojiInfo);
            snsCommentFooter.y(emojiInfo);
            SnsMethodCalculate.markEndTimeMs("onReceiveImeEmoji", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            g.b(this.f328931g, 0L, null, null, 6, null);
        } else {
            g.b(this.f328931g, 3L, null, null, 6, null);
        }
        return f0.f319900a;
    }
}

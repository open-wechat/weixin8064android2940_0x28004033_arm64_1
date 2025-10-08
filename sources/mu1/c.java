package mu1;

import com.tencent.mm.plugin.emoji.ui.v3.model.EmojiDesignerPackForFinderPageSource;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f306991d;

    /* renamed from: e */
    public final /* synthetic */ EmojiDesignerPackForFinderPageSource f306992e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(EmojiDesignerPackForFinderPageSource emojiDesignerPackForFinderPageSource, Continuation continuation) {
        super(2, continuation);
        this.f306992e = emojiDesignerPackForFinderPageSource;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f306992e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f306991d;
        EmojiDesignerPackForFinderPageSource emojiDesignerPackForFinderPageSource = this.f306992e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.wechat.aff.emoticon.i iVar = emojiDesignerPackForFinderPageSource.f92983d;
            this.f306991d = 1;
            obj = iVar.a(false, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((com.tencent.wechat.aff.emoticon.g) obj) == com.tencent.wechat.aff.emoticon.g.f202706d) {
            emojiDesignerPackForFinderPageSource.f92987h = !emojiDesignerPackForFinderPageSource.f92983d.b();
            emojiDesignerPackForFinderPageSource.f92984e.invoke(emojiDesignerPackForFinderPageSource.f92983d.f202713d, Boolean.FALSE);
        }
        if (emojiDesignerPackForFinderPageSource.f92988i) {
            emojiDesignerPackForFinderPageSource.f92988i = false;
            emojiDesignerPackForFinderPageSource.a();
        }
        emojiDesignerPackForFinderPageSource.f92986g = false;
        return oh5.f0.f319900a;
    }
}

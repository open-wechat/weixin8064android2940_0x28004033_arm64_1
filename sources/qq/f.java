package qq;

import ah0.v;
import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.decode.MMGIFJNIFactory;
import com.tencent.mm.feature.emoji.api.t6;
import com.tencent.mm.feature.emoji.f4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.storage.emotion.EmojiInfo;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f338858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f338859e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(IEmojiInfo iEmojiInfo, j jVar, Continuation continuation) {
        super(2, continuation);
        this.f338858d = iEmojiInfo;
        this.f338859e = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f338858d, this.f338859e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        j jVar = this.f338859e;
        IEmojiInfo iEmojiInfo = this.f338858d;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            t6 t6Var = (t6) n0.c(t6.class);
            String md52 = iEmojiInfo.getMd5();
            o.f(md52, "getMd5(...)");
            String strMa = ((f4) t6Var).ma(md52);
            Bitmap bitmapDecodeThumb = MMGIFJNIFactory.INSTANCE.decodeThumb((EmojiInfo) iEmojiInfo);
            if (bitmapDecodeThumb != null) {
                x.z0(bitmapDecodeThumb, 100, Bitmap.CompressFormat.PNG, strMa, false);
            }
            m2.j("EmoticonThumbImageMgr", "thumb local gen success. md5: " + ((EmojiInfo) iEmojiInfo).getMd5(), null);
            jVar.getClass();
            v.V(new e(jVar, strMa));
        } catch (Exception e16) {
            m2.n("EmoticonThumbImageMgr", e16, "failed to generate thumb image for md5: " + iEmojiInfo.getMd5(), new Object[0]);
            jVar.b();
        }
        return f0.f319900a;
    }
}

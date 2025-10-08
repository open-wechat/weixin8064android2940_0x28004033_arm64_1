package py3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f331861d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f331862e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f331863f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f331864g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ImageView f331865h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, int i16, int i17, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f331862e = str;
        this.f331863f = i16;
        this.f331864g = i17;
        this.f331865h = imageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader$loadImage$1$1");
        b bVar = new b(this.f331862e, this.f331863f, this.f331864g, this.f331865h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader$loadImage$1$1");
        return bVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader$loadImage$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader$loadImage$1$1");
        Object objInvokeSuspend = ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader$loadImage$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader$loadImage$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader$loadImage$1$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f331861d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f331862e;
            int i17 = this.f331863f;
            int i18 = this.f331864g;
            Bitmap bitmapH = x.H(str, i17, i18);
            StringBuilder sb6 = new StringBuilder("targetViewWidth: ");
            sb6.append(i17);
            sb6.append(" targetViewHeight: ");
            sb6.append(i18);
            sb6.append(",bitmapWidth: ");
            sb6.append(bitmapH != null ? new Integer(bitmapH.getWidth()) : null);
            sb6.append(" bitmapHeight: ");
            sb6.append(bitmapH != null ? new Integer(bitmapH.getHeight()) : null);
            m2.j("MicroMsg.SnsCmtFooterImageLoader", sb6.toString(), null);
            if (bitmapH != null) {
                o0 o0Var = p1.f293214a;
                f3 f3Var = b0.f293133a;
                a aVar2 = new a(this.f331865h, bitmapH, null);
                this.f331861d = 1;
                if (kotlinx.coroutines.l.g(f3Var, aVar2, this) == aVar) {
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader$loadImage$1$1");
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader$loadImage$1$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader$loadImage$1$1");
        return f0Var;
    }
}

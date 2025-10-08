package i53;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import com.tencent.mm.plugin.media.view.download.MediaDownloadText;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes3.dex */
public final class c extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ MediaDownloadText f267128d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(MediaDownloadText mediaDownloadText, Continuation continuation) {
        super(2, continuation);
        this.f267128d = mediaDownloadText;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f267128d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = MediaDownloadText.f139805r;
        MediaDownloadText mediaDownloadText = this.f267128d;
        mediaDownloadText.getClass();
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(1000L);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setInterpolator(new AccelerateInterpolator(10.0f));
        alphaAnimation.setAnimationListener(new b(mediaDownloadText));
        mediaDownloadText.startAnimation(alphaAnimation);
        return f0.f319900a;
    }
}

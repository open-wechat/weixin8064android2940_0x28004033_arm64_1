package hv3;

import com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes7.dex */
public final class g extends l implements p {

    /* renamed from: d */
    public int f265344d;

    /* renamed from: e */
    public final /* synthetic */ SeekBarView f265345e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(SeekBarView seekBarView, Continuation continuation) {
        super(2, continuation);
        this.f265345e = seekBarView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$onAttachedToWindow$1");
        g gVar = new g(this.f265345e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$onAttachedToWindow$1");
        return gVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$onAttachedToWindow$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$onAttachedToWindow$1");
        Object objInvokeSuspend = ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$onAttachedToWindow$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$onAttachedToWindow$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$onAttachedToWindow$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f265344d;
        if (i16 != 0 && i16 != 1) {
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$onAttachedToWindow$1");
            throw illegalStateException;
        }
        ResultKt.throwOnFailure(obj);
        do {
            SeekBarView seekBarView = this.f265345e;
            seekBarView.getClass();
            SnsMethodCalculate.markStartTimeMs("isRefreshing", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            boolean z16 = seekBarView.isRefreshing;
            SnsMethodCalculate.markEndTimeMs("isRefreshing", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            if (z16) {
                SnsMethodCalculate.markStartTimeMs("access$getProgressProvider$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
                di5.a aVar2 = seekBarView.f153540m;
                SnsMethodCalculate.markEndTimeMs("access$getProgressProvider$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
                if (aVar2 != null) {
                    seekBarView.setProgress(((Number) aVar2.invoke()).floatValue());
                }
            }
            this.f265344d = 1;
        } while (j1.b(1000L, this) != aVar);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$onAttachedToWindow$1");
        return aVar;
    }
}

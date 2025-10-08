package qv;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.pigeon.biz_base.BizMinimizeInfo;
import com.tencent.pigeon.biz_base.BizRect;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import s83.i;
import vh5.l;
import wq4.eg4;

/* loaded from: classes12.dex */
public final class c extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ eg4 f340423d;

    /* renamed from: e */
    public final /* synthetic */ BizMinimizeInfo f340424e;

    /* renamed from: f */
    public final /* synthetic */ e f340425f;

    /* renamed from: g */
    public final /* synthetic */ byte[] f340426g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(eg4 eg4Var, BizMinimizeInfo bizMinimizeInfo, e eVar, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.f340423d = eg4Var;
        this.f340424e = bizMinimizeInfo;
        this.f340425f = eVar;
        this.f340426g = bArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f340423d, this.f340424e, this.f340425f, this.f340426g, continuation);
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
        Bitmap bitmapC;
        s83.c cVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ok1.a aVar2 = ok1.b.f320338a;
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        BizMinimizeInfo bizMinimizeInfo = this.f340424e;
        Long itemShowType = bizMinimizeInfo.getItemShowType();
        int iLongValue = itemShowType != null ? (int) itemShowType.longValue() : 0;
        String userName = bizMinimizeInfo.getUserName();
        if (userName == null) {
            userName = "";
        }
        String title = bizMinimizeInfo.getTitle();
        String strA = aVar2.a(context, iLongValue, userName, title != null ? title : "");
        eg4 eg4Var = this.f340423d;
        eg4Var.set(1, strA);
        Bitmap bitmapC2 = null;
        try {
            bitmapC = x.C(bizMinimizeInfo.getAnimatedImage());
        } catch (Exception e16) {
            m2.n("MicroMsg.BizMultiTaskHelper", e16, "onMinimizeArticle", new Object[0]);
            bitmapC = null;
        }
        try {
            bitmapC2 = x.C(bizMinimizeInfo.getCoverImage());
        } catch (Exception e17) {
            m2.n("MicroMsg.BizMultiTaskHelper", e17, "onMinimizeArticle", new Object[0]);
        }
        BizRect animatedImageRect = bizMinimizeInfo.getAnimatedImageRect();
        e eVar = this.f340425f;
        if (animatedImageRect != null && bitmapC != null && (cVar = eVar.f13431d) != null) {
            BizRect animatedImageRect2 = bizMinimizeInfo.getAnimatedImageRect();
            o.d(animatedImageRect2);
            Double left = animatedImageRect2.getLeft();
            int iDoubleValue = left != null ? (int) left.doubleValue() : 0;
            BizRect animatedImageRect3 = bizMinimizeInfo.getAnimatedImageRect();
            o.d(animatedImageRect3);
            Double top = animatedImageRect3.getTop();
            int iDoubleValue2 = top != null ? (int) top.doubleValue() : 0;
            BizRect animatedImageRect4 = bizMinimizeInfo.getAnimatedImageRect();
            o.d(animatedImageRect4);
            Double right = animatedImageRect4.getRight();
            int iDoubleValue3 = right != null ? (int) right.doubleValue() : 0;
            BizRect animatedImageRect5 = bizMinimizeInfo.getAnimatedImageRect();
            o.d(animatedImageRect5);
            Double bottom = animatedImageRect5.getBottom();
            ((i) cVar).s(new Rect(iDoubleValue, iDoubleValue2, iDoubleValue3, bottom != null ? (int) bottom.doubleValue() : 0), bitmapC);
        }
        eVar.f13437j = new b(eVar, bitmapC2);
        MultiTaskInfo multiTaskInfo = eVar.f13397a;
        if (multiTaskInfo != null) {
            multiTaskInfo.field_data = this.f340426g;
        }
        if (multiTaskInfo != null) {
            multiTaskInfo.field_showData = eg4Var;
        }
        eVar.V(true, 9, b93.c.f13401e);
        return f0.f319900a;
    }
}

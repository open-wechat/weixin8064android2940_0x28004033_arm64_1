package ki2;

import android.content.Context;
import android.content.res.Resources;
import android.text.style.ImageSpan;
import android.widget.TextView;
import di5.p;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import oh5.n;
import vh5.l;

/* loaded from: classes3.dex */
public final class g extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f289917d;

    /* renamed from: e, reason: collision with root package name */
    public int f289918e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f289919f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f289920g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f289921h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f289922i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(TextView textView, LinkedList linkedList, String str, int i16, Continuation continuation) {
        super(2, continuation);
        this.f289919f = textView;
        this.f289920g = linkedList;
        this.f289921h = str;
        this.f289922i = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f289919f, this.f289920g, this.f289921h, this.f289922i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [ki2.h] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.tencent.mm.pluginsdk.ui.span.d0] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View, android.widget.TextView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r5v3 */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        TextView textView;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f289918e;
        ?? F = this.f289921h;
        ?? r56 = this.f289919f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedList linkedList = this.f289920g;
            if (!(linkedList == null || linkedList.isEmpty())) {
                h hVar = h.f289923a;
                Context context = r56.getContext();
                o.f(context, "getContext(...)");
                this.f289917d = r56;
                this.f289918e = 1;
                obj = hVar.c(context, linkedList, this.f289922i, this);
                if (obj == aVar) {
                    return aVar;
                }
                textView = r56;
            }
            r56.setText(F);
            return f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        textView = (TextView) this.f289917d;
        ResultKt.throwOnFailure(obj);
        LinkedList linkedList2 = (LinkedList) obj;
        if (!linkedList2.isEmpty()) {
            h hVar2 = h.f289923a;
            linkedList2.addFirst((ImageSpan) ((n) h.f289925c).getValue());
        }
        ?? r16 = h.f289923a;
        Context context2 = r56.getContext();
        o.f(context2, "getContext(...)");
        F = r16.f(context2, F, linkedList2, false);
        r56 = textView;
        r56.setText(F);
        return f0.f319900a;
    }
}

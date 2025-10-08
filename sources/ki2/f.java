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
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f289912d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f289913e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f289914f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f289915g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f289916h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(TextView textView, String str, LinkedList linkedList, int i16, Continuation continuation) {
        super(2, continuation);
        this.f289913e = textView;
        this.f289914f = str;
        this.f289915g = linkedList;
        this.f289916h = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f289913e, this.f289914f, this.f289915g, this.f289916h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f289912d;
        String str = this.f289914f;
        TextView textView = this.f289913e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            textView.setText(str);
            LinkedList linkedList = this.f289915g;
            if (!linkedList.isEmpty()) {
                h hVar = h.f289923a;
                Context context = textView.getContext();
                o.f(context, "getContext(...)");
                this.f289912d = 1;
                obj = hVar.c(context, linkedList, this.f289916h, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LinkedList linkedList2 = (LinkedList) obj;
        if (!linkedList2.isEmpty()) {
            h hVar2 = h.f289923a;
            linkedList2.addLast((ImageSpan) ((n) h.f289925c).getValue());
        }
        h hVar3 = h.f289923a;
        Context context2 = textView.getContext();
        o.f(context2, "getContext(...)");
        textView.setText(hVar3.f(context2, str, linkedList2, true));
        return f0.f319900a;
    }
}

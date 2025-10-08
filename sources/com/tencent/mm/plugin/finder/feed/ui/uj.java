package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class uj extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f104795d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderTeenModeLimitUI f104796e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj(FinderTeenModeLimitUI finderTeenModeLimitUI, Continuation continuation) {
        super(2, continuation);
        this.f104796e = finderTeenModeLimitUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new uj(this.f104796e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((uj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f104795d;
        FinderTeenModeLimitUI finderTeenModeLimitUI = this.f104796e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f104795d = 1;
            int i17 = FinderTeenModeLimitUI.f103811t;
            finderTeenModeLimitUI.getClass();
            obj = kotlinx.coroutines.l.g(kotlinx.coroutines.p1.f293216c, new qj(null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) obj;
        View view = finderTeenModeLimitUI.f103812q;
        if (view == null) {
            kotlin.jvm.internal.o.o("guardianView");
            throw null;
        }
        TextView textView = (TextView) view.findViewById(R.id.f43634oq3);
        textView.setText(textView.getResources().getString(R.string.f7l));
        view.setOnClickListener(new tj(finderTeenModeLimitUI, view));
        int i18 = d3Var != null ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderTeenModeLimitUI$initGuardianView$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderTeenModeLimitUI$initGuardianView$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return oh5.f0.f319900a;
    }
}

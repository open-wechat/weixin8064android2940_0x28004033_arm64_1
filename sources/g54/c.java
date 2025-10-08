package g54;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import b64.f;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.convert.topic.error.TopicErrorLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import d64.j;
import di5.p;
import e64.g2;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.c0;
import vh5.l;

/* loaded from: classes7.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopicErrorLayout f236157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f236158e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(TopicErrorLayout topicErrorLayout, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f236157d = topicErrorLayout;
        this.f236158e = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f236157d, this.f236158e, continuation);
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
        TopicErrorLayout topicErrorLayout;
        ArrayList arrayList;
        int i16;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        while (true) {
            topicErrorLayout = this.f236157d;
            int childCount = topicErrorLayout.getChildCount();
            arrayList = this.f236158e;
            i16 = 0;
            if (childCount <= arrayList.size()) {
                break;
            }
            topicErrorLayout.removeViewAt(0);
        }
        while (topicErrorLayout.getChildCount() < arrayList.size()) {
            View viewInflate = ad.b(topicErrorLayout.getContext()).inflate(R.layout.dx5, (ViewGroup) topicErrorLayout, false);
            o.d(viewInflate);
            topicErrorLayout.addView(viewInflate, -1, -2);
        }
        for (Object obj2 : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            f fVar = (f) obj2;
            View childAt = topicErrorLayout.getChildAt(i16);
            childAt.setTag(fVar);
            TextView textView = (TextView) childAt.findViewById(R.id.rex);
            int i18 = fVar.field_state;
            if (i18 == 5) {
                textView.setText(is4.a.r(topicErrorLayout.getContext(), R.string.jx_));
            } else if (i18 == 6) {
                g2 g2VarB = j.f208434a.b(fVar.field_CreateTime);
                textView.setText(g2VarB != null ? g2VarB.f219114p : null);
            }
            m2.j("MicroMsg.TopicErrorLayout", "update: index=" + i16 + ", createTime=" + fVar.field_CreateTime + ", state=" + fVar.field_state + ", text=" + ((Object) textView.getText()), null);
            childAt.setOnClickListener(new b(topicErrorLayout));
            i16 = i17;
        }
        return f0.f319900a;
    }
}

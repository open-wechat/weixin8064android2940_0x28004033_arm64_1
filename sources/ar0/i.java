package ar0;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.wu0;

/* loaded from: classes6.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wu0 f8752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaterialImportPreviewFragment f8753e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(wu0 wu0Var, MaterialImportPreviewFragment materialImportPreviewFragment, Continuation continuation) {
        super(2, continuation);
        this.f8752d = wu0Var;
        this.f8753e = materialImportPreviewFragment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f8752d, this.f8753e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("handleOnAIGCTaskCreate ");
        wu0 wu0Var = this.f8752d;
        sb6.append(wu0Var.getString(1));
        sb6.append(' ');
        sb6.append(wu0Var.getInteger(5));
        sb6.append(' ');
        sb6.append(wu0Var.getInteger(6));
        m2.j("MaterialImportPreviewFragment", sb6.toString(), null);
        boolean z16 = wu0Var.getInteger(5) > 0;
        String string = wu0Var.getString(1);
        if (string == null) {
            string = "";
        }
        MaterialImportPreviewFragment materialImportPreviewFragment = this.f8753e;
        materialImportPreviewFragment.f65567q = string;
        View view = (View) materialImportPreviewFragment.f65560g.getValue();
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/fragment/MaterialImportPreviewFragment$handleOnAIGCTaskCreate$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/fragment/MaterialImportPreviewFragment$handleOnAIGCTaskCreate$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        String string2 = a3.f181960a.getResources().getString(R.string.f48907o83);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        MaterialImportPreviewFragment.P(materialImportPreviewFragment, string2, MaterialImportPreviewFragment.N(materialImportPreviewFragment, wu0Var.getInteger(6) * 60, R.string.o8a, R.string.o8_), z16);
        if (z16) {
            kotlinx.coroutines.l.d(materialImportPreviewFragment.f65557d, null, null, new h(materialImportPreviewFragment, wu0Var, z16, null), 3, null);
        }
        return f0.f319900a;
    }
}

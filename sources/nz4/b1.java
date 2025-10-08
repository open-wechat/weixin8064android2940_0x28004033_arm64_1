package nz4;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import nt0.p7;

/* loaded from: classes3.dex */
public final class b1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p7 f315635d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1 f315636e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f315637f;

    public b1(p7 p7Var, j1 j1Var, Bundle bundle) {
        this.f315635d = p7Var;
        this.f315636e = j1Var;
        this.f315637f = bundle;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/uic/file/FilePageLogicUIC$initJumpChat$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((ho1.f0) this.f315635d).aa(this.f315636e.getContext(), this.f315637f);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/uic/file/FilePageLogicUIC$initJumpChat$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

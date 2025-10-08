package lp3;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import kotlin.Result;

/* loaded from: classes.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f299089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o3 f299090e;

    public e(kotlinx.coroutines.q qVar, o3 o3Var) {
        this.f299089d = qVar;
        this.f299090e = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/model/ApplyForPhoneNumberUtil$showDialog$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlinx.coroutines.q qVar = this.f299089d;
        if (!((kotlinx.coroutines.r) qVar).n()) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        }
        this.f299090e.z();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/model/ApplyForPhoneNumberUtil$showDialog$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

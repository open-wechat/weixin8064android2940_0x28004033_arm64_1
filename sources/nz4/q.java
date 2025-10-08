package nz4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f315736d;

    public q(v vVar) {
        this.f315736d = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/uic/file/FileDownLoadBasicUIC$setupDefaultOpenButton$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v.I3(this.f315736d);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/uic/file/FileDownLoadBasicUIC$setupDefaultOpenButton$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

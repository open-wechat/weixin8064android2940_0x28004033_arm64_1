package ss1;

import android.view.View;
import androidx.appcompat.app.i0;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f358599d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ts1.q f358600e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f358601f;

    public f(k kVar, i0 i0Var, ts1.q qVar, String str) {
        this.f358599d = i0Var;
        this.f358600e = qVar;
        this.f358601f = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/DownloadAppAlertDelegateImpl$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f358599d.dismiss();
        ts1.q qVar = this.f358600e;
        if (qVar != null) {
            qVar.a();
        }
        vs1.a.b(15, 1502, 1, 23, this.f358601f, "", "");
        ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/DownloadAppAlertDelegateImpl$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

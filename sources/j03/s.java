package j03;

import android.content.Context;
import android.os.Build;
import android.view.View;
import bv4.n0;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f275367d;

    public s(p pVar) {
        this.f275367d = pVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = this.f275367d;
        if (!s3.h.e(pVar.f275343f, pVar.f275341d) || (Build.VERSION.SDK_INT >= 34 && pVar.getContext().getApplicationInfo().targetSdkVersion >= 34)) {
            h70.j jVar = (h70.j) n0.c(h70.j.class);
            Context context = pVar.getContext();
            ((g70.f) jVar).getClass();
            pp4.u.g(context);
        } else {
            pVar.f275346i = pVar.d();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package j03;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f275368d;

    public t(p pVar) {
        this.f275368d = pVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = this.f275368d;
        pVar.a(pVar.B);
        ie0.a.h(this, "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package j03;

import android.content.Context;
import android.view.View;
import bv4.n0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f275369d;

    public u(p pVar) {
        this.f275369d = pVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Context context = this.f275369d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        ie0.a.h(this, "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

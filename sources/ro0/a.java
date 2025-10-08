package ro0;

import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f347607d;

    /* renamed from: e */
    public final /* synthetic */ b f347608e;

    public a(c cVar, b bVar) {
        this.f347607d = cVar;
        this.f347608e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/adapter/BaseDataCallbackAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int adapterPosition = this.f347607d.getAdapterPosition();
        if (adapterPosition != -1) {
            b bVar = this.f347608e;
            Object obj = bVar.f347609d.get(adapterPosition);
            bVar.getClass();
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j16 = bVar.f347611f;
            if (j16 <= 0 || jUptimeMillis - bVar.f347612g >= j16) {
                bVar.f347612g = jUptimeMillis;
                bVar.f347610e.invoke(Integer.valueOf(adapterPosition), obj);
            }
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/adapter/BaseDataCallbackAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

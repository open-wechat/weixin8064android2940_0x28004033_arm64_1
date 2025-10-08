package bd2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f14462d;

    public b(q qVar) {
        this.f14462d = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/sidebar/FinderLiveSideBar$FinderLiveSideBarConfig$buildBody$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = this.f14462d;
        m2.j(qVar.f14488b, "click close btn", null);
        Context contextB = qVar.b();
        z zVar = z.f207384a;
        if (!(contextB instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((v) zVar.a((AppCompatActivity) contextB).a(v.class)).f14525i.f14517h = 1;
        q.e(this.f14462d, 0L, null, 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/sidebar/FinderLiveSideBar$FinderLiveSideBarConfig$buildBody$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

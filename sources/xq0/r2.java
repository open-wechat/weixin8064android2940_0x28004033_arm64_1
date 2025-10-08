package xq0;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class r2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v2 f426676d;

    public r2(v2 v2Var) {
        this.f426676d = v2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/OpenAlbumPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v2 v2Var = this.f426676d;
        Intent intent = v2Var.f426772h;
        if (intent != null) {
            ((ShootComposingPluginLayout) v2Var.f426771g).K0(intent);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/OpenAlbumPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

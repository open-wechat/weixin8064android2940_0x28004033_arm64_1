package rv2;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class w1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f350003d;

    public w1(a2 a2Var) {
        this.f350003d = a2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/GamePublishGalleryView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("key_game_haowan_text", true);
        a2 a2Var = this.f350003d;
        ((Activity) a2Var.getContext()).setResult(-1, intent);
        ((Activity) a2Var.getContext()).finish();
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/GamePublishGalleryView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

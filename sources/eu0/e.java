package eu0;

import android.view.View;
import com.tencent.mm.modelbiz.ui.BizProfileCardFragment;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileCardFragment f223971d;

    public e(BizProfileCardFragment bizProfileCardFragment) {
        this.f223971d = bizProfileCardFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/modelbiz/ui/BizProfileCardFragment$initSinglePublishBtn$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BizProfileCardFragment.W(this.f223971d, true);
        ie0.a.h(this, "com/tencent/mm/modelbiz/ui/BizProfileCardFragment$initSinglePublishBtn$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

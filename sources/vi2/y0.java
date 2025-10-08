package vi2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import fk2.p5;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class y0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f382446d;

    public y0(g1 g1Var) {
        this.f382446d = g1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/post/PostExtendLinkUIC$checkEmojiVisible$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g1 g1Var = this.f382446d;
        AppCompatActivity activity = g1Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        al2 al2VarJ3 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
        al2VarJ3.set(5, 74);
        p5.e(p5.f230556a, al2VarJ3, "button_post_choose_emoji", 1, null, false, 24, null);
        g1Var.E3(6);
        di5.a aVar = g1Var.f382256i;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC$checkEmojiVisible$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

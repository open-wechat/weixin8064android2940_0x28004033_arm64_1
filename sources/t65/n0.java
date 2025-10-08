package t65;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.activity.ImageQueryPersonUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;

/* loaded from: classes4.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f361881d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(r0 r0Var) {
        super(1);
        this.f361881d = r0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        yo.a it = (yo.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        r0 r0Var = this.f361881d;
        AppCompatActivity activity = r0Var.getActivity();
        Intent intent = new Intent(r0Var.getContext(), (Class<?>) ImageQueryPersonUI.class);
        intent.putExtra("KEY_CROP_IMAGE_PATH", it.f437930b);
        z65.n0 n0VarB3 = r0Var.B3();
        n0VarB3.getClass();
        String labelId = it.f437929a;
        kotlin.jvm.internal.o.g(labelId, "labelId");
        intent.putParcelableArrayListExtra("KEY_PERSON_IMAGE_LIST", (ArrayList) ((LinkedHashMap) n0VarB3.f442196u).get(labelId));
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/view/activity/ImageQueryMainUIC$initView$1$3", "invoke", "(Lcom/tencent/mm/data/CropImageItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/view/activity/ImageQueryMainUIC$initView$1$3", "invoke", "(Lcom/tencent/mm/data/CropImageItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        fs4.k.f233219a.c(55);
        return oh5.f0.f319900a;
    }
}

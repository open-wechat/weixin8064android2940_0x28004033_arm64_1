package t65;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.view.activity.ImageQueryGalleryUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f361908d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(w0 w0Var) {
        super(1);
        this.f361908d = w0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        w0 w0Var = this.f361908d;
        Iterator it5 = w0Var.f361917h.iterator();
        int i16 = 0;
        while (true) {
            if (!it5.hasNext()) {
                i16 = -1;
                break;
            }
            Object next = it5.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (kotlin.jvm.internal.o.b(((QueryImageData) next).f50557f, it)) {
                break;
            }
            i16 = i17;
        }
        if (i16 != -1) {
            AppCompatActivity activity = w0Var.getActivity();
            Intent intent = new Intent(w0Var.getContext(), (Class<?>) ImageQueryGalleryUI.class);
            intent.putExtra("KEY_IMAGE_CURRENT_INDEX", i16);
            intent.putParcelableArrayListExtra("KEY_IMAGE_DATA", w0Var.f361917h);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/view/activity/ImageQueryPersonUIC$initView$1$2", "invoke", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/view/activity/ImageQueryPersonUIC$initView$1$2", "invoke", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return oh5.f0.f319900a;
    }
}

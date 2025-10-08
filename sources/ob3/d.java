package ob3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.base.preference.Preference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;

/* loaded from: classes9.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f317663d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f317664e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j jVar, AppCompatActivity appCompatActivity) {
        super(0);
        this.f317663d = jVar;
        this.f317664e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f317663d;
        Iterator it = ((List) ((oh5.n) jVar.f317677m).getValue()).iterator();
        while (it.hasNext()) {
            Preference preference = (Preference) ((WeakReference) it.next()).get();
            if (preference != null) {
                View viewB = preference.B(null, null);
                viewB.setTag(preference.f186190q);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewB, arrayList.toArray(), "com/tencent/mm/plugin/mvvmbase/uic/FloatPreferenceUIC$makeSureFloatViewExist$2", "invoke", "()Ljava/lang/Void;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewB.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewB, "com/tencent/mm/plugin/mvvmbase/uic/FloatPreferenceUIC$makeSureFloatViewExist$2", "invoke", "()Ljava/lang/Void;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewB.setOnClickListener(new c(this.f317664e, preference));
                jVar.I3().addView(viewB);
            }
        }
        return null;
    }
}

package xa3;

import android.os.Message;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.n3;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class e0 implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f421888d = new e0();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (it.what == 0) {
            Collection collectionValues = f0.f421903m.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            Iterator it5 = collectionValues.iterator();
            while (it5.hasNext()) {
                TextView textView = (TextView) ((WeakReference) it5.next()).get();
                if (textView != null) {
                    textView.setVisibility(0);
                }
            }
            Collection collectionValues2 = f0.f421904n.values();
            kotlin.jvm.internal.o.f(collectionValues2, "<get-values>(...)");
            Iterator it6 = collectionValues2.iterator();
            while (it6.hasNext()) {
                TextView textView2 = (TextView) ((WeakReference) it6.next()).get();
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            }
        }
        return false;
    }
}

package ez4;

import android.text.Spannable;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class d {

    /* renamed from: a */
    public static volatile d f224740a;

    /* renamed from: b */
    public static final q3 f224741b = new q3("AAChattingHelper");

    public d() {
        f224741b.setLogging(false);
    }

    public static d a() {
        d dVar;
        if (f224740a != null) {
            return f224740a;
        }
        synchronized (d.class) {
            if (f224740a == null) {
                f224740a = new d();
            }
            dVar = f224740a;
        }
        return dVar;
    }

    public static void b(CharSequence charSequence, i8 i8Var, int i16) {
        if (charSequence instanceof Spannable) {
            f224741b.postToWorker(new c(charSequence, i8Var, i16));
        }
    }
}

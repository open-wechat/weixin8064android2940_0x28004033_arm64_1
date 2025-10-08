package ha5;

import com.tencent.cso.CsoLoader;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class a implements b {
    @Override // ha5.b
    public void loadLibrary(String str) {
        for (int i16 = 0; i16 < 3; i16++) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/wemedia/delegate/WeMediaLoadDelegate$1", "loadSo", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                CsoLoader.e((String) arrayList.get(0));
                ie0.a.f(obj, "com/tencent/mm/wemedia/delegate/WeMediaLoadDelegate$1", "loadSo", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                g.a("hi.LoadDelegate", "loadSo " + str + " success!", new Object[0]);
                return;
            } catch (NullPointerException e16) {
                g.f260381a.e("hi.LoadDelegate", "loadSo " + str + " failed NullPointerException " + (e16.getMessage() == null ? "null" : e16.getMessage()), new Object[0]);
            } catch (SecurityException e17) {
                g.f260381a.e("hi.LoadDelegate", "loadSo " + str + " failed SecurityException " + (e17.getMessage() == null ? "null" : e17.getMessage()), new Object[0]);
            } catch (UnsatisfiedLinkError e18) {
                g.f260381a.e("hi.LoadDelegate", "loadSo " + str + " failed UnsatisfiedLinkError " + (e18.getMessage() == null ? "null" : e18.getMessage()), new Object[0]);
            } catch (Throwable th6) {
                g.b("hi.LoadDelegate", th6, "loadSo", new Object[0]);
            }
        }
    }
}

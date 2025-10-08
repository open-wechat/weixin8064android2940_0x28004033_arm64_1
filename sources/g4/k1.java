package g4;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* loaded from: classes14.dex */
public abstract class k1 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static m b(View view, m mVar) {
        ContentInfo contentInfoA = mVar.f235914a.a();
        Objects.requireNonNull(contentInfoA);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoA);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoA ? mVar : new m(new j(contentInfoPerformReceiveContent));
    }

    public static void c(View view, String[] strArr, o0 o0Var) {
        if (o0Var == null) {
            view.setOnReceiveContentListener(strArr, null);
        } else {
            view.setOnReceiveContentListener(strArr, new l1(o0Var));
        }
    }
}

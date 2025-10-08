package ba5;

import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import js4.e;

/* loaded from: classes3.dex */
public abstract class c {
    public static int a(int i16) {
        int iB = is4.a.b(a3.f181960a, i16);
        float f16 = e.f284028g;
        return f16 != 1.0f ? (int) (iB / f16) : iB;
    }

    public static void b(View view) {
        if (e.f284028g != 1.0f) {
            view.post(new a(view));
        }
    }
}

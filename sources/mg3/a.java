package mg3;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final String a(int i16) throws Resources.NotFoundException {
        int i17 = i16 / 1000;
        if (i17 / 60 > 0) {
            String string = a3.f181960a.getResources().getString(R.string.hnn);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{60}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            return str;
        }
        String string2 = a3.f181960a.getResources().getString(R.string.hno);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(i17)}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        return str2;
    }
}

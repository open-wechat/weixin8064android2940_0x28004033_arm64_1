package uw0;

import android.content.Context;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public abstract class f extends c2 {

    /* renamed from: d */
    public final ArrayList f376306d = new ArrayList();

    /* renamed from: e */
    public final int f376307e = 1;

    /* renamed from: f */
    public final int f376308f = 2;

    /* renamed from: g */
    public final int f376309g = 1;

    /* renamed from: h */
    public final b f376310h = new b(this);

    /* renamed from: i */
    public String f376311i = "";

    public final String v(Context context, int i16) {
        if (i16 == this.f376309g) {
            String string = context.getString(R.string.n53, this.f376311i);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        String string2 = context.getString(R.string.akh, this.f376311i);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }
}

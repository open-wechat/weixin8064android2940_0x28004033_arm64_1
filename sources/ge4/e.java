package ge4;

import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import java.util.Arrays;
import java.util.List;
import ph5.c0;
import ph5.n0;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: a */
    public final FragmentActivity f237820a;

    /* renamed from: b */
    public final String f237821b;

    /* renamed from: c */
    public final String f237822c;

    /* renamed from: d */
    public final List f237823d;

    /* renamed from: e */
    public final String f237824e;

    /* renamed from: f */
    public final List f237825f;

    /* renamed from: g */
    public ImageView f237826g;

    /* renamed from: h */
    public String f237827h;

    public e(FragmentActivity context, String title, String str, List priceTiers, String protocolWording, List tips) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(priceTiers, "priceTiers");
        kotlin.jvm.internal.o.g(protocolWording, "protocolWording");
        kotlin.jvm.internal.o.g(tips, "tips");
        this.f237820a = context;
        this.f237821b = title;
        this.f237822c = str;
        this.f237823d = priceTiers;
        this.f237824e = protocolWording;
        this.f237825f = tips;
        this.f237827h = "";
        String string = context.getString(R.string.lhq);
        String string2 = context.getString(R.string.lhr);
        String string3 = context.getString(R.string.lhs);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        String str2 = String.format(string3, Arrays.copyOf(new Object[]{"https://kf.qq.com/touch/product/WXDB_app.html"}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        this.f237825f = n0.r0(tips, c0.i(string, string2, str2));
    }
}

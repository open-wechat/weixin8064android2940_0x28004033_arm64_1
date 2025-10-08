package na4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f309567a;

    /* renamed from: b, reason: collision with root package name */
    public final String f309568b;

    /* renamed from: c, reason: collision with root package name */
    public final String f309569c;

    public a(String name, String relPath) {
        o.g(name, "name");
        o.g(relPath, "relPath");
        this.f309567a = relPath;
        List listB0 = n0.b0(name, new String[]{"_"}, false, 0, 6, null);
        if (listB0.size() == 3) {
            this.f309568b = (String) listB0.get(0);
            this.f309569c = (String) listB0.get(1);
        } else {
            m2.e("MicroMsg.HpRevertHelper", "parse Patch Info error! name=".concat(name), null);
            this.f309568b = "";
            this.f309569c = "";
        }
    }
}

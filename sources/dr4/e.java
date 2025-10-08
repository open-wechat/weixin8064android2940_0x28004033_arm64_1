package dr4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes11.dex */
public abstract class e extends hr4.r {

    /* renamed from: c, reason: collision with root package name */
    public final String f215681c;

    public e(String str) {
        super(str);
        this.f215681c = str;
    }

    public final void b(Context context) {
        List list = this.f264616a;
        if (((ArrayList) list).size() == 0) {
            return;
        }
        Set set = r4.f182463i;
        String str = this.f215681c;
        r4 r4VarG = "".equals(str) ? r4.G() : r4.H(str);
        r4VarG.getClass();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            hr4.o oVar = (hr4.o) it.next();
            oVar.f264607c = r4VarG;
            oVar.a(r4VarG);
            String description = oVar.getDescription();
            StringBuilder sb6 = this.f264617b;
            sb6.append(description);
            sb6.append(";\n");
        }
    }
}

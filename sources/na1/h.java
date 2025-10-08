package na1;

import android.util.SparseIntArray;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.Locale;
import java.util.Map;
import ma1.i;

/* loaded from: classes8.dex */
public abstract class h {

    /* renamed from: a */
    public final t8 f309532a;

    /* renamed from: b */
    public final g f309533b;

    /* renamed from: c */
    public final SparseIntArray f309534c = new SparseIntArray();

    public h(g gVar, t8 t8Var) {
        this.f309533b = gVar;
        this.f309532a = t8Var;
    }

    public abstract void a();

    public abstract void b();

    public void c(Map map) {
        int size;
        int[] iArr;
        int i16;
        synchronized (this) {
            size = this.f309534c.size();
            iArr = new int[size];
            for (int i17 = 0; i17 < this.f309534c.size(); i17++) {
                iArr[i17] = this.f309534c.keyAt(i17);
            }
        }
        for (i16 = 0; i16 < size; i16++) {
            int i18 = iArr[i16];
            i iVar = (i) this.f309533b;
            iVar.getClass();
            ue.f.d(map);
            iVar.f303679b.evaluateJavascript(String.format(Locale.ENGLISH, "typeof gNodeController != 'undefined' && gNodeController.javaOnTrigger(%d, %s);", Integer.valueOf(i18), new lf0.g(map).toString()), null);
        }
    }
}

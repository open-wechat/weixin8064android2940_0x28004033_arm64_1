package d55;

import android.text.InputFilter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.q3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class h extends a45.f {

    /* renamed from: j, reason: collision with root package name */
    public final WeakReference f208221j;

    public h(WeakReference weakReference) {
        super("");
        this.f208221j = weakReference;
    }

    public static h g(g gVar) {
        return new h(new WeakReference(gVar));
    }

    @Override // a45.f
    public int a() {
        if (x8.K0(this.f1002d)) {
            WeakReference weakReference = this.f208221j;
            if (weakReference == null) {
                return 1;
            }
            this.f1002d = ((g) weakReference.get()).getText().toString().trim();
        }
        int iE = q3.e(this.f1002d, this.f1005g);
        if (iE < 0) {
            m2.s("MicroMsg.InputIEdtBoundaryCheck", "you are crazy =.=!that is 2 GB character!", null);
            return 2;
        }
        if (iE < this.f1004f) {
            return 1;
        }
        return iE > this.f1003e ? 2 : 0;
    }

    @Override // a45.f
    public void c() {
        if (!this.f999a) {
            WeakReference weakReference = this.f208221j;
            if (weakReference == null) {
                m2.s("MicroMsg.InputIEdtBoundaryCheck", "edit text view is null", null);
                return;
            } else if (x8.L0(this.f1006h)) {
                ((g) weakReference.get()).setFilters(new InputFilter[]{f(this.f1003e, this.f1005g)});
            } else {
                this.f1006h.add(f(this.f1003e, this.f1005g));
                ArrayList arrayList = this.f1006h;
                ((g) weakReference.get()).setFilters((InputFilter[]) arrayList.toArray(new InputFilter[arrayList.size()]));
            }
        }
        if (this.f1007i != null) {
            int iA = a();
            if (iA == 0) {
                this.f1007i.f1(this.f1002d);
            } else if (iA == 1) {
                this.f1007i.K5(this.f1002d);
            } else {
                if (iA != 2) {
                    return;
                }
                this.f1007i.z0(this.f1002d);
            }
        }
    }
}

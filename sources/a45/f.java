package a45;

import android.text.InputFilter;
import android.widget.EditText;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.tools.q3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class f extends a {

    /* renamed from: c */
    public final WeakReference f1001c;

    /* renamed from: d */
    public String f1002d;

    /* renamed from: e */
    public int f1003e;

    /* renamed from: f */
    public int f1004f;

    /* renamed from: h */
    public ArrayList f1006h;

    /* renamed from: i */
    public e f1007i;

    /* renamed from: b */
    public boolean f1000b = true;

    /* renamed from: g */
    public o3 f1005g = o3.MODE_CHINESE_AS_2;

    /* renamed from: a */
    public boolean f999a = false;

    public f(WeakReference weakReference) {
        this.f1001c = weakReference;
    }

    public static f b(EditText editText) {
        return new f(new WeakReference(editText));
    }

    public static String e(String str, int i16) {
        int iC;
        if (x8.K0(str)) {
            return str;
        }
        int iF = q3.f(str);
        q3.d(i16, str);
        return (iF <= i16 || (iC = q3.c(i16, str)) <= 0 || iC >= i16 || iC >= str.length()) ? str : str.substring(0, iC);
    }

    public int a() {
        if (x8.K0(this.f1002d)) {
            WeakReference weakReference = this.f1001c;
            if (weakReference == null) {
                return 1;
            }
            this.f1002d = ((EditText) weakReference.get()).getText().toString().trim();
        }
        int iE = q3.e(this.f1002d, this.f1005g);
        if (iE < 0) {
            m2.s("MicroMsg.InputTextBoundaryCheck", "you are crazy =.=!that is 2 GB character!", null);
            return 2;
        }
        if (iE < this.f1004f) {
            return 1;
        }
        return iE > this.f1003e ? 2 : 0;
    }

    public void c() {
        if (!this.f999a) {
            WeakReference weakReference = this.f1001c;
            if (weakReference == null) {
                m2.s("MicroMsg.InputTextBoundaryCheck", "edit text view is null", null);
                return;
            } else if (x8.L0(this.f1006h)) {
                ((EditText) weakReference.get()).setFilters(new InputFilter[]{f(this.f1003e, this.f1005g)});
            } else {
                this.f1006h.add(f(this.f1003e, this.f1005g));
                ArrayList arrayList = this.f1006h;
                ((EditText) weakReference.get()).setFilters((InputFilter[]) arrayList.toArray(new InputFilter[arrayList.size()]));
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

    public void d(e eVar) {
        this.f1007i = eVar;
        c();
    }

    public q3 f(int i16, o3 o3Var) {
        return new q3(i16, o3Var, this.f1000b, new d(this));
    }

    public f(String str) {
        this.f1002d = str;
    }
}

package ch2;

import ah0.z;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.i2;
import androidx.fragment.app.y1;
import androidx.lifecycle.n;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public class c extends y1 {

    /* renamed from: i, reason: collision with root package name */
    public final List f23805i;

    /* renamed from: m, reason: collision with root package name */
    public final int f23806m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FragmentManager fm6, List fragments, int i16) {
        super(fm6, i16);
        o.g(fm6, "fm");
        o.g(fragments, "fragments");
        this.f23805i = fragments;
        this.f23806m = i16;
    }

    @Override // androidx.fragment.app.y1
    public long a(int i16) {
        return System.identityHashCode(this.f23805i.get(i16));
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f23805i.size();
    }

    @Override // androidx.fragment.app.y1
    public Fragment getItem(int i16) {
        return (Fragment) this.f23805i.get(i16);
    }

    @Override // androidx.fragment.app.y1, androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        o.g(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i16);
        if (this.f23806m == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                Field declaredField = y1.class.getDeclaredField("f");
                declaredField.setAccessible(true);
                Field declaredField2 = Fragment.class.getDeclaredField("mState");
                declaredField2.setAccessible(true);
                if (o.b(declaredField2.get(objInstantiateItem), -1)) {
                    Object obj = declaredField.get(this);
                    i2 i2Var = obj instanceof i2 ? (i2) obj : null;
                    if (i2Var != null) {
                        i2Var.m((Fragment) objInstantiateItem, n.INITIALIZED);
                    }
                }
            } catch (Throwable th6) {
                z.a(np2.b.f313277b, "squareTabInflateError", false, null, null, false, false, new b(th6), 60, null);
            }
            m2.j("LiveSquareFragmentPagerAdapter", "instantiateItem fragment cost =  " + (System.currentTimeMillis() - jCurrentTimeMillis) + ' ', null);
        }
        return objInstantiateItem;
    }
}

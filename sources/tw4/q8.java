package tw4;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes3.dex */
public abstract class q8 extends androidx.viewpager.widget.a {

    /* renamed from: d */
    public final Queue f367768d = new LinkedList();

    /* renamed from: e */
    public final HashMap f367769e = new HashMap();

    /* renamed from: f */
    public final SparseArray f367770f = new SparseArray();

    public boolean a() {
        return true;
    }

    public int b() {
        return -1;
    }

    public abstract MultiTouchImageView c(int i16, boolean z16);

    public abstract Object d(int i16, View view, ViewGroup viewGroup);

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMViewPagerAdapter", "destroyItem object %s", Integer.valueOf(obj.hashCode()));
        ((LinkedList) this.f367768d).add((View) obj);
        this.f367769e.remove(obj);
        this.f367770f.remove(i16);
    }

    public View e(int i16) {
        Object obj = this.f367770f.get(i16);
        if (obj != null) {
            return (View) obj;
        }
        return null;
    }

    public abstract WxImageView f(int i16, boolean z16);

    public int g() {
        return -1;
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object obj) {
        HashMap map = this.f367769e;
        if (map.containsKey(obj)) {
            return ((Integer) map.get(obj)).intValue();
        }
        return -2;
    }

    public void h() {
        ((LinkedList) this.f367768d).clear();
        this.f367769e.clear();
        this.f367770f.clear();
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Queue queue = this.f367768d;
        Object objD = d(i16, ((LinkedList) queue).size() > 0 ? (View) ((LinkedList) queue).poll() : null, viewGroup);
        View view = (View) objD;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMViewPagerAdapter", "instantiateItem object %s, parent %s, position: %s.", Integer.valueOf(objD.hashCode()), view.getParent(), Integer.valueOf(i16));
        this.f367769e.put(objD, Integer.valueOf(i16));
        this.f367770f.put(i16, objD);
        if (view.getParent() == null) {
            viewGroup.addView(view);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMViewPagerAdapter", "instantiateItem spent : %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return objD;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}

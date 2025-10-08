package x94;

import androidx.recyclerview.widget.c2;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import wq4.ma6;

/* loaded from: classes14.dex */
public abstract class e extends c2 {

    /* renamed from: d */
    public final t0.o f421628d = new t0.o();

    /* renamed from: e */
    public final t0.o f421629e = new t0.o();

    /* renamed from: f */
    public final Map f421630f = new HashMap();

    /* renamed from: g */
    public final b f421631g;

    public e(b bVar) {
        this.f421631g = bVar;
    }

    public m A(ma6 ma6Var) {
        ma6 ma6Var2;
        if (ma6Var != null) {
            Map map = this.f421630f;
            if (((HashMap) map).containsKey(ma6Var.f404806h)) {
                if (((HashMap) map).get(ma6Var.f404806h) != null) {
                    m mVar = (m) ((WeakReference) ((HashMap) map).get(ma6Var.f404806h)).get();
                    if (mVar != null && (ma6Var2 = mVar.f421723e) != null && ma6Var2 == ma6Var) {
                        return mVar;
                    }
                    ((HashMap) map).remove(ma6Var.f404806h);
                    m2.j("MicroMsg.TopStory.TopStoryBaseVideoAdapter", "getViewHolderByVideoInfo not match", null);
                }
            }
        }
        return null;
    }

    public boolean C(int i16) {
        return i16 >= x() + this.f421631g.s4().e();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f421631g.s4().e() + x() + w();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (i16 < x()) {
            return this.f421628d.f(i16);
        }
        if (C(i16)) {
            return this.f421629e.f((i16 - x()) - this.f421631g.s4().e());
        }
        return y(i16);
    }

    public void v(List list, boolean z16) {
        m2.j("MicroMsg.TopStory.TopStoryBaseVideoAdapter", "callbackToSuccess %d %b", Integer.valueOf(list.size()), Boolean.valueOf(z16));
    }

    public int w() {
        return this.f421629e.h();
    }

    public int x() {
        return this.f421628d.h();
    }

    public abstract int y(int i16);
}

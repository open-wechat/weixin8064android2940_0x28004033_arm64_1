package c72;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.TextureView;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.s9;
import com.tencent.mm.plugin.finder.live.view.kc;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import tw4.u7;

/* loaded from: classes13.dex */
public final class o2 implements wi0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q2 f20125a;

    public o2(q2 q2Var) {
        this.f20125a = q2Var;
    }

    @Override // wi0.b
    public void a() {
    }

    @Override // wi0.b
    public void b() {
    }

    @Override // wi0.b
    public boolean c(float f16, float f17, int i16, int i17, long j16) {
        ViewGroup viewGroupRootView;
        s9 s9Var;
        q2 q2Var = this.f20125a;
        kc kcVar = q2Var.f20141a.f208501e;
        s9 s9Var2 = kcVar != null ? (s9) kcVar.getPlugin(s9.class) : null;
        kc kcVar2 = q2Var.f20141a.f208501e;
        TextureView textureViewY1 = (kcVar2 == null || (s9Var = (s9) kcVar2.getPlugin(s9.class)) == null) ? null : s9Var.y1();
        x xVar = q2Var.f20141a;
        if (xVar.f20181t) {
            u7.m(xVar.B3(), xVar.B3().getResources().getString(R.string.lju));
            return false;
        }
        if (xVar.F || !((h62.g) xVar.business(h62.g.class)).G3()) {
            return false;
        }
        if (!(s9Var2 != null && s9Var2.u0() == 0) || !s9Var2.f3734d.isShown()) {
            return false;
        }
        if (!(textureViewY1 != null && textureViewY1.isShown())) {
            return false;
        }
        LinkedList<m2> linkedListB = q2Var.b(textureViewY1);
        Point point = xVar.f20182u.f20153a;
        float f18 = point.x + f16;
        float f19 = point.y + f17;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        for (m2 m2Var : linkedListB) {
            if (q2Var.e(f18, f19, m2Var)) {
                String str2 = "preview onTouchEvent touchX:" + f16 + ",touchY:" + f17 + ",match stickerType:" + m2Var.f20109a;
                String str3 = q2Var.f20142b;
                com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
                n2 n2Var = new n2(str3, new WeakReference(xVar), new WeakReference(m2Var));
                q2Var.f20144d = n2Var;
                kc kcVar3 = xVar.f208501e;
                if (kcVar3 != null && (viewGroupRootView = kcVar3.rootView()) != null) {
                    viewGroupRootView.postDelayed(n2Var, ViewConfiguration.getDoubleTapTimeout());
                }
                return true;
            }
        }
        return false;
    }

    @Override // wi0.b
    public boolean e(float f16, float f17) throws Resources.NotFoundException {
        ViewGroup viewGroupRootView;
        s9 s9Var;
        q2 q2Var = this.f20125a;
        kc kcVar = q2Var.f20141a.f208501e;
        s9 s9Var2 = kcVar != null ? (s9) kcVar.getPlugin(s9.class) : null;
        kc kcVar2 = q2Var.f20141a.f208501e;
        TextureView textureViewY1 = (kcVar2 == null || (s9Var = (s9) kcVar2.getPlugin(s9.class)) == null) ? null : s9Var.y1();
        x xVar = q2Var.f20141a;
        if (xVar.f20181t) {
            u7.m(xVar.B3(), xVar.B3().getResources().getString(R.string.lju));
            return false;
        }
        if (xVar.F || !((h62.g) xVar.business(h62.g.class)).G3()) {
            return false;
        }
        if (!(s9Var2 != null && s9Var2.u0() == 0) || !s9Var2.f3734d.isShown()) {
            return false;
        }
        if (!(textureViewY1 != null && textureViewY1.isShown())) {
            return false;
        }
        LinkedList<m2> linkedListB = q2Var.b(textureViewY1);
        Point point = xVar.f20182u.f20153a;
        float f18 = point.x + f16;
        float f19 = point.y + f17;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        for (m2 m2Var : linkedListB) {
            if (q2Var.e(f18, f19, m2Var)) {
                n2 n2Var = q2Var.f20144d;
                String str2 = q2Var.f20142b;
                if (n2Var != null) {
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "single click task remove,controller:" + xVar.hashCode() + '!', null);
                    kc kcVar3 = xVar.f208501e;
                    if (kcVar3 != null && (viewGroupRootView = kcVar3.rootView()) != null) {
                        viewGroupRootView.removeCallbacks(n2Var);
                    }
                }
                StringBuilder sb6 = new StringBuilder("onDoubleClickEvent touchX:");
                sb6.append(f16);
                sb6.append(",touchY:");
                sb6.append(f17);
                sb6.append(",match stickerType:");
                int i16 = m2Var.f20109a;
                sb6.append(i16);
                com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
                xVar.l4(i16, "");
                return true;
            }
        }
        return false;
    }
}

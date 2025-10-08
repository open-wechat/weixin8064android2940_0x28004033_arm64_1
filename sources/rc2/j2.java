package rc2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import org.json.JSONException;
import y62.xu;
import zk2.r6;

/* loaded from: classes.dex */
public final class j2 extends r6 implements e72.o, e72.l, e72.m {

    /* renamed from: d */
    public final ViewGroup f344228d;

    /* renamed from: e */
    public final com.tencent.mm.plugin.finder.live.plugin.i f344229e;

    /* renamed from: f */
    public final ImageView f344230f;

    /* renamed from: g */
    public final View f344231g;

    /* renamed from: h */
    public final View f344232h;

    /* renamed from: i */
    public final TextView f344233i;

    public j2(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f344228d = root;
        this.f344229e = basePlugin;
        this.f344230f = (ImageView) root.findViewById(R.id.s5o);
        this.f344231g = root.findViewById(R.id.s5n);
        this.f344232h = root.findViewById(R.id.s5q);
        this.f344233i = (TextView) root.findViewById(R.id.t2f);
        s65.a1.h(root, new f2(this));
    }

    public static final int k(j2 j2Var) {
        ViewGroup viewGroup = j2Var.f344228d;
        ViewParent parent = viewGroup.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 == null) {
            return -1;
        }
        vk5.l lVarH = vk5.d0.h(new g4.u1(viewGroup2), g2.f344203d);
        return (vk5.d0.f(lVarH) - vk5.d0.m(lVarH, viewGroup)) + 1;
    }

    @Override // e72.l
    public void F(int i16) throws JSONException {
        e72.d0.f219520z.b(3, i16 + 1);
    }

    @Override // e72.o
    public void c() {
        this.f344228d.setVisibility(0);
    }

    @Override // e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.icons_outlined_share), Integer.valueOf(R.string.mit));
    }

    @Override // e72.o
    public void e() {
        this.f344228d.setVisibility(8);
    }

    @Override // e72.m
    public void f(int i16) throws JSONException {
        xu xuVar = (xu) this.f344229e.T0(xu.class);
        if (xuVar != null) {
            xuVar.Q3();
        }
        e72.d0.f219520z.a(3, i16 + 1);
    }

    @Override // e72.o
    public boolean g() {
        return !((zd2.v0) this.f344229e.P0(zd2.v0.class)).Q;
    }

    @Override // zk2.r6
    public View i() {
        return this.f344231g;
    }

    @Override // zk2.r6
    public ImageView j() {
        ImageView imageView = this.f344230f;
        kotlin.jvm.internal.o.f(imageView, "imageView");
        return imageView;
    }

    @Override // e72.o
    public int type() {
        return 20;
    }
}

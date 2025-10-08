package wm2;

import android.view.View;
import android.widget.CheckBox;
import androidx.appcompat.app.AppCompatActivity;
import b32.k1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.List;
import wq4.bb2;
import wq4.p14;

/* loaded from: classes2.dex */
public final class x0 implements k1 {

    /* renamed from: s, reason: collision with root package name */
    public static final List f393656s = ph5.c0.i(34, 36, 47);

    /* renamed from: d, reason: collision with root package name */
    public final AppCompatActivity f393657d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f393658e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f393659f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f393660g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f393661h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f393662i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f393663m;

    /* renamed from: n, reason: collision with root package name */
    public bb2 f393664n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f393665o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f393666p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f393667q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f393668r;

    public x0(AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f393657d = activity;
        this.f393658e = oh5.h.a(new q0(this));
        this.f393659f = oh5.h.a(new o0(this));
        this.f393660g = oh5.h.a(new u0(this));
        this.f393661h = oh5.h.a(new r0(this));
        this.f393663m = oh5.h.a(new v0(this));
        this.f393666p = oh5.h.a(new n0(this));
        this.f393667q = oh5.h.a(new w0(this));
        this.f393668r = oh5.h.a(new p0(this));
    }

    public final View a() {
        return (View) ((oh5.n) this.f393658e).getValue();
    }

    public final boolean b() {
        return ((Boolean) ((oh5.n) this.f393661h).getValue()).booleanValue();
    }

    public final p14 c() {
        FinderItem finderItem;
        if (!b() || (finderItem = (FinderItem) ((oh5.n) this.f393660g).getValue()) == null) {
            return null;
        }
        CheckBox checkBox = (CheckBox) ((oh5.n) this.f393659f).getValue();
        int i16 = (checkBox == null || !checkBox.isChecked()) ? 0 : 1;
        p14 p14Var = new p14();
        p14Var.set(0, Long.valueOf(finderItem.getId()));
        p14Var.set(1, finderItem.getObjectNonceId());
        p14Var.set(2, finderItem.getUserName());
        p14Var.set(3, finderItem.getNickName());
        p14Var.set(5, Integer.valueOf(i16));
        p14Var.set(6, (String) ((oh5.n) this.f393663m).getValue());
        if (((Boolean) ((oh5.n) this.f393666p).getValue()).booleanValue()) {
            i = 3;
        } else if (!this.f393662i) {
            String str = (String) ((oh5.n) this.f393667q).getValue();
            kotlin.jvm.internal.o.f(str, "<get-topicWord>(...)");
            i = (str.length() <= 0 ? 0 : 1) != 0 ? 2 : 0;
        }
        p14Var.set(4, Integer.valueOf(i));
        return p14Var;
    }
}

package az0;

import com.tencent.mm.ui.base.MultiTouchImageView;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes10.dex */
public final class w extends x {

    /* renamed from: f, reason: collision with root package name */
    public MultiTouchImageView f10441f;

    /* renamed from: g, reason: collision with root package name */
    public q2 f10442g;

    /* renamed from: h, reason: collision with root package name */
    public String f10443h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f10444i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10445j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f10446k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(zy0.a pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
        this.f10443h = "";
        this.f10445j = true;
    }

    @Override // az0.x
    public String c() {
        return "MicroMsg.LivePhotoThumbViewPc";
    }

    @Override // az0.x
    public void d(bz0.a config) {
        kotlin.jvm.internal.o.g(config, "config");
        super.d(config);
        String str = config.f18680b.f18681a;
        kotlin.jvm.internal.o.f(str, "getThumbPath(...)");
        this.f10443h = str;
        bz0.d dVar = config.f18679a;
        this.f10444i = dVar.f18689d;
        f("needLongPressToPlay >> " + this.f10444i);
        this.f10445j = dVar.f18693h;
        if (this.f10443h.length() == 0) {
            throw new IllegalArgumentException("thumb path is Empty");
        }
    }

    @Override // az0.x
    public void j() {
        q2 q2Var = this.f10442g;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        super.j();
    }
}

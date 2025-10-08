package fg2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import sf2.c3;

/* loaded from: classes2.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f229050d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        c3 c3Var = c3.f355288d;
        m2.j("Finder.FinderMarkReadLogic", "quickSend size: " + c3.f355290f.size(), null);
        if (c3.f355290f.size() > 0) {
            q3 q3Var = c3.f355292h;
            q3Var.removeMessages(1);
            q3Var.sendEmptyMessage(1);
        }
        return oh5.f0.f319900a;
    }
}

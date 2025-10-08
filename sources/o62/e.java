package o62;

import bv4.n0;
import c75.r;
import java.util.List;
import q72.a;
import q72.b;
import q72.e;
import q72.f;
import q72.g;
import q72.h;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f316820a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final List f316821b = ph5.c0.i(20057, 20034, 20032, 20035, 20002);

    /* renamed from: c, reason: collision with root package name */
    public static final List f316822c = ph5.c0.i(20057, 20034, 20032, 20035, 20002);

    /* renamed from: d, reason: collision with root package name */
    public static final c75.s f316823d = new c75.s() { // from class: com.tencent.mm.plugin.finder.live.comment.BoxCommentConfig$itemConvertFactory$1
        @Override // c75.s
        public r getItemConvert(int type) {
            if (type == 10001) {
                return new g();
            }
            if (type == 20002) {
                return new f();
            }
            if (type != 20032) {
                if (type == 20057) {
                    return new h();
                }
                if (type != 20034) {
                    return type != 20035 ? new b() : new e();
                }
            }
            return new a();
        }
    };

    public final boolean a(yd2.c msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (!((l44.a0) n0.c(l44.a0.class)).isTeenMode()) {
            if (f316821b.contains(Integer.valueOf(msg.h()))) {
                return true;
            }
        }
        return false;
    }
}

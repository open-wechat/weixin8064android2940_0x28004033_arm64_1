package j10;

import android.content.Intent;
import com.tencent.mm.storage.i8;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes7.dex */
public class i {

    /* renamed from: a */
    public final Intent f275914a;

    /* renamed from: b */
    public final oh5.g f275915b;

    /* renamed from: c */
    public final oh5.g f275916c;

    /* renamed from: d */
    public final oh5.g f275917d;

    /* renamed from: e */
    public final oh5.g f275918e;

    /* renamed from: f */
    public final oh5.g f275919f;

    /* renamed from: g */
    public final oh5.g f275920g;

    public i(Intent intent) {
        o.g(intent, "intent");
        this.f275914a = intent;
        this.f275915b = oh5.h.a(new g(this));
        this.f275916c = oh5.h.a(new c(this));
        this.f275917d = oh5.h.a(new d(this));
        this.f275918e = oh5.h.a(new e(this));
        oh5.h.a(new b(this));
        this.f275919f = oh5.h.a(new f(this));
        this.f275920g = oh5.h.a(new h(this));
        oh5.h.a(new a(this));
    }

    public final void a(cn.a model) {
        o.g(model, "model");
        long jB = b();
        int i16 = model.f25376d;
        model.set(i16 + 0, Long.valueOf(jB));
        model.set(i16 + 2, Long.valueOf(((Number) ((n) this.f275917d).getValue()).longValue()));
        String str = (String) ((n) this.f275918e).getValue();
        o.f(str, "<get-forwardMsgTalker>(...)");
        model.set(i16 + 1, str);
        i8 i8VarC = c();
        model.set(i16 + 3, Integer.valueOf(i8VarC != null ? i8VarC.getType() : 0));
        String str2 = (String) ((n) this.f275919f).getValue();
        o.f(str2, "<get-forwardSnsId>(...)");
        model.set(i16 + 4, str2);
    }

    public final long b() {
        return ((Number) ((n) this.f275916c).getValue()).longValue();
    }

    public final i8 c() {
        i8 i8VarE = e();
        if (i8VarE != null) {
            if (i8VarE.getMsgId() > 0) {
                return i8VarE;
            }
        }
        return null;
    }

    public final String d() {
        return (String) ((n) this.f275915b).getValue();
    }

    public final i8 e() {
        return (i8) ((n) this.f275920g).getValue();
    }
}

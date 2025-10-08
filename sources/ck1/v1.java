package ck1;

import android.content.Context;
import com.tencent.mm.R;
import wq4.at6;

/* loaded from: classes7.dex */
public class v1 {

    /* renamed from: a */
    public final at6 f24565a;

    /* renamed from: b */
    public int f24566b;

    public v1() {
        this.f24566b = 0;
        this.f24565a = new at6();
    }

    public static wu0.g a(Context context, int i16) {
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417298s = true;
        fVar.f417294o = i16;
        fVar.f417299t = true;
        if (is4.a.D(context)) {
            fVar.f417300u = 0.1f * is4.a.f(context, R.dimen.i);
        } else {
            fVar.f417300u = 0.1f * is4.a.f(context, R.dimen.i3);
        }
        return fVar.a();
    }

    public v1(at6 at6Var) {
        this.f24566b = 0;
        this.f24565a = at6Var;
    }
}

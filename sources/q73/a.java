package q73;

import android.view.View;
import com.tencent.mm.R;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final a f333579d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        Object tag = it.getTag(R.id.nww);
        o.e(tag, "null cannot be cast to non-null type kotlin.String");
        return (String) tag;
    }
}

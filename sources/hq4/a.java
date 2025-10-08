package hq4;

import android.view.View;
import com.tencent.mm.R;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ b f264400d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(1);
        this.f264400d = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        String string = this.f264400d.getContext().getString(R.string.jzr);
        o.f(string, "getString(...)");
        return string;
    }
}

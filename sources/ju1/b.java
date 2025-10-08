package ju1;

import android.content.Context;
import com.tencent.mm.ui.widget.dialog.c4;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class b extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ c4 f284293d;

    /* renamed from: e */
    public final /* synthetic */ Context f284294e;

    /* renamed from: f */
    public final /* synthetic */ a f284295f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c4 c4Var, Context context, a aVar) {
        super(1);
        this.f284293d = c4Var;
        this.f284294e = context;
        this.f284295f = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        zv4 zv4Var = (zv4) obj;
        this.f284293d.hide();
        if (zv4Var != null) {
            d.f284299a.b(this.f284294e, this.f284295f, zv4Var);
        }
        return f0.f319900a;
    }
}

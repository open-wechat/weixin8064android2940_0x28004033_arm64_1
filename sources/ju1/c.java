package ju1;

import android.content.Context;
import com.tencent.mm.ui.widget.dialog.c4;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f284296d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f284297e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f284298f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(c4 c4Var, Context context, a aVar) {
        super(1);
        this.f284296d = c4Var;
        this.f284297e = context;
        this.f284298f = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        zv4 zv4Var = (zv4) obj;
        this.f284296d.hide();
        if (zv4Var != null) {
            d.f284299a.b(this.f284297e, this.f284298f, zv4Var);
        }
        return f0.f319900a;
    }
}

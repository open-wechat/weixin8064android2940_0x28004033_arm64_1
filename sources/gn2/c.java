package gn2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import fk2.o0;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f254674d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(m mVar) {
        super(0);
        this.f254674d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        o0 o0VarN3;
        Context context = this.f254674d.f254685a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar == null || (o0VarN3 = jzVar.N3(-1)) == null) {
            return null;
        }
        return o0VarN3.f230518h;
    }
}

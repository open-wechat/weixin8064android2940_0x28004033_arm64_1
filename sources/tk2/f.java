package tk2;

import android.content.Intent;
import com.tencent.mm.plugin.finder.convert.od;
import com.tencent.mm.plugin.finder.convert.w7;
import com.tencent.mm.plugin.finder.viewmodel.component.j70;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class f extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ g f365181d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(1);
        this.f365181d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Intent intent = (Intent) obj;
        o.g(intent, "intent");
        this.f365181d.getClass();
        w7 w7Var = od.N;
        od.Q = intent.getIntExtra("disableFullScreenSlideUpGuide", 0) != 0;
        j70.f126739e = intent.getIntExtra("disableTeenModeGuide", 0) != 0;
        return f0.f319900a;
    }
}

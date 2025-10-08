package of2;

import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import d05.z;
import g32.p;
import hi2.a1;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import sf2.g;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f319298a;

    /* renamed from: b, reason: collision with root package name */
    public final a1 f319299b;

    /* renamed from: c, reason: collision with root package name */
    public final MMActivity f319300c;

    /* renamed from: d, reason: collision with root package name */
    public final RefreshLoadMoreLayout f319301d;

    public c(int i16, a1 a1Var, MMActivity activity, RefreshLoadMoreLayout refreshLoadMoreLayout) {
        o.g(activity, "activity");
        this.f319298a = i16;
        this.f319299b = a1Var;
        this.f319300c = activity;
        this.f319301d = refreshLoadMoreLayout;
    }

    public final void a(List data, List local, int i16, int i17) {
        o.g(data, "data");
        o.g(local, "local");
        LinkedList linkedList = new LinkedList();
        Iterator it = data.iterator();
        while (it.hasNext()) {
            linkedList.add(Long.valueOf(((g) it.next()).f355358d.field_svrMentionId));
        }
        MMActivity context = this.f319300c;
        o.g(context, "context");
        jz jzVar = (jz) z.f207384a.a(context).a(jz.class);
        ma5.g gVarJ = new p(linkedList, i17, jzVar != null ? jzVar.J3() : null).j();
        gVarJ.m(context);
        gVarJ.K(new b(this, i16, local));
    }
}

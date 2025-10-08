package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import ph5.b1;
import ph5.c1;

/* loaded from: classes7.dex */
public final class o extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, String str, String str2, boolean z16) {
        super(context, str, str2, z16);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.ui.conversation.banner.m
    public View m(String str, Context context, ViewGroup viewGroup) {
        if (kotlin.jvm.internal.o.b("2", str)) {
            View viewInflate = View.inflate(context, R.layout.f44703y1, viewGroup);
            kotlin.jvm.internal.o.d(viewInflate);
            return viewInflate;
        }
        View viewInflate2 = View.inflate(context, R.layout.f44704y2, viewGroup);
        kotlin.jvm.internal.o.d(viewInflate2);
        return viewInflate2;
    }

    @Override // com.tencent.mm.ui.conversation.banner.m
    public void n() {
        u35.j jVar;
        WeakReference weakReference = kx4.l.f294538q;
        kx4.l lVar = weakReference != null ? (kx4.l) weakReference.get() : null;
        if (lVar != null) {
            Iterator it = lVar.f294546o.iterator();
            while (true) {
                if (!it.hasNext()) {
                    jVar = null;
                    break;
                }
                u35.a aVar = (u35.a) it.next();
                if (aVar instanceof u35.j) {
                    jVar = (u35.j) aVar;
                    break;
                }
            }
            if (jVar != null) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("group_msg_set_top_detach", null, c1.l(b1.d(new oh5.l("group_bar_close_scene", 3)), jVar.b()), 26356);
            }
        }
    }
}

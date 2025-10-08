package kx4;

import androidx.recyclerview.widget.o1;
import bv4.n0;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.o;
import lq1.v;
import ph5.b1;
import ph5.c1;

/* loaded from: classes7.dex */
public final class h implements o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f294530a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f294531b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f294532c;

    public h(l lVar, List list, List list2) {
        this.f294530a = lVar;
        this.f294531b = list;
        this.f294532c = list2;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        String str = this.f294530a.f294539e;
        Objects.toString(obj);
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        String str = this.f294530a.f294539e;
        int i18 = i17 + i16;
        while (i16 < i18) {
            List list = this.f294531b;
            if (list.size() > i16) {
                u35.a data = (u35.a) list.get(i16);
                o.g(data, "data");
                ((kq1.a) ((v) n0.c(v.class))).hc("group_msg_set_top_create", null, data.b(), 26356);
            }
            i16++;
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        u35.a aVar;
        int i18;
        String str = this.f294530a.f294539e;
        int i19 = i17 + i16;
        while (i16 < i19) {
            List list = this.f294532c;
            if (list.size() > i16 && (i18 = (aVar = (u35.a) list.get(i16)).f369713e) != -1) {
                ((kq1.a) ((v) n0.c(v.class))).hc("group_msg_set_top_detach", null, c1.l(b1.d(new oh5.l("group_bar_close_scene", Integer.valueOf(i18))), aVar.b()), 26356);
            }
            i16++;
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        String str = this.f294530a.f294539e;
    }
}

package qb2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.th1;

/* loaded from: classes3.dex */
public final class z2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e4 f335180a;

    /* renamed from: b */
    public final /* synthetic */ Context f335181b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f335182c;

    /* renamed from: d */
    public final /* synthetic */ String f335183d;

    public z2(e4 e4Var, Context context, di5.l lVar, String str) {
        this.f335180a = e4Var;
        this.f335181b = context;
        this.f335182c = lVar;
        this.f335183d = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Object obj2;
        Object next;
        Object next2;
        String string;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            List list = ((zd2.t4) this.f335180a.l(zd2.t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
            String str = this.f335183d;
            Iterator it = list.iterator();
            while (true) {
                obj2 = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((fd) next).a(), str)) {
                    break;
                }
            }
            fd fdVar = (fd) next;
            if (fdVar == null || (string = fdVar.i()) == null) {
                ArrayList arrayList = ((zd2.b5) this.f335180a.l(zd2.b5.class)).f443607f;
                String str2 = this.f335183d;
                Iterator it5 = arrayList.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it5.next();
                    FinderContact finderContact = (FinderContact) ((th1) next2).getCustom(0);
                    if (kotlin.jvm.internal.o.b(finderContact != null ? finderContact.getUsername() : null, str2)) {
                        break;
                    }
                }
                th1 th1Var = (th1) next2;
                string = th1Var != null ? th1Var.getString(6) : null;
            }
            if (string == null) {
                List list2 = ((zd2.d4) this.f335180a.l(zd2.d4.class)).f443714w;
                kotlin.jvm.internal.o.f(list2, "<get-audienceLinkMicUserList>(...)");
                String str3 = this.f335183d;
                synchronized (list2) {
                    Iterator it6 = list2.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            break;
                        }
                        Object next3 = it6.next();
                        if (kotlin.jvm.internal.o.b(((xd2.p) next3).f422721c, str3)) {
                            obj2 = next3;
                            break;
                        }
                    }
                }
                xd2.p pVar = (xd2.p) obj2;
                if (pVar != null) {
                    string = pVar.f422722d;
                }
            }
            u8.f334992a.a(this.f335180a.f334291b, 2, string);
            Context context = this.f335181b;
            tw4.u7.h(context, context.getResources().getString(R.string.eac));
            this.f335182c.invoke(Boolean.FALSE);
        }
        return oh5.f0.f319900a;
    }
}

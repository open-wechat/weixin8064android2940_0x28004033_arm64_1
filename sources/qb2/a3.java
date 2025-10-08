package qb2;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.th1;
import wq4.u81;
import wq4.vt1;

/* loaded from: classes3.dex */
public final class a3 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e4 f334150a;

    /* renamed from: b */
    public final /* synthetic */ Context f334151b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f334152c;

    /* renamed from: d */
    public final /* synthetic */ String f334153d;

    public a3(e4 e4Var, Context context, di5.l lVar, String str) {
        this.f334150a = e4Var;
        this.f334151b = context;
        this.f334152c = lVar;
        this.f334153d = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Object next;
        Object next2;
        String string;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        Object obj2 = null;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            List list = ((zd2.t4) this.f334150a.l(zd2.t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
            String str = this.f334153d;
            Iterator it = list.iterator();
            while (true) {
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
                ArrayList arrayList = ((zd2.b5) this.f334150a.l(zd2.b5.class)).f443607f;
                String str2 = this.f334153d;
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
                List list2 = ((zd2.d4) this.f334150a.l(zd2.d4.class)).f443714w;
                kotlin.jvm.internal.o.f(list2, "<get-audienceLinkMicUserList>(...)");
                String str3 = this.f334153d;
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
            u8.f334992a.a(this.f334150a.f334291b, 1, string);
            Context context = this.f334151b;
            tw4.u7.h(context, context.getResources().getString(R.string.eaa));
            this.f334152c.invoke(Boolean.TRUE);
        } else if (fVar.f66521b == -200197) {
            Context context2 = this.f334151b;
            Resources resources = context2.getResources();
            Object[] objArr = new Object[1];
            u81 u81Var = new u81();
            com.tencent.mm.protobuf.g byteString = ((vt1) fVar.f66523d).getByteString(1);
            u81Var.parseFrom(byteString != null ? byteString.g() : null);
            objArr[0] = Integer.valueOf(u81Var.getInteger(0));
            tw4.u7.g(context2, resources.getString(R.string.eab, objArr));
        }
        return oh5.f0.f319900a;
    }
}

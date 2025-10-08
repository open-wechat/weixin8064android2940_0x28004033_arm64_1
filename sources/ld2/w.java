package ld2;

import java.util.LinkedList;
import java.util.List;
import wq4.fv1;
import wq4.o76;

/* loaded from: classes3.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final w f297833a = new w();

    public String a(List list) {
        String str = "<this>";
        kotlin.jvm.internal.o.g(list, "<this>");
        StringBuilder sb6 = new StringBuilder(" [ ");
        int i16 = 0;
        int i17 = 0;
        for (Object obj : list) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            fv1 fv1Var = (fv1) obj;
            StringBuilder sb7 = new StringBuilder(" teamIndex: ");
            sb7.append(i17);
            char c16 = ' ';
            sb7.append(' ');
            kotlin.jvm.internal.o.g(fv1Var, str);
            StringBuilder sb8 = new StringBuilder();
            sb8.append("result: " + fv1Var.getInteger(2) + ' ');
            sb8.append("count: " + fv1Var.getLong(3) + ' ');
            sb8.append("reward_wecoin: " + fv1Var.getLong(1) + ' ');
            StringBuilder sb9 = new StringBuilder("teamsMember: ");
            LinkedList list2 = fv1Var.getList(i16);
            kotlin.jvm.internal.o.f(list2, "getMembers(...)");
            StringBuilder sb10 = new StringBuilder(" [ ");
            int i19 = i16;
            for (Object obj2 : list2) {
                int i26 = i19 + 1;
                if (i19 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                o76 o76Var = (o76) obj2;
                StringBuilder sb11 = new StringBuilder(" index: ");
                sb11.append(i19);
                sb11.append(c16);
                kotlin.jvm.internal.o.g(o76Var, str);
                StringBuilder sb12 = new StringBuilder();
                StringBuilder sb13 = new StringBuilder(" finder_username: ");
                String str2 = str;
                sb13.append(o76Var.getString(0));
                sb13.append(", ");
                sb12.append(sb13.toString());
                sb12.append(" sdk_user_id: " + o76Var.getString(1));
                sb12.append(" seat_id: " + o76Var.getInteger(2));
                String string = sb12.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                sb11.append(string);
                sb11.append(" , ");
                sb10.append(sb11.toString());
                i19 = i26;
                str = str2;
                c16 = ' ';
            }
            String str3 = str;
            sb10.append(" ] ");
            String string2 = sb10.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            sb9.append(string2);
            sb9.append(' ');
            sb8.append(sb9.toString());
            String string3 = sb8.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            sb7.append(string3);
            sb7.append(" ; ");
            sb6.append(sb7.toString());
            i17 = i18;
            str = str3;
            i16 = 0;
        }
        sb6.append(" ] ");
        String string4 = sb6.toString();
        kotlin.jvm.internal.o.f(string4, "toString(...)");
        return string4;
    }
}

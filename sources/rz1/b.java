package rz1;

import java.util.ArrayList;
import ph5.n0;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f351066a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f351067b;

    public final String a(String enc_str) {
        kotlin.jvm.internal.o.g(enc_str, "enc_str");
        ArrayList arrayList = new ArrayList(enc_str.length());
        for (int i16 = 0; i16 < enc_str.length(); i16++) {
            arrayList.add(Character.valueOf((char) (enc_str.charAt(i16) ^ '#')));
        }
        return n0.e0(arrayList, "", null, null, 0, null, null, 62, null);
    }

    public final String b() {
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        b bVar = f351066a;
        sb7.append(bVar.a("JP|FNV\u0019"));
        sb7.append(c.f351068a);
        sb7.append(bVar.a("\u000fFNV|FQQLQ\u0019"));
        sb7.append(c.f351069b);
        sb7.append(bVar.a("\u000fFNV|JMEL\u0019"));
        sb7.append(c.f351070c);
        sb7.append(';');
        sb6.append(sb7.toString());
        sb6.append(bVar.a("\u0003JP|UB\u0019") + e0.f351082a + bVar.a("\u000fUB|FQQLQ\u0019") + e0.f351083b + bVar.a("\u000fUB|JMEL\u0019") + e0.f351084c + ';');
        return sb6.toString();
    }
}

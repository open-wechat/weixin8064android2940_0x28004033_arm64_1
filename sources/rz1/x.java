package rz1;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.n0;
import ph5.x0;

/* loaded from: classes8.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public static final x f351135a = new x();

    /* renamed from: b, reason: collision with root package name */
    public static String f351136b = "S2WsXV254K2S3DE";

    /* renamed from: c, reason: collision with root package name */
    public static int f351137c = -1;

    public final String a(int i16) {
        List listR0 = n0.r0(n0.p0(new ji5.c('a', 'z'), new ji5.c('A', 'Z')), new ji5.c('0', '9'));
        SecureRandom secureRandom = new SecureRandom();
        ji5.k kVar = new ji5.k(1, i16);
        ArrayList arrayList = new ArrayList(ph5.d0.q(kVar, 10));
        Iterator it = kVar.iterator();
        while (it.hasNext()) {
            ((x0) it).b();
            arrayList.add(Integer.valueOf(secureRandom.nextInt(((ArrayList) listR0).size())));
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(Character.valueOf(((Character) ((ArrayList) listR0).get(((Number) it5.next()).intValue())).charValue()));
        }
        return n0.e0(arrayList2, "", null, null, 0, null, null, 62, null);
    }
}

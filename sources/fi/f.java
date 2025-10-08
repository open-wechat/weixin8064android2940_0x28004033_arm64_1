package fi;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes14.dex */
public class f extends j {

    /* renamed from: b */
    public final /* synthetic */ g f229409b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(null);
        this.f229409b = gVar;
    }

    @Override // fi.j
    public void a() throws NoSuchAlgorithmException {
        g gVar = this.f229409b;
        Set<Map.Entry> setEntrySet = ((HashMap) gVar.f229411b).entrySet();
        HashMap map = new HashMap();
        for (Map.Entry entry : setEntrySet) {
            gi.b bVar = (gi.b) entry.getKey();
            byte[] bArr = (byte[]) entry.getValue();
            if (((HashSet) gVar.f229410a).contains(bVar)) {
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(bArr);
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuilder sb6 = new StringBuilder();
                    for (byte b16 : bArrDigest) {
                        char[] cArr = ci.a.f23894a;
                        if (b16 < 0 || b16 > 15) {
                            sb6.append(cArr[15 & (b16 >> 4)]);
                            sb6.append(cArr[b16 & 15]);
                        } else {
                            sb6.append('0');
                            sb6.append(cArr[b16]);
                        }
                    }
                    String string = sb6.toString();
                    gi.b bVar2 = (gi.b) map.get(string);
                    if (bVar2 == null) {
                        map.put(string, bVar);
                    } else {
                        ((HashMap) gVar.f229412c).put(bVar2, bVar2);
                        ((HashMap) gVar.f229412c).put(bVar, bVar2);
                    }
                } catch (NoSuchAlgorithmException e16) {
                    throw new IllegalStateException(e16);
                }
            }
        }
        ((HashMap) gVar.f229411b).clear();
    }

    @Override // fi.j
    public h c(int i16, int i17, long j16) {
        return new e(this, null);
    }
}

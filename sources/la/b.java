package la;

/* loaded from: classes14.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public p f296932a;

    public String toString() {
        ka.f fVar = new ka.f(b.class.getSimpleName(), null);
        p pVar = this.f296932a;
        if (pVar != null) {
            String string = pVar.toString();
            int length = string.length();
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    break;
                }
                char cCharAt = string.charAt(i16);
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    char[] charArray = string.toCharArray();
                    while (i16 < length) {
                        char c16 = charArray[i16];
                        if (c16 >= 'A' && c16 <= 'Z') {
                            charArray[i16] = (char) (c16 ^ ' ');
                        }
                        i16++;
                    }
                    string = String.valueOf(charArray);
                } else {
                    i16++;
                }
            }
            ka.e eVar = new ka.e(null);
            fVar.f287904c.f287901c = eVar;
            fVar.f287904c = eVar;
            eVar.f287900b = string;
            eVar.f287899a = "valueStrength";
        }
        return fVar.toString();
    }
}

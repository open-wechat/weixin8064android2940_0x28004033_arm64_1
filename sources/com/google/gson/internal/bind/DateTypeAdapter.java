package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.r;
import com.google.gson.s;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes11.dex */
public final class DateTypeAdapter extends r {

    /* renamed from: b, reason: collision with root package name */
    public static final s f26345b = new s() { // from class: com.google.gson.internal.bind.DateTypeAdapter.1
        @Override // com.google.gson.s
        public r a(i iVar, ya.a aVar) {
            if (aVar.f433343a == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final List f26346a;

    public DateTypeAdapter() {
        ArrayList arrayList = new ArrayList();
        this.f26346a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (com.google.gson.internal.s.f26452a >= 9) {
            arrayList.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d6 A[PHI: r14
  0x01d6: PHI (r14v2 java.util.TimeZone) = (r14v1 java.util.TimeZone), (r14v4 java.util.TimeZone), (r14v1 java.util.TimeZone) binds: [B:88:0x0173, B:93:0x019b, B:91:0x017d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x020f A[Catch: ParseException -> 0x01d4, IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x0217, NumberFormatException -> 0x021a, IndexOutOfBoundsException -> 0x021c, all -> 0x0285, TRY_ENTER, TryCatch #1 {ParseException -> 0x01d4, blocks: (B:14:0x0030, B:15:0x0038, B:17:0x004a, B:18:0x004c, B:20:0x0058, B:21:0x005a, B:23:0x0069, B:25:0x006f, B:29:0x0086, B:31:0x0096, B:32:0x0098, B:34:0x00a4, B:35:0x00a6, B:37:0x00ac, B:41:0x00b6, B:46:0x00c6, B:48:0x00ce, B:49:0x00d2, B:51:0x00d8, B:56:0x00e5, B:58:0x00ee, B:69:0x0113, B:71:0x0119, B:72:0x011d, B:104:0x01da, B:81:0x012f, B:82:0x014a, B:83:0x014b, B:87:0x0168, B:89:0x0175, B:92:0x017e, B:94:0x019d, B:97:0x01ae, B:98:0x01d0, B:86:0x0157, B:108:0x020f, B:109:0x0216, B:62:0x00fe, B:63:0x0101, B:57:0x00ea, B:119:0x0235, B:121:0x023b, B:124:0x025c, B:125:0x027e, B:123:0x0241, B:118:0x0222), top: B:133:0x0030, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0119 A[Catch: ParseException -> 0x01d4, IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x0217, NumberFormatException -> 0x021a, IndexOutOfBoundsException -> 0x021c, all -> 0x0285, TRY_LEAVE, TryCatch #1 {ParseException -> 0x01d4, blocks: (B:14:0x0030, B:15:0x0038, B:17:0x004a, B:18:0x004c, B:20:0x0058, B:21:0x005a, B:23:0x0069, B:25:0x006f, B:29:0x0086, B:31:0x0096, B:32:0x0098, B:34:0x00a4, B:35:0x00a6, B:37:0x00ac, B:41:0x00b6, B:46:0x00c6, B:48:0x00ce, B:49:0x00d2, B:51:0x00d8, B:56:0x00e5, B:58:0x00ee, B:69:0x0113, B:71:0x0119, B:72:0x011d, B:104:0x01da, B:81:0x012f, B:82:0x014a, B:83:0x014b, B:87:0x0168, B:89:0x0175, B:92:0x017e, B:94:0x019d, B:97:0x01ae, B:98:0x01d0, B:86:0x0157, B:108:0x020f, B:109:0x0216, B:62:0x00fe, B:63:0x0101, B:57:0x00ea, B:119:0x0235, B:121:0x023b, B:124:0x025c, B:125:0x027e, B:123:0x0241, B:118:0x0222), top: B:133:0x0030, outer: #2 }] */
    @Override // com.google.gson.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(za.b r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 649
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.DateTypeAdapter.b(za.b):java.lang.Object");
    }

    @Override // com.google.gson.r
    public void c(za.d dVar, Object obj) {
        Date date = (Date) obj;
        synchronized (this) {
            if (date == null) {
                dVar.q();
            } else {
                dVar.A(((DateFormat) ((ArrayList) this.f26346a).get(0)).format(date));
            }
        }
    }
}

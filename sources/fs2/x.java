package fs2;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Pattern;
import nt0.w1;

/* loaded from: classes9.dex */
public class x extends w {
    public void a() {
        String str;
        int i16;
        if (x8.K0(this.f233149i)) {
        }
        switch (this.f233142b) {
            case 131072:
            case 131076:
            case 131081:
            case 262144:
            case 327680:
                int i17 = this.f233143c;
                if (i17 == 2 || i17 == 3 || i17 == 6 || i17 == 7) {
                    try {
                        String[] strArrSplit = es2.c.f223648b.split(this.f233149i);
                        f(es2.c.f223651e);
                        int iBinarySearch = Arrays.binarySearch(this.f233153m, new String(this.f233148h.getBytes(), 0, Integer.valueOf(strArrSplit[1]).intValue()).length());
                        this.f233150j = iBinarySearch;
                        if (iBinarySearch < 0) {
                            this.f233150j = (-iBinarySearch) - 2;
                        }
                        this.f233151k = this.f233152l[this.f233150j];
                        break;
                    } catch (Exception unused) {
                        this.f233150j = Integer.MAX_VALUE;
                        this.f233151k = "";
                        return;
                    }
                } else if (i17 == 11 || i17 == 51) {
                    this.f233150j = Integer.MAX_VALUE;
                    this.f233151k = "";
                    break;
                } else {
                    try {
                        this.f233150j = new String(this.f233148h.getBytes(), 0, Integer.valueOf(es2.c.f223648b.split(this.f233149i)[1]).intValue()).length();
                        this.f233151k = this.f233148h;
                        break;
                    } catch (Exception unused2) {
                        this.f233150j = Integer.MAX_VALUE;
                        this.f233151k = "";
                        return;
                    }
                }
                break;
            case 131075:
                if (this.f233143c == 38) {
                    ArrayList arrayList = new ArrayList();
                    f(es2.c.f223649c);
                    String[] strArrSplit2 = es2.c.f223648b.split(this.f233149i);
                    byte[] bytes = this.f233148h.getBytes();
                    for (int i18 = 0; i18 < strArrSplit2.length - 1; i18 += 2) {
                        int iIntValue = Integer.valueOf(strArrSplit2[i18]).intValue();
                        int length = new String(bytes, 0, Integer.valueOf(strArrSplit2[i18 + 1]).intValue()).length();
                        int iBinarySearch2 = Arrays.binarySearch(this.f233153m, length);
                        if (iBinarySearch2 < 0) {
                            iBinarySearch2 = (-iBinarySearch2) - 2;
                        }
                        int i19 = iBinarySearch2;
                        String[] strArrSplit3 = es2.c.f223650d.split(this.f233152l[i19]);
                        int length2 = length - this.f233153m[i19];
                        int i26 = 0;
                        while (true) {
                            if (i26 < strArrSplit3.length) {
                                length2 = (length2 - strArrSplit3[i26].length()) - 1;
                                if (length2 < 0) {
                                    String str2 = strArrSplit3[i26];
                                    i16 = es2.d.f223668o[i26];
                                    str = str2;
                                } else {
                                    i26++;
                                }
                            } else {
                                str = null;
                                i16 = -1;
                            }
                        }
                        if (i16 > 0) {
                            arrayList.add(new k(i19, iIntValue, i16, str, strArrSplit3[strArrSplit3.length - 1]));
                        }
                    }
                    this.f233154n = arrayList;
                    break;
                }
                break;
        }
    }

    public void b(q qVar) {
        if (qVar.f233101c.length > 1) {
            this.f233158r = 1;
        } else {
            this.f233158r = 0;
        }
        int i16 = this.f233142b;
        if (i16 != 131075) {
            if (i16 == 131072) {
                if (System.currentTimeMillis() - this.f233146f < 1105032704) {
                    this.f233156p += 50;
                }
                int i17 = this.f233143c;
                if ((i17 == 5 || i17 == 1) && this.f233148h.contains(qVar.f233099a)) {
                    if (qVar.f233101c.length > 1) {
                        this.f233158r = 2;
                    }
                    this.f233156p += 10;
                    return;
                }
                return;
            }
            return;
        }
        if (System.currentTimeMillis() - this.f233146f < 1209600000) {
            this.f233156p += 50;
            String strS = w1.s();
            if (this.f233143c == 38) {
                HashSet hashSet = new HashSet();
                List<k> list = this.f233154n;
                if (list != null) {
                    for (k kVar : list) {
                        if (!strS.equals(kVar.f233083d)) {
                            hashSet.add(Integer.valueOf(kVar.f233080a));
                        }
                    }
                }
                if (hashSet.size() >= this.f233144d - 1) {
                    this.f233156p += 20;
                    this.f233159s = true;
                }
                if (qVar.f233101c.length > 1 && this.f233148h.contains(qVar.f233099a)) {
                    this.f233158r = 2;
                    this.f233156p += 5;
                }
                if (this.f233144d <= 15) {
                    this.f233161u = 1;
                }
            }
            int i18 = this.f233143c;
            if ((i18 == 5 || i18 == 1) && this.f233148h.contains(qVar.f233099a)) {
                if (qVar.f233101c.length > 1) {
                    this.f233158r = 2;
                }
                this.f233156p += 10;
            }
        }
    }

    public x c(Cursor cursor) {
        this.f233141a = cursor.getLong(0);
        this.f233142b = cursor.getInt(1);
        this.f233143c = cursor.getInt(2);
        this.f233144d = cursor.getLong(3);
        this.f233145e = cursor.getString(4);
        this.f233146f = cursor.getLong(5);
        if (cursor.getColumnCount() >= 7) {
            this.f233148h = cursor.getString(6);
        }
        if (cursor.getColumnCount() >= 8) {
            this.f233149i = cursor.getString(7);
        }
        return this;
    }

    public x d(Cursor cursor) {
        this.f233141a = cursor.getLong(0);
        this.f233142b = cursor.getInt(1);
        this.f233143c = cursor.getInt(2);
        this.f233144d = cursor.getLong(3);
        this.f233145e = cursor.getString(4);
        this.f233146f = cursor.getLong(5);
        this.f233147g = cursor.getString(6);
        return this;
    }

    public x e(Cursor cursor) {
        this.f233141a = cursor.getLong(0);
        this.f233142b = cursor.getInt(1);
        this.f233143c = cursor.getInt(2);
        this.f233144d = cursor.getLong(3);
        this.f233145e = cursor.getString(4);
        this.f233146f = cursor.getLong(5);
        this.f233148h = cursor.getString(6);
        this.f233149i = cursor.getString(7);
        this.f233157q = cursor.getLong(8);
        return this;
    }

    public final void f(Pattern pattern) {
        String[] strArrSplit = pattern.split(this.f233148h);
        this.f233152l = strArrSplit;
        this.f233153m = new int[strArrSplit.length];
        int i16 = 0;
        int length = 0;
        while (true) {
            int[] iArr = this.f233153m;
            if (i16 >= iArr.length) {
                return;
            }
            iArr[i16] = length;
            length += this.f233152l[i16].length() + 1;
            i16++;
        }
    }
}

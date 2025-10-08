package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import p5.c;
import p5.d;

/* loaded from: classes11.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(c cVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f6712a = cVar.f(iconCompat.f6712a, 1);
        byte[] bArr = iconCompat.f6714c;
        if (cVar.e(2)) {
            Parcel parcel = ((d) cVar).f324405e;
            int i16 = parcel.readInt();
            if (i16 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i16];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f6714c = bArr;
        iconCompat.f6715d = cVar.g(iconCompat.f6715d, 3);
        iconCompat.f6716e = cVar.f(iconCompat.f6716e, 4);
        iconCompat.f6717f = cVar.f(iconCompat.f6717f, 5);
        iconCompat.f6718g = (ColorStateList) cVar.g(iconCompat.f6718g, 6);
        String string = iconCompat.f6720i;
        if (cVar.e(7)) {
            string = ((d) cVar).f324405e.readString();
        }
        iconCompat.f6720i = string;
        String string2 = iconCompat.f6721j;
        if (cVar.e(8)) {
            string2 = ((d) cVar).f324405e.readString();
        }
        iconCompat.f6721j = string2;
        iconCompat.f6719h = PorterDuff.Mode.valueOf(iconCompat.f6720i);
        switch (iconCompat.f6712a) {
            case -1:
                Parcelable parcelable = iconCompat.f6715d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f6713b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f6715d;
                if (parcelable2 != null) {
                    iconCompat.f6713b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.f6714c;
                    iconCompat.f6713b = bArr3;
                    iconCompat.f6712a = 3;
                    iconCompat.f6716e = 0;
                    iconCompat.f6717f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f6714c, Charset.forName("UTF-16"));
                iconCompat.f6713b = str;
                if (iconCompat.f6712a == 2 && iconCompat.f6721j == null) {
                    iconCompat.f6721j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f6713b = iconCompat.f6714c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, c cVar) {
        cVar.getClass();
        iconCompat.f6720i = iconCompat.f6719h.name();
        switch (iconCompat.f6712a) {
            case -1:
                iconCompat.f6715d = (Parcelable) iconCompat.f6713b;
                break;
            case 1:
            case 5:
                iconCompat.f6715d = (Parcelable) iconCompat.f6713b;
                break;
            case 2:
                iconCompat.f6714c = ((String) iconCompat.f6713b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f6714c = (byte[]) iconCompat.f6713b;
                break;
            case 4:
            case 6:
                iconCompat.f6714c = iconCompat.f6713b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i16 = iconCompat.f6712a;
        if (-1 != i16) {
            cVar.j(i16, 1);
        }
        byte[] bArr = iconCompat.f6714c;
        if (bArr != null) {
            cVar.i(2);
            int length = bArr.length;
            Parcel parcel = ((d) cVar).f324405e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f6715d;
        if (parcelable != null) {
            cVar.k(parcelable, 3);
        }
        int i17 = iconCompat.f6716e;
        if (i17 != 0) {
            cVar.j(i17, 4);
        }
        int i18 = iconCompat.f6717f;
        if (i18 != 0) {
            cVar.j(i18, 5);
        }
        ColorStateList colorStateList = iconCompat.f6718g;
        if (colorStateList != null) {
            cVar.k(colorStateList, 6);
        }
        String str = iconCompat.f6720i;
        if (str != null) {
            cVar.i(7);
            ((d) cVar).f324405e.writeString(str);
        }
        String str2 = iconCompat.f6721j;
        if (str2 != null) {
            cVar.i(8);
            ((d) cVar).f324405e.writeString(str2);
        }
    }
}

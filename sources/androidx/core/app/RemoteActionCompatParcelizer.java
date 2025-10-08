package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.InvocationTargetException;
import p5.c;
import p5.d;
import p5.e;

/* loaded from: classes11.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(c cVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        e eVarH = remoteActionCompat.f6704a;
        if (cVar.e(1)) {
            eVarH = cVar.h();
        }
        remoteActionCompat.f6704a = (IconCompat) eVarH;
        CharSequence charSequence = remoteActionCompat.f6705b;
        if (cVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((d) cVar).f324405e);
        }
        remoteActionCompat.f6705b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f6706c;
        if (cVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((d) cVar).f324405e);
        }
        remoteActionCompat.f6706c = charSequence2;
        remoteActionCompat.f6707d = (PendingIntent) cVar.g(remoteActionCompat.f6707d, 4);
        boolean z16 = remoteActionCompat.f6708e;
        if (cVar.e(5)) {
            z16 = ((d) cVar).f324405e.readInt() != 0;
        }
        remoteActionCompat.f6708e = z16;
        boolean z17 = remoteActionCompat.f6709f;
        if (cVar.e(6)) {
            z17 = ((d) cVar).f324405e.readInt() != 0;
        }
        remoteActionCompat.f6709f = z17;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, c cVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        cVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f6704a;
        cVar.i(1);
        cVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.f6705b;
        cVar.i(2);
        Parcel parcel = ((d) cVar).f324405e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f6706c;
        cVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        cVar.k(remoteActionCompat.f6707d, 4);
        boolean z16 = remoteActionCompat.f6708e;
        cVar.i(5);
        parcel.writeInt(z16 ? 1 : 0);
        boolean z17 = remoteActionCompat.f6709f;
        cVar.i(6);
        parcel.writeInt(z17 ? 1 : 0);
    }
}

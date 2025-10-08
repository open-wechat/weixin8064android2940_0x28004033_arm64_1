package w12;

import android.content.Intent;
import android.os.Parcel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a */
    public static final c f388324a = new c();

    public final boolean a(Long l16, int i16) {
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_FINDER_OPEN_UPLOAD_DRAFT_STRING_SYNC;
        String string = r2VarD.m(y2Var, "").toString();
        if (!x8.K0(string)) {
            try {
                byte[] bArrC = vc5.e.c(string);
                Parcel parcelObtain = Parcel.obtain();
                o.f(parcelObtain, "obtain(...)");
                parcelObtain.unmarshall(bArrC, 0, bArrC.length);
                parcelObtain.setDataPosition(0);
                Intent intent = (Intent) Intent.CREATOR.createFromParcel(parcelObtain);
                if (intent.hasExtra("key_topic_id")) {
                    if (i16 != 9) {
                        return true;
                    }
                    long longExtra = intent.getLongExtra("key_topic_id", 0L);
                    if (l16 != null && longExtra == l16.longValue()) {
                        return true;
                    }
                    j1.u().d().x(y2Var, "");
                }
            } catch (Exception e16) {
                m2.e("Finder.ActivityRouter", "goDraft() " + e16, null);
            }
        }
        return false;
    }
}

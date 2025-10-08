package jo;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ba;

/* loaded from: classes9.dex */
public class i implements so4.a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f281542a = 0;

    static {
        so4.b.b(new i(), "//fav");
    }

    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        if (m2.g() > 1) {
            return false;
        }
        if (strArr.length < 2) {
            return true;
        }
        String str2 = strArr[1];
        str2.getClass();
        if (str2.equals("resendfavitem")) {
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            ba baVar = favoriteOperationEvent.f51591g;
            baVar.f212390a = 39;
            baVar.f212406q = strArr[2];
            baVar.f212407r = strArr[3];
            favoriteOperationEvent.b(Looper.getMainLooper());
        } else if (str2.equals("uploadfavitem")) {
            FavoriteOperationEvent favoriteOperationEvent2 = new FavoriteOperationEvent();
            ba baVar2 = favoriteOperationEvent2.f51591g;
            baVar2.f212390a = 38;
            baVar2.f212406q = strArr[2];
            favoriteOperationEvent2.b(Looper.getMainLooper());
        }
        return true;
    }
}

package mh4;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import wq4.ik5;

/* loaded from: classes.dex */
public abstract class j2 {

    /* renamed from: a, reason: collision with root package name */
    public static ik5 f305183a;

    public static ik5 a() {
        if (f305183a == null) {
            String str = "key_pb_history_list" + nt0.w1.s();
            f305183a = new ik5();
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("fts_history_search_sp", 0).getString(str, "");
            if (!x8.K0(string)) {
                try {
                    f305183a.parseFrom(Base64.decode(string.getBytes(), 0));
                } catch (IOException unused) {
                }
            }
        }
        return f305183a;
    }
}

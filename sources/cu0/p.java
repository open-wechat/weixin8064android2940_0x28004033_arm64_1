package cu0;

import bu0.x2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f206077d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f206078e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f206079f;

    public p(String str, String str2, String str3) {
        this.f206077d = str;
        this.f206078e = str2;
        this.f206079f = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVarO0 = x2.ya().O0(this.f206077d);
        if (hVarO0 == null) {
            return;
        }
        if (hVarO0.field_chatVersion < x8.O(this.f206078e, Integer.MAX_VALUE)) {
            hVarO0.field_needToUpdate = true;
            x2.ya().d1(hVarO0);
        }
        boolean zG0 = hVarO0.G0();
        String str = this.f206079f;
        if (zG0) {
            x2.ma().f(hVarO0.field_bizChatServId, str, 5000);
        } else {
            x2.ma().g(hVarO0.field_bizChatServId, str, 5000);
        }
    }
}

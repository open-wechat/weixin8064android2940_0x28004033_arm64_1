package jo;

import android.content.Context;
import com.tencent.mm.autogen.events.CleanWxFileIndexEvent;
import com.tencent.mm.storage.y2;
import rg0.j1;
import tw4.u7;

/* loaded from: classes6.dex */
public class x implements so4.a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f281557a = 0;

    static {
        so4.b.b(new x(), "//cleanwx", "//showfile", "//hidefile");
    }

    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        String str2 = strArr[0];
        str2.getClass();
        switch (str2) {
            case "//hidefile":
                try {
                    j1.u().d().x(y2.USERINFO_CALC_WX_SCAN_SHOW_FILE_INT, 0);
                    u7.makeText(context, "hide file now.", 0).show();
                } catch (Exception unused) {
                }
                return true;
            case "//showfile":
                try {
                    j1.u().d().x(y2.USERINFO_CALC_WX_SCAN_SHOW_FILE_INT, 1);
                    u7.makeText(context, "show file now.", 0).show();
                } catch (Exception unused2) {
                }
                return true;
            case "//cleanwx":
                new CleanWxFileIndexEvent().e();
                u7.makeText(context, "clean wx file index now.", 0).show();
                return true;
            default:
                return false;
        }
    }
}

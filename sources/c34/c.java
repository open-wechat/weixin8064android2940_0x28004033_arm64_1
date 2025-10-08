package c34;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oq4.l;
import ph5.v;
import ph5.z;
import wk5.n0;

/* loaded from: classes.dex */
public final class c implements so4.a {

    /* renamed from: a */
    public static final b f19372a = new b(null);

    @Override // so4.a
    public boolean a(Context context, String[] args, String username) {
        o.g(context, "context");
        o.g(args, "args");
        o.g(username, "username");
        b bVar = f19372a;
        if (!o.b(args.length > 0 ? args[0] : "", "//surface")) {
            return false;
        }
        String str = args.length > 1 ? args[1] : "";
        if (o.b(str, "ui")) {
            Intent intent = new Intent();
            if (args.length > 2) {
                intent.putStringArrayListExtra("appIds", (ArrayList) z.x0(v.r(args, 2, args.length)));
            }
            l.j(context, "surface", ".test.TestUI", intent, null);
        } else if (!o.b(str, "downloadPkg")) {
            if (!o.b(str, "clearpkg")) {
                if (!(n0.y("mainProcess", str, false) ? true : o.b(str, "preloadPs") ? true : o.b(str, "mainScriptParallel"))) {
                    return false;
                }
                if (args.length > 2) {
                    boolean zY = x8.y(args[2], false);
                    String command = args.length > 1 ? args[1] : "";
                    o.g(command, "command");
                    r4.H("MagicBrushDebugStorage").putBoolean("MagicBrushTestSwitch_".concat(command), zY);
                }
            } else if (w6.g(((t6) ((j4) bv4.n0.c(j4.class))).ga().concat("mbpkgs/"), true)) {
                String string = a3.f181960a.getString(R.string.b90);
                o.f(string, "getString(...)");
                b.a(bVar, string);
            } else {
                String string2 = a3.f181960a.getString(R.string.b8z);
                o.f(string2, "getString(...)");
                b.a(bVar, string2);
            }
        }
        return true;
    }
}

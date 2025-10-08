package xu1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import ph5.z;
import wm4.a3;

/* loaded from: classes10.dex */
public final class m implements so4.a {
    @Override // so4.a
    public boolean a(Context context, String[] args, String username) {
        kotlin.jvm.internal.o.g(args, "args");
        kotlin.jvm.internal.o.g(username, "username");
        m2.j("MicroMsg.EmojiCaptureCommand", "processCommand: ".concat(z.Y(args, " ", null, null, 0, null, null, 62, null)), null);
        if (args.length <= 1 || !kotlin.jvm.internal.o.b(args[1], "sticker") || args.length <= 2) {
            return false;
        }
        String str = args[2];
        if (kotlin.jvm.internal.o.b(str, "clean")) {
            qu4.e eVar = qu4.e.f340413a;
            qu4.e.f340418f.f398555d.clear();
            eVar.b();
        } else if (kotlin.jvm.internal.o.b(str, "assets")) {
            a3.f393682a.a();
        }
        return true;
    }
}

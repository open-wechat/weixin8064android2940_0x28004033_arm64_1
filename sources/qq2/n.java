package qq2;

import a10.s0;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import bd0.p1;
import bv4.n0;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class n implements cd0.h {
    @Override // cd0.h
    public Object a(Context context, String str, String str2, Map map, Continuation continuation) {
        m2.j("MicroMsg.MegaVideoNavigator", "push() called with: context = " + context + ", plugin = " + str + ", route = " + str2, null);
        new p1(((s0) ((b10.y) n0.c(b10.y.class))).ma(), "mega_video", null);
        ((hr2.e) ((ir2.g) n0.c(ir2.g.class))).aa(null);
        if (context instanceof AppCompatActivity) {
        }
        new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        return oh5.f0.f319900a;
    }
}

package ak0;

import com.tencent.mm.flutter.plugin.proto.j;
import di5.l;
import j23.i;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class e extends bk0.c {
    @Override // l23.c0
    public String f() {
        return "insertFrameSet";
    }

    @Override // bk0.c
    public void y(JSONObject data, i coverViewDelegate, l callback) {
        o.g(data, "data");
        o.g(coverViewDelegate, "coverViewDelegate");
        o.g(callback, "callback");
        com.tencent.mm.flutter.plugin.proto.i builder = j.f63999o.toBuilder();
        int iU = u(data);
        builder.f63991d |= 1;
        builder.f63992e = iU;
        builder.onChanged();
        String strOptString = data.optString("frameSetName");
        strOptString.getClass();
        builder.f63991d |= 2;
        builder.f63993f = strOptString;
        builder.onChanged();
        String strOptString2 = data.optString("frameSetRootId");
        strOptString2.getClass();
        builder.f63991d |= 32;
        builder.f63998n = strOptString2;
        builder.onChanged();
        String strOptString3 = data.optString("containerTag");
        o.f(strOptString3, "optString(...)");
        builder.f63991d |= 4;
        builder.f63994g = strOptString3;
        builder.onChanged();
        boolean z16 = data.optInt("hide") > 1;
        builder.f63991d |= 16;
        builder.f63997m = z16;
        builder.onChanged();
        callback.invoke(new d(builder, null));
    }
}

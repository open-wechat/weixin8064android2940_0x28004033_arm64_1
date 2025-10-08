package xq2;

import android.content.Context;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.pigeon.finder.FinderFlutterAPI;
import com.tencent.pigeon.finder.FinderNativeAPI;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.Map;
import ph5.c1;
import wq4.al2;

/* loaded from: classes2.dex */
public final class a implements FlutterPlugin, FinderNativeAPI {

    /* renamed from: d, reason: collision with root package name */
    public final Context f426963d;

    public a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f426963d = context;
    }

    @Override // com.tencent.pigeon.finder.FinderNativeAPI
    public Map finderCommonReportParams() {
        String string;
        String string2;
        String string3;
        String str;
        String str2;
        fz fzVar = jz.f126821y1;
        Context context = this.f426963d;
        jz jzVarF = fzVar.f(context);
        al2 al2VarJ3 = jzVarF != null ? jzVarF.J3() : null;
        oh5.l[] lVarArr = new oh5.l[5];
        String str3 = "";
        if (al2VarJ3 == null || (string = al2VarJ3.getString(0)) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("behaviour_session_id", string);
        if (al2VarJ3 == null || (string2 = al2VarJ3.getString(1)) == null) {
            string2 = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", string2);
        if (al2VarJ3 == null || (string3 = al2VarJ3.getString(2)) == null) {
            string3 = "";
        }
        lVarArr[2] = new oh5.l("finder_tab_context_id", string3);
        jz jzVarF2 = fzVar.f(context);
        if (jzVarF2 == null || (str = jzVarF2.f126853y) == null) {
            str = "";
        }
        lVarArr[3] = new oh5.l("enter_source_info", str);
        jz jzVarF3 = fzVar.f(context);
        if (jzVarF3 != null && (str2 = jzVarF3.f126848w) != null) {
            str3 = str2;
        }
        lVarArr[4] = new oh5.l("extra_info", str3);
        return c1.j(lVarArr);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        FinderNativeAPI.Companion companion = FinderNativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FinderNativeAPI.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        new FinderFlutterAPI(binaryMessenger2, null, 2, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        FinderNativeAPI.Companion companion = FinderNativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FinderNativeAPI.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }
}

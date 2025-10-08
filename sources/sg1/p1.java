package sg1;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.k2;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p1 implements cd0.h {
    @Override // cd0.h
    public Object a(Context context, String str, String str2, Map map, Continuation continuation) {
        boolean zB = kotlin.jvm.internal.o.b(str, "migration");
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zB) {
            return f0Var;
        }
        int iHashCode = str2.hashCode();
        if (iHashCode != -1998156817) {
            if (iHashCode != -504681497) {
                if (iHashCode == 901823813 && str2.equals("openHotSpot")) {
                    Intent intent = new Intent();
                    intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, context.getString(R.string.a8v));
                    intent.putExtra("rawUrl", context.getString(R.string.a8u, k2.d()));
                    intent.putExtra("showShare", false);
                    intent.putExtra("neverGetA8Key", true);
                    oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
                }
            } else if (str2.equals("openScan")) {
                Intent intent2 = new Intent();
                intent2.putExtra("BaseScanUI_select_scan_mode", 1);
                oq4.l.j(context, "scanner", ".ui.BaseScanUI", intent2, null);
            }
        } else if (str2.equals("openFeedback")) {
            Intent intent3 = new Intent();
            intent3.putExtra("showShare", false);
            intent3.putExtra("rawUrl", context.getString(R.string.f49423la4));
            intent3.putExtra("show_feedback", false);
            intent3.putExtra("KShowFixToolsBtn", true);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent3, null);
        }
        return f0Var;
    }
}

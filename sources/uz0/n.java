package uz0;

import android.net.NetworkRequest;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class n {

    /* renamed from: b */
    public static LinkedList f377000b;

    /* renamed from: a */
    public static final n f376999a = new n();

    /* renamed from: c */
    public static final NetworkRequest.Builder f377001c = new NetworkRequest.Builder().addCapability(12).addTransportType(0);

    public final String a(String str) {
        return (!(str == null || str.length() == 0) && new JSONObject(str).optInt("result", -1) == 0) ? str : "";
    }

    /* JADX WARN: Path cross not found for [B:142:0x01e3, B:146:0x01ec], limit reached: 83 */
    /* JADX WARN: Removed duplicated region for block: B:123:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:139:0x01dd -> B:140:0x01df). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(android.content.Context r38, wq4.hc4 r39, java.lang.String r40, kotlin.coroutines.Continuation r41) {
        /*
            Method dump skipped, instructions count: 719
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uz0.n.b(android.content.Context, wq4.hc4, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

package pm4;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final View f328924a;

    /* renamed from: b, reason: collision with root package name */
    public final String f328925b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f328926c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f328927d;

    public g(View view, String action, Bundle bundle) {
        o.g(view, "view");
        o.g(action, "action");
        this.f328924a = view;
        this.f328925b = action;
        this.f328926c = bundle;
        this.f328927d = view.getContext();
    }

    public static /* synthetic */ void b(g gVar, long j16, String str, Map map, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str = "";
        }
        if ((i16 & 4) != 0) {
            map = null;
        }
        gVar.a(j16, str, map);
    }

    public final void a(long j16, String errorMsg, Map map) {
        Set<Map.Entry> setEntrySet;
        o.g(errorMsg, "errorMsg");
        StringBuilder sb6 = new StringBuilder("callbackPrivateCommand: errCode=");
        sb6.append(j16);
        sb6.append(", action=");
        String str = this.f328925b;
        sb6.append(str);
        Bundle bundle = null;
        m2.j("MicroMsg.WxImeCommandHandler", sb6.toString(), null);
        InputMethodManager inputMethodManager = (InputMethodManager) this.f328927d.getSystemService("input_method");
        if (inputMethodManager != null) {
            Bundle bundle2 = this.f328926c;
            if (bundle2 != null) {
                bundle2.putLong("command_error_code", j16);
                bundle2.putString("command_error_msg", errorMsg);
                if (map != null && (setEntrySet = map.entrySet()) != null) {
                    for (Map.Entry entry : setEntrySet) {
                        Object value = entry.getValue();
                        if (value instanceof Boolean) {
                            String str2 = (String) entry.getKey();
                            Object value2 = entry.getValue();
                            o.e(value2, "null cannot be cast to non-null type kotlin.Boolean");
                            bundle2.putBoolean(str2, ((Boolean) value2).booleanValue());
                        } else if (value instanceof Integer) {
                            String str3 = (String) entry.getKey();
                            Object value3 = entry.getValue();
                            o.e(value3, "null cannot be cast to non-null type kotlin.Int");
                            bundle2.putInt(str3, ((Integer) value3).intValue());
                        } else if (value instanceof Long) {
                            String str4 = (String) entry.getKey();
                            Object value4 = entry.getValue();
                            o.e(value4, "null cannot be cast to non-null type kotlin.Long");
                            bundle2.putLong(str4, ((Long) value4).longValue());
                        } else if (value instanceof String) {
                            String str5 = (String) entry.getKey();
                            Object value5 = entry.getValue();
                            o.e(value5, "null cannot be cast to non-null type kotlin.String");
                            bundle2.putString(str5, (String) value5);
                        } else {
                            m2.s("MicroMsg.WxImeCommandHandler", "callbackPrivateCommand value not support " + entry.getValue(), null);
                        }
                    }
                }
                bundle = bundle2;
            }
            inputMethodManager.sendAppPrivateCommand(this.f328924a, str, bundle);
        }
    }
}

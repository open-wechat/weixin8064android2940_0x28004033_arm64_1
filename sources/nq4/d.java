package nq4;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.WxImeCommandTokenReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final View f313358a;

    /* renamed from: b, reason: collision with root package name */
    public final String f313359b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f313360c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f313361d;

    public d(View view, String action, Bundle bundle) {
        o.g(view, "view");
        o.g(action, "action");
        this.f313358a = view;
        this.f313359b = action;
        this.f313360c = bundle;
        this.f313361d = view.getContext();
    }

    public static /* synthetic */ void b(d dVar, long j16, String str, Map map, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str = "";
        }
        if ((i16 & 4) != 0) {
            map = null;
        }
        dVar.a(j16, str, map);
    }

    public final void a(long j16, String errorMsg, Map map) {
        Bundle bundle;
        Set<Map.Entry> setEntrySet;
        o.g(errorMsg, "errorMsg");
        StringBuilder sb6 = new StringBuilder("callbackPrivateCommand: errCode=");
        sb6.append(j16);
        sb6.append(", action=");
        String str = this.f313359b;
        sb6.append(str);
        m2.j("MicroMsg.WxImeCommandHandler", sb6.toString(), null);
        InputMethodManager inputMethodManager = (InputMethodManager) this.f313361d.getSystemService("input_method");
        Bundle bundle2 = this.f313360c;
        if (inputMethodManager != null) {
            String str2 = str == null ? "" : str;
            if (bundle2 != null) {
                bundle2.putLong("command_error_code", j16);
                bundle2.putString("command_error_msg", errorMsg);
                if (map != null && (setEntrySet = map.entrySet()) != null) {
                    for (Map.Entry entry : setEntrySet) {
                        Object value = entry.getValue();
                        if (value instanceof Boolean) {
                            String str3 = (String) entry.getKey();
                            Object value2 = entry.getValue();
                            o.e(value2, "null cannot be cast to non-null type kotlin.Boolean");
                            bundle2.putBoolean(str3, ((Boolean) value2).booleanValue());
                        } else if (value instanceof Integer) {
                            String str4 = (String) entry.getKey();
                            Object value3 = entry.getValue();
                            o.e(value3, "null cannot be cast to non-null type kotlin.Int");
                            bundle2.putInt(str4, ((Integer) value3).intValue());
                        } else if (value instanceof Long) {
                            String str5 = (String) entry.getKey();
                            Object value4 = entry.getValue();
                            o.e(value4, "null cannot be cast to non-null type kotlin.Long");
                            bundle2.putLong(str5, ((Long) value4).longValue());
                        } else if (value instanceof String) {
                            String str6 = (String) entry.getKey();
                            Object value5 = entry.getValue();
                            o.e(value5, "null cannot be cast to non-null type kotlin.String");
                            bundle2.putString(str6, (String) value5);
                        } else {
                            m2.s("MicroMsg.WxImeCommandHandler", "callbackPrivateCommand value not support " + entry.getValue(), null);
                        }
                    }
                }
                bundle = bundle2;
            } else {
                bundle = null;
            }
            inputMethodManager.sendAppPrivateCommand(this.f313358a, str2, bundle);
        }
        String strD = i.f313373a.d();
        String string = bundle2 != null ? bundle2.getString("i_t", "") : null;
        if (string == null) {
            string = "";
        }
        String string2 = bundle2 != null ? bundle2.getString("command_id", "") : null;
        String str7 = string2 != null ? string2 : "";
        WxImeCommandTokenReportStruct wxImeCommandTokenReportStruct = new WxImeCommandTokenReportStruct();
        wxImeCommandTokenReportStruct.f60087d = wxImeCommandTokenReportStruct.b("CurrentImePackageName", strD, true);
        wxImeCommandTokenReportStruct.f60088e = wxImeCommandTokenReportStruct.b("Action", str, true);
        wxImeCommandTokenReportStruct.f60089f = (int) j16;
        wxImeCommandTokenReportStruct.f60090g = wxImeCommandTokenReportStruct.b("Token", string, true);
        wxImeCommandTokenReportStruct.f60091h = wxImeCommandTokenReportStruct.b("CommandId", str7, true);
        wxImeCommandTokenReportStruct.k();
        String strN = wxImeCommandTokenReportStruct.n();
        o.f(strN, "toShowString(...)");
        m2.j("MicroMsg.WxImeReport", "report%s %s", 29960, i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }
}

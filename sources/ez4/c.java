package ez4;

import android.os.Build;
import android.text.Spannable;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.span.x0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.n8;
import org.json.JSONException;
import org.json.JSONObject;
import r53.i3;
import rg0.j1;
import sn0.g0;
import vn.w0;
import xc3.r;

/* loaded from: classes7.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final CharSequence f224737d;

    /* renamed from: e, reason: collision with root package name */
    public i8 f224738e;

    /* renamed from: f, reason: collision with root package name */
    public final int f224739f;

    public c(CharSequence charSequence, i8 i8Var, int i16) {
        this.f224737d = charSequence;
        this.f224738e = i8Var;
        this.f224739f = i16;
    }

    public final void a(Spannable spannable) {
        String name;
        System.nanoTime();
        Object[] spans = spannable.getSpans(0, spannable.length(), Object.class);
        ArrayList arrayList = new ArrayList(1);
        if (spans == null || spans.length == 0) {
            arrayList = null;
        } else {
            for (Object obj : spans) {
                if (obj != null && r.INSTANCE.nb(obj, x0.class)) {
                    String strSubstring = spannable.toString().substring(spannable.getSpanStart(obj), spannable.getSpanEnd(obj));
                    try {
                        name = new JSONObject(obj.toString()).optString("type");
                        String name2 = obj.getClass().getName();
                        boolean z16 = x8.f182599a;
                        if (name == null) {
                            name = name2;
                        }
                    } catch (JSONException unused) {
                        name = obj.getClass().getName();
                    }
                    arrayList.add(new b(strSubstring, name));
                }
            }
        }
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        i8 i8VarCh = g0.ch(this.f224738e.V0(), this.f224738e.getMsgId());
        this.f224738e = i8VarCh;
        if (i8VarCh != null && !x8.K0(i8VarCh.V0())) {
            i8 i8Var = this.f224738e;
            i8Var.i1(i8Var.F0() | 16);
            ((u1) ((i3) j1.s(i3.class))).Ka().sb(this.f224738e.getMsgId(), this.f224738e);
        }
        pt0.d dVarN = n8.b().n();
        dVarN.getClass();
        r2 r2VarQ = n8.b().q();
        y2 y2Var = y2.USERINFO_MONITOR_IS_TRIGGERED_BOOLEAN_SYNC;
        Boolean bool = Boolean.FALSE;
        if (!((Boolean) r2VarQ.m(y2Var, bool)).booleanValue()) {
            n8.b().q().x(y2.USERINFO_MONITOR_BANNER_MSG_COME_TIME_TICKS_LONG_SYNC, Long.valueOf(x8.i1()));
            n8.b().q().x(y2Var, Boolean.TRUE);
            dVarN.b();
        }
        pt0.d dVarN2 = n8.b().n();
        dVarN2.getClass();
        n8.b().q().x(y2.USERINFO_CHATTING_BANNER_CLOSED_BOOLEAN_SYNC, bool);
        dVarN2.b();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            String str = bVar.f224735a;
            String str2 = bVar.f224736b;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(14237, "msg", Long.valueOf(this.f224738e.getMsgId()), Build.MANUFACTURER, w0.m(), Build.VERSION.RELEASE, Build.VERSION.INCREMENTAL, Build.DISPLAY, Integer.valueOf(this.f224739f), str2);
            g0Var.idkeyStat(587L, 0L, 1L, false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        CharSequence charSequence = this.f224737d;
        if (charSequence instanceof Spannable) {
            try {
                a((Spannable) charSequence);
            } catch (Exception unused) {
            }
        }
    }
}

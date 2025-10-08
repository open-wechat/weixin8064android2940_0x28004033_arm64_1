package le3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y9;
import rd5.t0;

/* loaded from: classes11.dex */
public final class b0 extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f297972a = ke3.b.a("\u00af\u00ac\u00bc\u00a0\u00a5\u00a5\u009b\u00b7\u00a3\u00b6\u00b5\u00a4\u00b1\u00b7");

    /* renamed from: b */
    public static final String f297973b = ke3.b.a("\u00a4\u00b4\u00a0\u009f\u00a2\u00af\u00a7");

    /* renamed from: c */
    public static final String f297974c = ke3.b.a("\u00af\u00a0\u00aa\u0090\u00bd\u00b9\u00a6\u00a4\u00a5\u00a1\u0099\u00b4\u00ad\u00a0\u00b2\u00b0");

    /* renamed from: d */
    public static final String f297975d = ke3.b.a("\u00ad\u00bf\u00a9\u0090\u00b8\u00bb\u00a5\u00a8\u00a1\u00b6\u00b5\u0098\u00ac\u00a8\u00b1\u00b7");

    /* renamed from: e */
    public static final String f297976e = ke3.b.a("\u00ae\u00a3\u00ab\u0097\u00bc\u00ba\u00a7\u00ab\u00a4\u00a2\u0098\u00a6\u00a8\u00ae\u00a6");

    /* renamed from: f */
    public static final String f297977f = ke3.b.a("\u00a9\u00bb\u00ad\u0094\u00b6\u00b1\u00be\u0098\u00ae\u00a0\u00af\u00a6");

    /* renamed from: g */
    public static final String f297978g = ke3.b.a("\u00a5\u00b7\u00a1\u0098\u00b0\u00a0\u00b6\u00ab");

    /* renamed from: h */
    public static final String f297979h = ke3.b.a("\u00b7\u00a5\u00b7\u008e\u00b6\u00b6\u00a0\u0092\u00af\u00a9\u00bc\u00ac\u00b8\u0094\u00a7\u00aa\u00ab\u00b7\u00ac\u00a4\u00b6\u00a6");

    public b0(r rVar) {
    }

    public static void a(Context context, String str, String str2, boolean z16) {
        Intent intent = new Intent(f297972a);
        intent.putExtra(f297973b, f297976e);
        intent.putExtra(f297977f, str);
        intent.putExtra(f297978g, str2);
        intent.putExtra(f297979h, z16);
        intent.setPackage(a3.f181961b);
        context.sendBroadcast(intent, y9.a());
    }

    public static void b(Context context, String str, String[] strArr) {
        Intent intent = new Intent(f297972a);
        intent.putExtra(f297973b, f297974c);
        intent.putExtra(f297977f, str);
        intent.putExtra(f297975d, strArr);
        intent.setPackage(a3.f181961b);
        context.sendBroadcast(intent, y9.a());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (!f297972a.equals(intent.getAction())) {
            m2.e(d0.f297984d, "Explained by site 1.", null);
            return;
        }
        String stringExtra = intent.getStringExtra(f297973b);
        ((t0) t0.f344539d).g(new a0(this, stringExtra, intent));
    }
}

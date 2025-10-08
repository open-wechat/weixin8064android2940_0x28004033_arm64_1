package uz4;

import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.i1;
import pp2.xa;
import tw4.u7;
import wq4.ns0;

/* loaded from: classes9.dex */
public class f0 implements h0 {

    /* renamed from: g */
    public static final r4 f377207g = r4.H("FINDER_LIVE_NOTIFY_REJECT_STATUS");

    /* renamed from: a */
    public i1 f377208a;

    /* renamed from: c */
    public xa f377210c;

    /* renamed from: d */
    public xa f377211d;

    /* renamed from: f */
    public int f377213f;

    /* renamed from: b */
    public final i f377209b = new i();

    /* renamed from: e */
    public final rw0.c f377212e = new rw0.c();

    public static final void b(f0 f0Var, ns0 ns0Var, i iVar, String str, nx4.c cVar) {
        String strD = f0Var.d();
        StringBuilder sb6 = new StringBuilder("rejectNotify unreject key:");
        sb6.append(str);
        sb6.append(", ret code = ");
        boolean z16 = true;
        sb6.append(ns0Var.getInteger(1));
        m2.j(strD, sb6.toString(), null);
        if (ns0Var.getInteger(1) == 0) {
            TextView textView = iVar.f377233k;
            if (textView != null) {
                textView.setVisibility(8);
            }
            f377207g.putBoolean(str, false);
            return;
        }
        String string = ns0Var.getString(2);
        if (string != null && string.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        u7.g(cVar.g(), ns0Var.getString(2));
    }

    public static final void c(f0 f0Var, ns0 ns0Var, i iVar, String str, nx4.c cVar) {
        String strD = f0Var.d();
        StringBuilder sb6 = new StringBuilder("rejectNotify reject key:");
        sb6.append(str);
        sb6.append(", ret code = ");
        boolean z16 = true;
        sb6.append(ns0Var.getInteger(1));
        m2.j(strD, sb6.toString(), null);
        if (ns0Var.getInteger(1) == 0) {
            TextView textView = iVar.f377233k;
            if (textView != null) {
                textView.setVisibility(0);
            }
            f377207g.putBoolean(str, true);
            return;
        }
        String string = ns0Var.getString(2);
        if (string != null && string.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        u7.g(cVar.g(), ns0Var.getString(2));
    }

    /* JADX WARN: Removed duplicated region for block: B:226:0x0303  */
    @Override // uz4.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.tencent.mm.ui.chatting.viewitems.en r49, java.util.Map r50, com.tencent.mm.storage.i8 r51, nx4.c r52) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 990
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uz4.f0.a(com.tencent.mm.ui.chatting.viewitems.en, java.util.Map, com.tencent.mm.storage.i8, nx4.c):void");
    }

    public String d() {
        return "FinderLiveNotifyTmplV1";
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(java.lang.String r45, long r46, long r48, gl.l4 r50, long r51, java.lang.String r53, java.lang.String r54, uz4.i r55, java.lang.String r56, int r57, java.lang.String r58) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uz4.f0.e(java.lang.String, long, long, gl.l4, long, java.lang.String, java.lang.String, uz4.i, java.lang.String, int, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:765:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:770:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:773:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:774:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:777:0x07c8  */
    /* JADX WARN: Removed duplicated region for block: B:778:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:781:0x0826  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x0830  */
    /* JADX WARN: Removed duplicated region for block: B:787:0x0833  */
    /* JADX WARN: Removed duplicated region for block: B:795:0x0886  */
    /* JADX WARN: Removed duplicated region for block: B:801:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:802:0x08d7  */
    /* JADX WARN: Removed duplicated region for block: B:806:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:809:0x08e9  */
    /* JADX WARN: Removed duplicated region for block: B:812:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:932:0x0b8c  */
    /* JADX WARN: Removed duplicated region for block: B:962:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4, types: [c65.b] */
    /* JADX WARN: Type inference failed for: r20v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(java.util.Map r52, java.lang.String r53, uz4.i r54, boolean r55, java.lang.String r56, java.lang.String r57, nx4.c r58, long r59, long r61, java.lang.String r63, com.tencent.mm.storage.i8 r64, java.lang.String r65, java.lang.String r66, int r67) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3045
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uz4.f0.f(java.util.Map, java.lang.String, uz4.i, boolean, java.lang.String, java.lang.String, nx4.c, long, long, java.lang.String, com.tencent.mm.storage.i8, java.lang.String, java.lang.String, int):void");
    }
}

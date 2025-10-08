package com.tencent.mm.mj_template.report;

import android.content.Intent;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import com.tencent.mm.sdk.platformtools.m2;
import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.i;
import org.json.JSONException;
import org.json.JSONObject;
import qs0.a;
import qs0.b;
import qs0.c;
import qs0.d;
import qs0.e;
import qs0.f;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\b\u0010\u0004\u001a\u00020\u0002H\u0007\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/mj_template/report/MaasPageFinderReporter;", "Landroidx/lifecycle/x;", "Loh5/f0;", "onResume", "onPause", "", "sessionId", "", "currentCommentScene", "eid", "Landroid/content/Intent;", "intent", "<init>", "(Ljava/lang/String;ILjava/lang/String;Landroid/content/Intent;)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class MaasPageFinderReporter implements x {

    /* renamed from: d */
    public final String f65699d;

    /* renamed from: e */
    public final int f65700e;

    /* renamed from: f */
    public final String f65701f;

    /* renamed from: g */
    public final g f65702g;

    /* renamed from: h */
    public final g f65703h;

    /* renamed from: i */
    public final g f65704i;

    /* renamed from: m */
    public final g f65705m;

    /* renamed from: n */
    public final g f65706n;

    /* renamed from: o */
    public final JSONObject f65707o;

    /* renamed from: p */
    public long f65708p;

    /* renamed from: q */
    public final g f65709q;

    /* renamed from: r */
    public String f65710r;

    public MaasPageFinderReporter(String sessionId, int i16, String eid, Intent intent) {
        o.g(sessionId, "sessionId");
        o.g(eid, "eid");
        o.g(intent, "intent");
        this.f65699d = sessionId;
        this.f65700e = i16;
        this.f65701f = eid;
        this.f65702g = h.a(new b(intent));
        this.f65703h = h.a(new d(intent));
        this.f65704i = h.a(new a(intent));
        this.f65705m = h.a(new c(intent));
        this.f65706n = h.b(i.f319905f, new e(intent));
        this.f65707o = new JSONObject();
        this.f65709q = h.a(new f(intent));
        this.f65710r = "";
    }

    public final void a(String key, long j16) throws JSONException {
        o.g(key, "key");
        JSONObject jSONObject = this.f65707o;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j16);
        if (bigIntegerValueOf.signum() < 0) {
            bigIntegerValueOf = bigIntegerValueOf.add(BigInteger.ONE.shiftLeft(64));
        }
        String string = bigIntegerValueOf.toString();
        o.f(string, "toString(...)");
        jSONObject.put(key, string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.report.MaasPageFinderReporter.b(boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x003a  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.String r11, boolean r12, java.lang.String r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.report.MaasPageFinderReporter.c(java.lang.String, boolean, java.lang.String):void");
    }

    public final void d(String templateId, String eid) throws JSONException {
        o.g(templateId, "templateId");
        o.g(eid, "eid");
        c(templateId, true, eid);
        this.f65710r = templateId;
    }

    @l0(m.ON_PAUSE)
    public final void onPause() throws JSONException {
        m2.j("MaasPageFinderReporter", "onPause", null);
        b(false);
    }

    @l0(m.ON_RESUME)
    public final void onResume() throws JSONException {
        m2.j("MaasPageFinderReporter", "onResume", null);
        b(true);
    }

    public /* synthetic */ MaasPageFinderReporter(String str, int i16, String str2, Intent intent, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? "" : str, (i17 & 2) != 0 ? 0 : i16, str2, (i17 & 8) != 0 ? new Intent() : intent);
    }
}

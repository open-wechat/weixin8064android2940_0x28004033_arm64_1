package ki4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ji4.m0;
import mh4.z0;
import org.json.JSONArray;
import org.json.JSONObject;
import sb0.g2;

/* loaded from: classes9.dex */
public final class h implements fi4.e {

    /* renamed from: a */
    public final y f290384a;

    /* renamed from: b */
    public final i f290385b;

    /* renamed from: c */
    public final String f290386c;

    /* renamed from: d */
    public final List f290387d;

    /* renamed from: e */
    public boolean f290388e;

    /* renamed from: f */
    public final int f290389f;

    /* renamed from: g */
    public final int f290390g;

    /* renamed from: h */
    public boolean f290391h;

    /* renamed from: i */
    public boolean f290392i;

    /* renamed from: j */
    public boolean f290393j;

    /* renamed from: k */
    public final String f290394k;

    /* renamed from: l */
    public int f290395l;

    /* renamed from: m */
    public JSONObject f290396m;

    /* renamed from: n */
    public JSONArray f290397n;

    /* JADX WARN: Removed duplicated region for block: B:181:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public h(ki4.y r25, android.content.Context r26, ki4.i r27) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 978
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ki4.h.<init>(ki4.y, android.content.Context, ki4.i):void");
    }

    @Override // fi4.c
    public void a() {
        Iterator it = ((ArrayList) this.f290387d).iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            gi4.k kVar2 = kVar.f290407a.f229610b;
            hi4.c cVarA = kVar.a(hi4.d.f262000e);
            kVar2.getClass();
            cVarA.toString();
            kVar2.b(cVarA);
        }
    }

    @Override // fi4.c
    public void c(int i16) {
        this.f290395l = i16;
        int i17 = 0;
        for (Object obj : this.f290387d) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            ((k) obj).f290423q = i18;
            i17 = i18;
        }
    }

    public void d(boolean z16) {
        y yVar = this.f290384a;
        if (z16) {
            List list = this.f290387d;
            ((ArrayList) list).clear();
            this.f290397n = new JSONArray();
            this.f290396m = new JSONObject();
            this.f290391h = ((ArrayList) list).isEmpty();
            g();
            h(false);
            String str = yVar.f229609a;
            String str2 = this.f290394k;
            hi4.f fVar = hi4.f.f262025f;
            hi4.g[] gVarArr = hi4.g.f262029d;
            yVar.f229610b.c(new hi4.e(str, null, str2, 0, 101, fVar, 0L, "6", f().a(), "", 0, null, 0, 7242, null));
        }
        yVar.f229610b.c(e(z16 ? hi4.d.f262007o : hi4.d.f262008p, "\u6e05\u7a7a"));
    }

    public final hi4.c e(hi4.d dVar, String str) throws UnsupportedEncodingException {
        JSONObject jSONObject;
        y yVar = this.f290384a;
        ci4.i iVar = yVar.f290471c;
        if (iVar == null || (jSONObject = ((ci4.p) iVar).v()) == null) {
            jSONObject = new JSONObject();
        }
        String strB = r0.b(str, ProtocolPackage.ServerEncoding);
        String str2 = yVar.f229609a;
        String str3 = this.f290394k;
        String strA = f().a();
        String str4 = "0|0|" + strB + '|' + strB + "|1||||title|0";
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return new hi4.c(str2, null, str3, 0L, dVar, strA, str4, 0, 0, null, 0, 3, 0, 0, string, 6026, null);
    }

    public hi4.h f() {
        return new hi4.h(this.f290395l, this.f290386c, 1);
    }

    public final void g() {
        JSONArray jSONArray = this.f290397n;
        if (jSONArray != null) {
            m2.j("[FTSNativeGlobalTeach] FTSGlobalTeachDataMgr", "saveHistoryList: " + jSONArray, null);
            ((g2) ((z0) n0.c(z0.class))).aa().A("websearch:history0", jSONArray.toString());
        }
        JSONObject jSONObject = this.f290396m;
        if (jSONObject == null) {
            return;
        }
        m2.j("[FTSNativeGlobalTeach] FTSGlobalTeachDataMgr", "saveLocalAccountMap: " + jSONObject, null);
        ((g2) ((z0) n0.c(z0.class))).aa().A("FTSBizClickFlow", jSONObject.toString());
    }

    @Override // fi4.d
    public String getTitle() {
        return this.f290386c;
    }

    public void h(boolean z16) {
        boolean z17 = this.f290393j;
        this.f290393j = z16;
        if (z17 != z16) {
            m0 m0Var = (m0) this.f290385b;
            if (z16) {
                m0Var.getClass();
            } else {
                m0Var.f280292a.f290476c = false;
            }
        }
    }

    @Override // gi4.g
    public String v() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f290386c);
        sb6.append('-');
        sb6.append(this.f290392i);
        sb6.append('-');
        sb6.append(((ArrayList) this.f290387d).size() > this.f290389f);
        sb6.append('-');
        sb6.append(this.f290393j);
        sb6.append('-');
        sb6.append(this.f290391h);
        sb6.append('-');
        sb6.append(this.f290394k);
        return sb6.toString();
    }

    @Override // gi4.g
    public void w() {
        String str;
        if (this.f290391h) {
            return;
        }
        List list = this.f290387d;
        if (((ArrayList) list).isEmpty()) {
            return;
        }
        boolean z16 = ((ArrayList) list).size() > this.f290389f;
        y yVar = this.f290384a;
        if (z16 && !this.f290392i) {
            String str2 = yVar.f229609a;
            String str3 = this.f290394k;
            hi4.f fVar = hi4.f.f262024e;
            if (this.f290393j) {
                hi4.g[] gVarArr = hi4.g.f262029d;
                str = "8";
            } else {
                hi4.g[] gVarArr2 = hi4.g.f262029d;
                str = "7";
            }
            yVar.f229610b.d("his-title-unfold-btn-" + this.f290393j, new hi4.e(str2, null, str3, 0, 101, fVar, 0L, str, f().a(), "", 0, null, 0, 7242, null));
        }
        if (this.f290392i) {
            String str4 = yVar.f229609a;
            String str5 = this.f290394k;
            hi4.f fVar2 = hi4.f.f262024e;
            hi4.g[] gVarArr3 = hi4.g.f262029d;
            hi4.e eVar = new hi4.e(str4, null, str5, 0, 101, fVar2, 0L, "6#5", f().a(), "", 0, null, 0, 7242, null);
            gi4.k kVar = yVar.f229610b;
            kVar.d("his-title-clear-btn", eVar);
            StringBuilder sb6 = new StringBuilder("his-title-clear-btn-");
            String str6 = this.f290394k;
            sb6.append(str6);
            String string = sb6.toString();
            hi4.d dVar = hi4.d.f262001f;
            kVar.d(string, e(dVar, "\u6e05\u7a7a"));
            kVar.d("his-title-hide-btn-" + str6, e(dVar, "\u4e0d\u518d\u5c55\u793a"));
        }
    }
}

package bu0;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.pigeon.biz.PersonalCenterJumpInfo;

/* loaded from: classes8.dex */
public final class v0 {

    /* renamed from: a */
    public static final v0 f17957a;

    /* renamed from: b */
    public static final com.tencent.wechat.iam.biz.u f17958b;

    /* renamed from: c */
    public static String f17959c;

    /* renamed from: d */
    public static com.tencent.wechat.mm.biz.b f17960d;

    static {
        v0 v0Var = new v0();
        f17957a = v0Var;
        com.tencent.wechat.iam.biz.u uVar = com.tencent.wechat.iam.biz.u.f203017b;
        f17958b = uVar;
        f17959c = "";
        uVar.g("BizPersonalCenterPluginAppHelper_LoginEventKey", new i0(v0Var));
        uVar.f("BizPersonalCenterPluginAppHelper_LogoutEventKey", new j0(v0Var));
    }

    public final void a(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        f17958b.b(new l0(callback));
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final j11.p0 b(java.util.List r21, long r22, org.json.JSONObject r24) throws org.json.JSONException {
        /*
            r20 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            if (r21 == 0) goto L11
            boolean r2 = r21.isEmpty()
            r3 = 1
            r2 = r2 ^ r3
            if (r2 != r3) goto L11
            goto L12
        L11:
            r3 = r1
        L12:
            if (r3 == 0) goto La8
            java.util.Iterator r2 = r21.iterator()
        L18:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto La8
            java.lang.Object r3 = r2.next()
            com.tencent.pigeon.biz.PersonalCenterJumpPhotoInfo r3 = (com.tencent.pigeon.biz.PersonalCenterJumpPhotoInfo) r3
            if (r3 == 0) goto L2b
            java.lang.String r4 = r3.getPath()
            goto L2c
        L2b:
            r4 = 0
        L2c:
            r7 = r4
            java.lang.String r4 = ""
            if (r3 == 0) goto L3a
            java.lang.String r5 = r3.getMimeType()
            if (r5 != 0) goto L38
            goto L3a
        L38:
            r6 = r5
            goto L3b
        L3a:
            r6 = r4
        L3b:
            r8 = 0
            if (r3 == 0) goto L4a
            java.lang.Long r5 = r3.getWidth()
            if (r5 == 0) goto L4a
            long r10 = r5.longValue()
            goto L4b
        L4a:
            r10 = r8
        L4b:
            if (r3 == 0) goto L57
            java.lang.Long r5 = r3.getHeight()
            if (r5 == 0) goto L57
            long r8 = r5.longValue()
        L57:
            if (r3 == 0) goto L65
            java.lang.Boolean r5 = r3.isLivePhoto()
            if (r5 == 0) goto L65
            boolean r5 = r5.booleanValue()
            r12 = r5
            goto L66
        L65:
            r12 = r1
        L66:
            if (r3 == 0) goto L70
            java.lang.String r5 = r3.getLivePhotoVideoPath()
            if (r5 != 0) goto L6f
            goto L70
        L6f:
            r4 = r5
        L70:
            if (r7 == 0) goto L18
            vt0.v0 r15 = new vt0.v0
            int r10 = (int) r10
            int r9 = (int) r8
            r13 = 0
            if (r3 == 0) goto L85
            java.lang.Double r5 = r3.getLatitude()
            if (r5 == 0) goto L85
            double r16 = r5.doubleValue()
            goto L87
        L85:
            r16 = r13
        L87:
            if (r3 == 0) goto L93
            java.lang.Double r3 = r3.getLongitude()
            if (r3 == 0) goto L93
            double r13 = r3.doubleValue()
        L93:
            r18 = r13
            java.lang.String r14 = ""
            r13 = 0
            r3 = 0
            r5 = r15
            r8 = r10
            r10 = r12
            r11 = r4
            r12 = r14
            r4 = r15
            r15 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r18)
            r0.add(r4)
            goto L18
        La8:
            if (r24 != 0) goto Lb0
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            goto Lb2
        Lb0:
            r1 = r24
        Lb2:
            java.lang.String r2 = "personalCenterPicFromScene"
            r3 = r22
            int r3 = (int) r3
            r1.put(r2, r3)
            vt0.j r2 = new vt0.j
            r2.<init>(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: bu0.v0.b(java.util.List, long, org.json.JSONObject):j11.p0");
    }

    public final void c(Context context, String str) {
        if (str == null) {
            com.tencent.wechat.mm.biz.b bVar = f17960d;
            str = bVar != null ? bVar.f203050f : null;
        }
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizPersonalCenterPluginAppHelper", "#openBusinessProfilePage userName null", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        intent.putExtra("Contact_IsBizAuthor", true);
        if (context == null) {
            context = a3.f181960a;
        }
        oq4.l.n(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, 213);
    }

    public final void d(Context context, PersonalCenterJumpInfo jumpInfo, j11.z0 z0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        a(new q0(jumpInfo, z0Var, context));
    }
}

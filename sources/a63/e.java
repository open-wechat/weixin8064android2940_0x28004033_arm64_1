package a63;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import bv4.n0;
import bv4.w;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import p53.h1;
import p53.i1;
import p53.j1;
import x90.x;

@cv4.b
/* loaded from: classes.dex */
public class e extends w implements j1 {

    /* renamed from: d */
    public final Map f1418d = new HashMap();

    /* renamed from: e */
    public final Map f1419e = new HashMap();

    /* renamed from: f */
    public final Map f1420f = new HashMap();

    /* renamed from: g */
    public final LinkedList f1421g = new LinkedList();

    public e() {
        new mn0.i(200);
        new mn0.i(500);
    }

    public final CharSequence aa(ArrayList arrayList) {
        CharSequence spannableString = new SpannableString("");
        if (arrayList == null) {
            return spannableString;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            spannableString = TextUtils.concat(spannableString, (CharSequence) it.next());
        }
        return spannableString;
    }

    public CharSequence da(String str, Bundle bundle) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.SysMsgTemplateImp", "hy: [digest] request translate content is null!", null);
            return null;
        }
        Map mapC = da.c(str, "sysmsg", null);
        if (mapC == null) {
            m2.j("MicroMsg.SysMsgTemplateImp", "hy: [digest] not retrieved sysmsg from new xml!", null);
            return null;
        }
        String str2 = (String) mapC.get(".sysmsg.$type");
        if (!x8.K0(str2) && "sysmsgtemplate".equals(str2)) {
            return sa(mapC, bundle, null, 1, null);
        }
        m2.s("MicroMsg.SysMsgTemplateImp", "hy: [digest] not acceptable sysmsg: %s", str2);
        return null;
    }

    public final boolean fa(String str) {
        return "link_profile".equals(str) || "link_revoke".equals(str) || "link_revoke_qrcode".equals(str) || "link_plain".equals(str) || "link_view_wxapp".equals(str) || "link_succeed_contact".equals(str) || "link_jump_chat".equals(str) || "link_admin_explain".equals(str) || "new_link_succeed_contact".equals(str) || "link_live".equals(str) || "link_url".equals(str) || "comment_link_profile".equals(str) || "link_revoke_unbindapp".equals(str) || "link_massend_url".equals(str) || "link_recommend_remark_open_image".equals(str) || "link_recommend_remark_url".equals(str) || "link_auto_translation_url".equals(str) || "link_unavailable_tips_url".equals(str) || "link_ecs_gift".equals(str) || "link_ecs_jump_info".equals(str) || "link_ecs_img".equals(str) || "link_history".equals(str);
    }

    public void ga(final String str, final Map map, final Bundle bundle, final WeakReference weakReference, final WeakReference weakReference2) {
        try {
            String string = bundle.getString("template_type");
            HashSet hashSet = (HashSet) ((HashMap) this.f1420f).get(string);
            if (hashSet != null) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((i1) it.next()).getClass();
                }
            }
            zq.g.c(h1.class, string, new zq.o() { // from class: a63.e$$b
                @Override // zq.o
                public final boolean a(zq.n nVar) {
                    ((h1) nVar).Nd(str, map, bundle, weakReference, weakReference2);
                    return false;
                }
            });
        } catch (Exception e16) {
            m2.n("MicroMsg.SysMsgTemplateImp", e16, "", new Object[0]);
        }
    }

    public final CharSequence ma(String str, Map map) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(".$hidden");
        if (x8.O((String) map.get(sb6.toString()), 0) == 1) {
            return new SpannableString("");
        }
        String str2 = (String) map.get(str + ".plain");
        x xVar = (x) n0.c(x.class);
        Context context = a3.f181960a;
        String str3 = str2 != null ? str2 : "";
        ((w90.e) xVar).getClass();
        return new SpannableString(a0.i(context, str3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:429:0x02a5  */
    /* JADX WARN: Type inference failed for: r12v20, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r4v11, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r5v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.CharSequence sa(java.util.Map r31, android.os.Bundle r32, java.lang.ref.WeakReference r33, int r34, java.lang.ref.WeakReference r35) throws android.content.res.Resources.NotFoundException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 1805
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a63.e.sa(java.util.Map, android.os.Bundle, java.lang.ref.WeakReference, int, java.lang.ref.WeakReference):java.lang.CharSequence");
    }
}

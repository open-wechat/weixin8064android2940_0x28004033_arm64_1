package jz4;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Map;
import x90.x;

/* loaded from: classes.dex */
public class e extends a63.n {
    public static void e(e eVar, Context context, String str, String str2, String str3, long j16, String str4) {
        eVar.getClass();
        if (context == null || x8.K0(str)) {
            return;
        }
        g0.INSTANCE.c(14516, 1, 0, 0, 0);
        Intent intentPutExtra = new Intent().putExtra("Contact_User", str);
        intentPutExtra.putExtra("Contact_ChatRoomId", str2);
        intentPutExtra.putExtra("AntispamTicket", str3);
        intentPutExtra.putExtra("room_name", str2);
        intentPutExtra.putExtra("Contact_Scene", 14);
        intentPutExtra.putExtra("key_msg_id", j16);
        intentPutExtra.putExtra("key_msg_talker", str4);
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intentPutExtra, null);
    }

    @Override // a63.n
    public String a() {
        return "link_profile";
    }

    @Override // a63.n
    public CharSequence b(Map map, String str, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str2 = (String) map.get(str + ".separator");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "\u3001";
        }
        String str3 = str2;
        int i16 = 0;
        while (true) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(".memberlist.member");
            sb6.append(i16 != 0 ? Integer.valueOf(i16) : "");
            String string = sb6.toString();
            if (map.get(string) == null) {
                return spannableStringBuilder;
            }
            if (i16 != 0) {
                spannableStringBuilder.append((CharSequence) str3);
            }
            String str4 = (String) map.get(string + ".username");
            String str5 = (String) map.get(string + ".nickname");
            String str6 = (String) map.get(string + ".antispam_ticket");
            if (x8.K0(str4) || x8.K0(str5)) {
                m2.s("MicroMsg.SysMsgHandlerProfile", "hy: can not resolve username or nickname", null);
            } else {
                x xVar = (x) n0.c(x.class);
                Context context = a3.f181960a;
                ((w90.e) xVar).getClass();
                SpannableString spannableStringI = a0.i(context, str5);
                spannableStringI.setSpan(new d(this, 1, null, map, bundle, weakReference, weakReference2, str4, str6), 0, str5.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableStringI);
            }
            i16++;
        }
    }
}

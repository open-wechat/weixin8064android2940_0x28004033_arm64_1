package vz0;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.x00;
import r53.i3;
import rg0.j1;
import vr.v1;

/* loaded from: classes7.dex */
public final class e implements d {

    /* renamed from: a, reason: collision with root package name */
    public final int f387232a;

    /* renamed from: b, reason: collision with root package name */
    public final String f387233b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f387234c;

    public e(int i16, String str, Uri uri) {
        this.f387232a = i16;
        this.f387233b = str;
        this.f387234c = uri;
    }

    @Override // vz0.d
    public int a(Context context) {
        String string;
        String string2;
        if (context == null) {
            m2.e("MicroMsg.ProcessorToChattingOrTimeLineByPhone", "null context", null);
            return 1;
        }
        if (!j1.b().n() || rg0.m.s()) {
            return 3;
        }
        if (x8.K0((String) j1.u().d().l(6, ""))) {
            return 2;
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        if (!pp4.u.d(context, "android.permission.READ_CONTACTS", true)) {
            m2.e("MicroMsg.ProcessorToChattingOrTimeLineByPhone", "no contacts permission", null);
            return 1;
        }
        if (this.f387234c == null) {
            String str = this.f387233b;
            if (!x8.K0(str)) {
                return b(context, rj.k.g(qo4.b.a(str).getBytes()), null, null);
            }
            m2.e("MicroMsg.ProcessorToChattingOrTimeLineByPhone", "uri is null and the phone num is null", null);
            return 1;
        }
        Cursor cursorQuery = context.getContentResolver().query(this.f387234c, new String[]{"contact_id", "_id", "data4"}, null, null, null);
        if (cursorQuery == null) {
            m2.e("MicroMsg.ProcessorToChattingOrTimeLineByPhone", "query database err", null);
            return 1;
        }
        if (!cursorQuery.moveToFirst()) {
            m2.e("MicroMsg.ProcessorToChattingOrTimeLineByPhone", "query database err, move to first fail", null);
            return 1;
        }
        int columnIndex = cursorQuery.getColumnIndex("data4");
        if (columnIndex == -1) {
            m2.e("MicroMsg.ProcessorToChattingOrTimeLineByPhone", "no data4 segment exist", null);
            return 1;
        }
        try {
            try {
                string2 = cursorQuery.getString(columnIndex);
                try {
                    int columnIndex2 = cursorQuery.getColumnIndex("contact_id");
                    string = columnIndex2 >= 0 ? cursorQuery.getString(columnIndex2) : "";
                    try {
                        int columnIndex3 = cursorQuery.getColumnIndex("_id");
                        String string3 = columnIndex3 >= 0 ? cursorQuery.getString(columnIndex3) : "";
                        cursorQuery.close();
                        if (!x8.K0(string2)) {
                            return b(context, string2, string3, string);
                        }
                        m2.e("MicroMsg.ProcessorToChattingOrTimeLineByPhone", "null friendmobile", null);
                        return 1;
                    } catch (Exception e16) {
                        e = e16;
                        m2.e("MicroMsg.ProcessorToChattingOrTimeLineByPhone", "match error, %s\n%s", e.getMessage(), c4.c(e));
                        m2.e("MicroMsg.ProcessorToChattingOrTimeLineByPhone", "result friendMobileMd5 %s contact_id %s data_id %s", string2, string, "");
                        return 1;
                    }
                } catch (Exception e17) {
                    e = e17;
                    string = "";
                }
            } finally {
                cursorQuery.close();
            }
        } catch (Exception e18) {
            e = e18;
            string = "";
            string2 = string;
        }
    }

    public final int b(Context context, String str, String str2, String str3) {
        rz0.a aVarH = nz0.k.aa().h(str);
        if (context == null) {
            m2.e("MicroMsg.ProcessorToChattingOrTimeLineByPhone", "null context", null);
            return 1;
        }
        if (aVarH == null) {
            m2.e("MicroMsg.ProcessorToChattingOrTimeLineByPhone", "this user is not my friend", null);
            return 1;
        }
        String strI = aVarH.i();
        if (x8.K0(strI)) {
            m2.e("MicroMsg.ProcessorToChattingOrTimeLineByPhone", "get username failed, phonenum md5 is " + str, null);
            return 1;
        }
        if (((u1) ((i3) j1.s(i3.class))).fa().h(strI)) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            int i16 = this.f387232a;
            g0Var.c(11157, Integer.valueOf(i16));
            if (i16 == 1) {
                Intent intent = new Intent();
                intent.putExtra("Chat_User", strI);
                intent.putExtra("finish_direct", true);
                intent.addFlags(67108864);
                ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.h(intent, context);
                return 0;
            }
            if (i16 == 2) {
                Intent intent2 = new Intent();
                intent2.putExtra("sns_userName", strI);
                intent2.addFlags(67108864);
                intent2.putExtra("sns_adapter_type", 1);
                oq4.l.j(context, "sns", ".ui.SnsUserUI", intent2, null);
                return 0;
            }
            if (i16 == 3) {
                VoipEvent voipEvent = new VoipEvent();
                x00 x00Var = voipEvent.f52286g;
                x00Var.f214525b = 5;
                x00Var.f214528e = strI;
                x00Var.f214527d = context;
                x00Var.f214529f = 3;
                voipEvent.e();
                return 0;
            }
            if (i16 == 4) {
                VoipEvent voipEvent2 = new VoipEvent();
                x00 x00Var2 = voipEvent2.f52286g;
                x00Var2.f214525b = 5;
                x00Var2.f214528e = strI;
                x00Var2.f214527d = context;
                x00Var2.f214529f = 2;
                voipEvent2.e();
                return 0;
            }
        } else if (!x8.K0(str3) && !x8.K0(str2)) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            if (!pp4.u.d(context, "android.permission.READ_CONTACTS", true)) {
                m2.e("MicroMsg.ProcessorToChattingOrTimeLineByPhone", "no contact permission", null);
                return 1;
            }
            co.a.makeText(context, context.getString(R.string.bkn), 1).show();
            context.getContentResolver().delete(ContactsContract.Data.CONTENT_URI, "_id = ?", new String[]{str2});
            context.getContentResolver().delete(ContactsContract.RawContacts.CONTENT_URI, "contact_id = ? AND account_type = ?", new String[]{str3, "com.tencent.mm.account"});
        }
        return 1;
    }
}

package com.tencent.mm.plugin.ext.provider;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.ext.key.AESUtil;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.b9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.ba;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import oa.b;
import oq4.l;
import uy1.k;
import xo4.a;

/* loaded from: classes9.dex */
public class ExtControlProviderEntry extends ExtContentProviderBase {

    /* renamed from: s */
    public static final UriMatcher f94341s;

    /* renamed from: o */
    public final boolean f94342o;

    /* renamed from: p */
    public final String[] f94343p;

    /* renamed from: q */
    public int f94344q;

    /* renamed from: r */
    public Context f94345r;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f94341s = uriMatcher;
        uriMatcher.addURI(b9.a(), "view_profile", 2);
        uriMatcher.addURI(b9.a(), "to_chatting", 3);
        uriMatcher.addURI(b9.a(), "to_nearby", 4);
        uriMatcher.addURI(b9.a(), "sns_comment_detail", 5);
        uriMatcher.addURI(b9.a(), "share_time_line", 6);
    }

    public ExtControlProviderEntry() {
        this.f94342o = false;
        this.f94343p = null;
        this.f94344q = -1;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        d3 d3VarP;
        StringBuilder sb6 = new StringBuilder("ExtControlProviderEntry query() mIsLocalUsed :");
        boolean z16 = this.f94342o;
        sb6.append(z16);
        m2.j("MicroMsg.ExtControlEntryProvider", sb6.toString(), null);
        UriMatcher uriMatcher = f94341s;
        if (z16) {
            e(uri, this.f94345r, this.f94344q, this.f94343p);
            if (x8.K0(this.f94337g)) {
                m2.e("MicroMsg.ExtControlEntryProvider", "AppID == null", null);
                l(3, 7);
                return a.a(7);
            }
            if (x8.K0(d())) {
                m2.e("MicroMsg.ExtControlEntryProvider", "PkgName == null", null);
                l(3, 6);
                return a.a(6);
            }
            int iH = h();
            if (iH != 1) {
                m2.e("MicroMsg.ExtControlEntryProvider", "invalid appid ! return code = " + iH, null);
                l(2, iH);
                return a.a(iH);
            }
        } else {
            Context context = getContext();
            this.f94345r = context;
            f(uri, context, uriMatcher);
            if (uri == null) {
                k(3);
                return null;
            }
            if (x8.K0(this.f94337g) || x8.K0(d())) {
                k(3);
                return a.a(3);
            }
            if (!b()) {
                k(1);
                return this.f94334d;
            }
            if (!i(this.f94345r)) {
                m2.s("MicroMsg.ExtControlEntryProvider", "invalid appid ! return null", null);
                k(2);
                return null;
            }
        }
        String queryParameter = uri.getQueryParameter(b.SOURCE);
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (!z16) {
            this.f94344q = uriMatcher.match(uri);
        }
        int i16 = this.f94344q;
        if (i16 == 2) {
            if (strArr2 == null || strArr2.length <= 0) {
                m2.s("MicroMsg.ExtControlEntryProvider", "wrong args", null);
                k(3);
                return null;
            }
            String str3 = strArr2[0];
            if (str3 == null || str3.length() <= 0) {
                m2.s("MicroMsg.ExtControlEntryProvider", "contactId == null", null);
                k(3);
                return null;
            }
            try {
                d3 d3VarP2 = ((o3) n8.b().r()).p(AESUtil.a(str3));
                if (d3VarP2 == null || ((int) d3VarP2.f61774x2) <= 0 || this.f94345r == null) {
                    k(3);
                    return null;
                }
                Intent intent = new Intent();
                intent.addFlags(268435456);
                intent.putExtra("Contact_User", d3VarP2.h1());
                l.j(this.f94345r, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
                k(0);
                return a.a(1);
            } catch (Exception e16) {
                m2.s("MicroMsg.ExtControlEntryProvider", e16.getMessage(), null);
                m2.n("MicroMsg.ExtControlEntryProvider", e16, "", new Object[0]);
                k(3);
                return null;
            }
        }
        if (i16 == 3) {
            m2.j("MicroMsg.ExtControlEntryProvider", "toChattingUI", null);
            if (strArr2 == null || strArr2.length <= 0) {
                m2.s("MicroMsg.ExtControlEntryProvider", "wrong args", null);
                l(3, 3601);
                return a.a(3601);
            }
            if (x8.K0(queryParameter)) {
                m2.s("MicroMsg.ExtControlEntryProvider", "callSource == null", null);
                l(3, 3602);
                return a.a(3602);
            }
            String str4 = strArr2[0];
            if (str4 == null || str4.length() <= 0) {
                m2.s("MicroMsg.ExtControlEntryProvider", "contactId == null", null);
                l(3, 3603);
                return a.a(3603);
            }
            try {
                if (queryParameter.equalsIgnoreCase("openapi")) {
                    ba baVarG0 = k.ya().G0(str4);
                    if (baVarG0 != null && !x8.K0(baVarG0.field_openId) && !x8.K0(baVarG0.field_username)) {
                        d3VarP = ((o3) n8.b().r()).n(baVarG0.field_username, true);
                    }
                    m2.e("MicroMsg.ExtControlEntryProvider", "openidInApp is null", null);
                    l(3, 3604);
                    return a.a(3604);
                }
                d3VarP = ((o3) n8.b().r()).p(AESUtil.a(str4));
                if (d3VarP == null || ((int) d3VarP.f61774x2) <= 0 || this.f94345r == null) {
                    m2.e("MicroMsg.ExtControlEntryProvider", "wrong args ct", null);
                    l(3, 3605);
                    return a.a(3605);
                }
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(a3.f181961b, "com.tencent.mm.ui.chatting.ChattingUI"));
                intent2.putExtra("Chat_User", d3VarP.h1());
                intent2.putExtra("finish_direct", true);
                intent2.addFlags(268435456);
                intent2.addFlags(67108864);
                Context context2 = this.f94345r;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/ext/provider/ExtControlProviderEntry", "toChattingUI", "([Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context2, "com/tencent/mm/plugin/ext/provider/ExtControlProviderEntry", "toChattingUI", "([Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                j(4, 0, 1);
                return a.a(1);
            } catch (Exception e17) {
                m2.s("MicroMsg.ExtControlEntryProvider", e17.getMessage(), null);
                m2.n("MicroMsg.ExtControlEntryProvider", e17, "", new Object[0]);
                j(5, 4, 12);
                return a.a(12);
            }
        }
        if (i16 == 4) {
            if (this.f94345r == null) {
                k(4);
                return null;
            }
            Intent intent3 = new Intent();
            intent3.setComponent(new ComponentName(a3.f181961b, "com.tencent.mm.plugin.nearby.ui.NearbyFriendsUI"));
            intent3.addFlags(268435456);
            Context context3 = this.f94345r;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent3);
            Collections.reverse(arrayList2);
            ie0.a.d(context3, arrayList2.toArray(), "com/tencent/mm/plugin/ext/provider/ExtControlProviderEntry", "toNearBy", "()Landroid/database/Cursor;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context3.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context3, "com/tencent/mm/plugin/ext/provider/ExtControlProviderEntry", "toNearBy", "()Landroid/database/Cursor;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            k(0);
            return a.a(1);
        }
        if (i16 != 5) {
            if (i16 != 6) {
                l(3, 15);
                return null;
            }
            if (strArr2 == null || strArr2.length <= 0) {
                m2.s("MicroMsg.ExtControlEntryProvider", "wrong args", null);
                k(3);
                return null;
            }
            if (this.f94345r == null) {
                k(4);
                return null;
            }
            Intent intent4 = new Intent();
            intent4.setComponent(new ComponentName(a3.f181961b, "com.tencent.mm.ui.tools.ShareToTimeLineUI"));
            intent4.setAction("android.intent.action.SEND");
            intent4.addCategory("android.intent.category.DEFAULT");
            intent4.addFlags(268435456);
            String str5 = strArr2[1];
            intent4.putExtra("android.intent.extra.TEXT", str5 != null ? str5 : "");
            String str6 = strArr2[0];
            if (str6 != null && str6.trim().length() > 0) {
                intent4.putExtra("android.intent.extra.STREAM", Uri.parse(strArr2[0]));
            }
            intent4.putExtra("Ksnsupload_empty_img", true);
            intent4.setType("image/*");
            Context context4 = this.f94345r;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent4);
            Collections.reverse(arrayList3);
            ie0.a.d(context4, arrayList3.toArray(), "com/tencent/mm/plugin/ext/provider/ExtControlProviderEntry", "toShareTimeLine", "([Ljava/lang/String;)Landroid/database/Cursor;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context4.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(context4, "com/tencent/mm/plugin/ext/provider/ExtControlProviderEntry", "toShareTimeLine", "([Ljava/lang/String;)Landroid/database/Cursor;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            k(0);
            return a.a(1);
        }
        if (strArr2 == null || strArr2.length <= 0) {
            m2.s("MicroMsg.ExtControlEntryProvider", "wrong args", null);
            k(3);
            return null;
        }
        String str7 = strArr2[0];
        if (str7 == null || str7.length() <= 0) {
            m2.s("MicroMsg.ExtControlEntryProvider", "wrong args", null);
            k(3);
            return null;
        }
        try {
            long jA = AESUtil.a(str7);
            if (jA <= 0) {
                k(3);
                return null;
            }
            if (this.f94345r == null) {
                k(4);
                return null;
            }
            Intent intent5 = new Intent();
            intent5.setComponent(new ComponentName(a3.f181961b, "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI"));
            intent5.putExtra("INTENT_SNS_LOCAL_ID", (int) jA);
            intent5.addCategory("android.intent.category.DEFAULT");
            intent5.addFlags(268435456);
            Context context5 = this.f94345r;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(intent5);
            Collections.reverse(arrayList4);
            ie0.a.d(context5, arrayList4.toArray(), "com/tencent/mm/plugin/ext/provider/ExtControlProviderEntry", "toSnsCommentDetail", "([Ljava/lang/String;)Landroid/database/Cursor;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context5.startActivity((Intent) arrayList4.get(0));
            ie0.a.f(context5, "com/tencent/mm/plugin/ext/provider/ExtControlProviderEntry", "toSnsCommentDetail", "([Ljava/lang/String;)Landroid/database/Cursor;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            k(0);
            return a.a(1);
        } catch (Exception e18) {
            m2.s("MicroMsg.ExtControlEntryProvider", e18.getMessage(), null);
            m2.n("MicroMsg.ExtControlEntryProvider", e18, "", new Object[0]);
            k(3);
            return null;
        }
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public ExtControlProviderEntry(String[] strArr, int i16, Context context) {
        this.f94342o = false;
        this.f94343p = null;
        this.f94342o = true;
        this.f94343p = strArr;
        this.f94344q = i16;
        this.f94345r = context;
    }
}

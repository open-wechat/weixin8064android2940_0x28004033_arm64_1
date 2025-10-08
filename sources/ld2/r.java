package ld2;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.Scopes;
import dz0.na;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f297773a = new r();

    public final void a(Context context, JSONObject necessaryParams) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(necessaryParams, "necessaryParams");
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
        }
        String string = necessaryParams.has("bizUsername") ? necessaryParams.getString("bizUsername") : null;
        try {
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
        }
        String string2 = necessaryParams.has("nickname") ? necessaryParams.getString("nickname") : null;
        Intent intent = new Intent();
        intent.putExtra("Contact_User", string);
        intent.putExtra("Contact_Nick", string2);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public final void b(Context context, JSONObject necessaryParams) {
        boolean z16;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(necessaryParams, "necessaryParams");
        try {
            z16 = true;
            if (!necessaryParams.has("cardId")) {
                z16 = false;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
        }
        String string = z16 ? necessaryParams.getString("cardId") : null;
        Intent intent = new Intent(context, (Class<?>) com.tencent.mm.ui.m2.class);
        intent.putExtra("key_card_id", string);
        intent.putExtra("key_card_ext", "");
        oq4.l.j(context, "card", ".ui.CardDetailUI", intent, null);
    }

    public final void c(Context context, JSONObject necessaryParams) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(necessaryParams, "necessaryParams");
        String string = null;
        try {
            if (necessaryParams.has("topic")) {
                string = necessaryParams.getString("topic");
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
        }
        Intent intent = new Intent();
        intent.putExtra("key_topic_type", 1);
        intent.putExtra("key_topic_title", string);
        ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).jh(context, intent);
    }
}

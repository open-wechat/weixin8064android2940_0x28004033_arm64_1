package rj2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderContact;
import oh5.f0;
import wq4.sw0;

/* loaded from: classes2.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f346598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f346599e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f346600f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Intent intent, Context context, int i16) {
        super(1);
        this.f346598d = intent;
        this.f346599e = context;
        this.f346600f = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f0 f0Var;
        String username;
        String nickname;
        String headUrl;
        sw0 sw0Var = (sw0) obj;
        t tVar = t.f346601a;
        f0 f0Var2 = f0.f319900a;
        int i16 = this.f346600f;
        Context context = this.f346599e;
        Intent intent = this.f346598d;
        if (sw0Var != null) {
            FinderContact finderContact = (FinderContact) sw0Var.getCustom(1);
            intent.putExtra("key_topic_id", sw0Var.getLong(0));
            intent.putExtra("key_activity_type", 101);
            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            intent.putExtra("key_user_name", username);
            if (finderContact == null || (nickname = finderContact.getNickname()) == null) {
                nickname = "";
            }
            intent.putExtra("key_nick_name", nickname);
            if (finderContact == null || (headUrl = finderContact.getHeadUrl()) == null) {
                headUrl = "";
            }
            intent.putExtra("key_avatar_url", headUrl);
            String string = sw0Var.getString(5);
            if (string == null) {
                string = "";
            }
            intent.putExtra("key_cover_url", string);
            intent.putExtra("key_activity_display_mask", sw0Var.getLong(17));
            String string2 = sw0Var.getString(2);
            if (string2 == null) {
                string2 = "";
            }
            intent.putExtra("key_activity_name", string2);
            String string3 = sw0Var.getString(3);
            intent.putExtra("key_activity_desc", string3 != null ? string3 : "");
            intent.putExtra("key_activity_end_time", sw0Var.getLong(13));
            intent.putExtra("saveActivity", true);
            tVar.d(intent, context, i16);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            tVar.d(intent, context, i16);
        }
        return f0Var2;
    }
}

package xq0;

import android.os.Bundle;
import com.tencent.mm.protocal.protobuf.FinderContact;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.oh0;
import wq4.sw0;

/* loaded from: classes9.dex */
public final class n5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426578d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh0 f426579e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(oh0 oh0Var, Continuation continuation) {
        super(2, continuation);
        this.f426579e = oh0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n5(this.f426579e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String username;
        String nickname;
        String headUrl;
        String nickname2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426578d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            oh0 oh0Var = this.f426579e;
            String event_name = oh0Var.f406563e;
            kotlin.jvm.internal.o.f(event_name, "event_name");
            String creator_nickname = oh0Var.f406562d;
            kotlin.jvm.internal.o.f(creator_nickname, "creator_nickname");
            this.f426578d = 1;
            obj = kotlinx.coroutines.l.g(kotlinx.coroutines.p1.f293216c, new vj2.v(creator_nickname, event_name, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        sw0 sw0Var = (sw0) obj;
        if (sw0Var != null) {
            FinderContact finderContact = (FinderContact) sw0Var.getCustom(1);
            Bundle bundle = gi3.e.f247261c.f247263b;
            bundle.putLong("key_topic_id", sw0Var.getLong(0));
            bundle.putInt("key_activity_type", 102);
            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            bundle.putString("key_user_name", username);
            if (finderContact == null || (nickname = finderContact.getNickname()) == null) {
                nickname = "";
            }
            bundle.putString("key_nick_name", nickname);
            if (finderContact == null || (headUrl = finderContact.getHeadUrl()) == null) {
                headUrl = "";
            }
            bundle.putString("key_avatar_url", headUrl);
            String string = sw0Var.getString(5);
            if (string == null) {
                string = "";
            }
            bundle.putString("key_cover_url", string);
            bundle.putLong("key_activity_display_mask", sw0Var.getLong(17));
            String string2 = sw0Var.getString(2);
            if (string2 == null) {
                string2 = "";
            }
            bundle.putString("key_activity_name", string2);
            String string3 = sw0Var.getString(3);
            if (string3 == null) {
                string3 = "";
            }
            bundle.putString("key_activity_desc", string3);
            bundle.putLong("key_activity_end_time", sw0Var.getLong(13));
            bundle.putBoolean("saveActivity", true);
            if (finderContact == null || (nickname2 = finderContact.getNickname()) == null) {
                nickname2 = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", "eventInfo nickname = ".concat(nickname2), null);
            String string4 = sw0Var.getString(2);
            if (string4 == null) {
                string4 = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", "eventInfo eventname = ".concat(string4), null);
            String string5 = sw0Var.getString(3);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", "eventInfo description = ".concat(string5 != null ? string5 : ""), null);
        }
        return oh5.f0.f319900a;
    }
}

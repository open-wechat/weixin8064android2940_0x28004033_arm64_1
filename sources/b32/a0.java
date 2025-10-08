package b32;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import pp2.f5;
import wq4.mj;

/* loaded from: classes2.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f11523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f11524e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11525f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Intent f11526g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f11527h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(long j16, String str, int i16, Intent intent, Context context) {
        super(0);
        this.f11523d = j16;
        this.f11524e = str;
        this.f11525f = i16;
        this.f11526g = intent;
        this.f11527h = context;
    }

    @Override // di5.a
    public Object invoke() {
        mj mjVarB;
        String string;
        FinderObject finderObjectOg = ((w6) ((f5) bv4.n0.c(f5.class))).og(this.f11523d, this.f11524e, this.f11525f, "");
        Context context = this.f11527h;
        if (finderObjectOg == null) {
            m2.e("FinderRouterApi", "enterFinderProfileUI requestFinderObject null", null);
            ah0.v.V(new y(context));
        } else {
            String str = "";
            Intent intent = this.f11526g;
            if (intent != null) {
                String username = finderObjectOg.getUsername();
                if (username == null) {
                    username = "";
                }
                intent.putExtra("finder_username", username);
            }
            if (intent != null) {
                String username2 = finderObjectOg.getUsername();
                if (username2 == null) {
                    username2 = "";
                }
                intent.putExtra("key_finder_teen_mode_user_id", username2);
            }
            if (intent != null) {
                FinderContact contact = finderObjectOg.getContact();
                if (contact != null && (mjVarB = d.b(contact, false)) != null && (string = mjVarB.getString(0)) != null) {
                    str = string;
                }
                intent.putExtra("key_biz_username", str);
            }
            ah0.v.V(new z(context, intent));
        }
        return oh5.f0.f319900a;
    }
}

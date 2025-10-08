package de2;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.finder.assist.u8;
import com.tencent.mm.plugin.finder.assist.y8;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.aj1;
import wq4.ev0;
import wq4.yx3;
import zd2.q6;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f210517e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f210518f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f210519g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f210520h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ev0 f210521i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f210522m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f210523n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(k4 k4Var, boolean z16, int i16, boolean z17, String str, ev0 ev0Var, int i17, String str2) {
        super(0);
        this.f210516d = k4Var;
        this.f210517e = z16;
        this.f210518f = i16;
        this.f210519g = z17;
        this.f210520h = str;
        this.f210521i = ev0Var;
        this.f210522m = i17;
        this.f210523n = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        k4 k4Var = this.f210516d;
        String str = k4Var.f210430f;
        StringBuilder sb6 = new StringBuilder("createLive success:");
        boolean z16 = this.f210517e;
        sb6.append(z16);
        sb6.append(", errCode:");
        int i16 = this.f210518f;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (z16) {
            q6 q6Var = (q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) k4Var.f389186a.a(zd2.z0.class)).f444372s).getValue();
            if (q6Var.f444042o) {
                String str2 = q6Var.f444043p;
                ?? r86 = 0;
                r86 = 0;
                r86 = 0;
                r86 = 0;
                if ((str2 == null || str2.length() == 0) == false && q6Var.f444032e == 2) {
                    ArrayList arrayList = q6Var.f444034g;
                    if (arrayList.size() == 1 && kotlin.jvm.internal.o.b(ph5.n0.V(arrayList), q6Var.f444043p)) {
                        r86 = 1;
                    }
                }
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_START_ONLY_FROM_CHATROOM_VISIBLE_INT_SYNC, Integer.valueOf((int) r86));
                com.tencent.mm.sdk.platformtools.m2.j(q6Var.f444029b, "Tag LiveStartOnlyFromChatRoomVisible:" + ((boolean) r86), null);
            }
            b32.g gVar = b32.h.f11556a;
            b32.s1 s1VarB = gVar.b(((zd2.v0) k4Var.f389186a.a(zd2.v0.class)).f444185n);
            if (s1VarB != null) {
                s1VarB.field_liveRoomImg = ((zd2.v0) k4Var.f389186a.a(zd2.v0.class)).k4();
                gVar.j(s1VarB);
            }
            td2.a aVar = k4Var.f389172c;
            if (aVar != null) {
                aj0.c.e(aVar, aj0.b.C1, null, 2, null);
            }
            k4Var.L(1);
        } else if (this.f210519g) {
            Bundle bundle = new Bundle();
            bundle.putString("PARAM_FINDER_LIVE_USERNAME", TextUtils.isEmpty(((zd2.v0) k4Var.c(zd2.v0.class)).f444185n) ? ((zd2.v0) k4Var.c(zd2.v0.class)).f444185n : ((zd2.v0) k4Var.c(zd2.v0.class)).f444185n);
            bundle.putString("PARAM_FINDER_LIVE_FACE_VERIFY_URL", this.f210520h);
            aj1 aj1Var = (aj1) this.f210521i.getCustom(3);
            if (aj1Var != null) {
                bundle.putByteArray("PARAM_FINDER_LIVE_ERROR_PAGE", aj1Var.toByteArray());
            }
            td2.a aVar2 = k4Var.f389172c;
            if (aVar2 != null) {
                aVar2.statusChange(aj0.b.J2, bundle);
            }
            u8.c(u8.f97112a, y8.f97230v.f97187b, null, false, false, 14, null);
            k4Var.L(4);
        } else {
            u8 u8Var = u8.f97112a;
            String str3 = y8.f97229u.f97187b;
            yx3 yx3Var = new yx3();
            yx3Var.set(1, Integer.valueOf(i16));
            yx3Var.set(2, this.f210523n);
            u8.c(u8Var, str3, j42.b.a(yx3Var), false, true, 4, null);
            this.f210516d.z(this.f210522m, this.f210518f, this.f210523n, this.f210521i, null);
            k4Var.L(2);
        }
        return oh5.f0.f319900a;
    }
}

package pu2;

import com.tencent.mm.plugin.game.autogen.chatroom.AdminInfo;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f330746d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f330747e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AdminInfo f330748f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, AdminInfo adminInfo, Continuation continuation) {
        super(2, continuation);
        this.f330747e = str;
        this.f330748f = adminInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f330747e, this.f330748f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x017a A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pu2.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

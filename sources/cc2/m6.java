package cc2;

import java.util.HashMap;
import org.json.JSONException;
import wq4.i47;
import y62.nk;

/* loaded from: classes.dex */
public final class m6 extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final int f22442h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22443i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22442h = helper.T;
        this.f22443i = "";
    }

    public final boolean A() {
        d7 d7Var;
        nk nkVar;
        e8 e8Var = this.f209953a.f22525f;
        if (e8Var == null || (d7Var = e8Var.f22200a) == null || (nkVar = (nk) ((m8) d7Var).f22446a.controller(nk.class)) == null) {
            return false;
        }
        return nkVar.c4();
    }

    public final boolean B() {
        nk nkVarZ = z();
        if (nkVarZ != null) {
            return nkVarZ.D;
        }
        return false;
    }

    @Override // dc2.e
    public String g() {
        return this.f22443i;
    }

    @Override // dc2.e
    public boolean l() {
        nk nkVarZ = z();
        if (nkVarZ != null) {
            return nkVarZ.B;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d9  */
    @Override // dc2.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(cc2.p8 r17, tw4.g4 r18) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.m6.s(cc2.p8, tw4.g4):void");
    }

    @Override // dc2.g
    public int u() {
        return this.f22442h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        HashMap map = new HashMap();
        nk nkVar = (nk) p8Var.e(nk.class);
        map.put("friend_wx_username", nkVar != null ? nkVar.b4() : "");
        nk nkVar2 = (nk) p8Var.e(nk.class);
        map.put("style_type", String.valueOf((nkVar2 != null ? nkVar2.C : 0) + 1));
        c7.f22139a.c(7, !A() ? 2 : 8, map);
        nk nkVar3 = (nk) this.f209953a.e(nk.class);
        if (nkVar3 != null) {
            nk nkVarZ = z();
            nkVar3.g4(121, 30, Integer.valueOf(nkVarZ != null && !nkVarZ.c4() ? 1 : 2));
        }
        nk nkVarZ2 = z();
        if (nkVarZ2 != null) {
            nkVarZ2.e4(!A(), i47.MMFinderLiveLikeSource_ForwardRealnameLikeButton, false);
        }
    }

    public final nk z() {
        d7 d7Var;
        e8 e8Var = this.f209953a.f22525f;
        if (e8Var == null || (d7Var = e8Var.f22200a) == null) {
            return null;
        }
        return (nk) ((m8) d7Var).f22446a.controller(nk.class);
    }
}

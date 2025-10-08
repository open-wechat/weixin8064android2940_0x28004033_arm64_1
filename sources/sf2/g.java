package sf2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.pa;
import gl.dd;
import java.util.Iterator;

/* loaded from: classes2.dex */
public abstract class g implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final dd f355358d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f355359e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f355360f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f355361g;

    public g(dd mention) {
        kotlin.jvm.internal.o.g(mention, "mention");
        this.f355358d = mention;
    }

    public final String a() {
        dd ddVar = this.f355358d;
        String strQ4 = "";
        if (!ddVar.D0()) {
            String str = ddVar.field_username;
            String str2 = ddVar.field_nickname;
            if (!x8.K0(str)) {
                bv4.m mVarC = bv4.n0.c(pa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                strQ4 = pa.q4((pa) mVarC, str == null ? "" : str, str2 == null ? "" : str2, false, 4, null);
            } else if (str2 != null) {
                strQ4 = str2;
            }
            return strQ4;
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it = ddVar.field_aggregatedContacts.getList(0).iterator();
        while (it.hasNext()) {
            FinderContact finderContact = (FinderContact) it.next();
            String username = finderContact.getUsername();
            String nickname = finderContact.getNickname();
            if (!x8.K0(username)) {
                bv4.m mVarC2 = bv4.n0.c(pa.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                nickname = pa.q4((pa) mVarC2, username == null ? "" : username, nickname == null ? "" : nickname, false, 4, null);
            } else if (nickname == null) {
                nickname = "";
            }
            sb6.append(nickname);
            sb6.append("\uff0c");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        if (x8.K0(string)) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f355358d.field_id;
    }
}

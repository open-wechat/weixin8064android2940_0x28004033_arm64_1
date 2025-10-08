package v25;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.e2;
import fs2.k;
import fs2.q;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import s25.h;
import s25.j;
import t25.c;

/* loaded from: classes.dex */
public final class b implements c {

    /* renamed from: g */
    public static final a f377975g = new a(null);

    /* renamed from: a */
    public final e2 f377976a;

    /* renamed from: b */
    public final k f377977b;

    /* renamed from: c */
    public final q f377978c;

    /* renamed from: d */
    public final int f377979d;

    /* renamed from: e */
    public int f377980e;

    /* renamed from: f */
    public String f377981f;

    static {
        a3.f181960a.getResources().getDimensionPixelSize(R.dimen.cs);
    }

    public b(e2 chatroomMember, k kVar, q qVar, int i16, int i17, String compareContent, int i18, i iVar) {
        kVar = (i18 & 2) != 0 ? null : kVar;
        qVar = (i18 & 4) != 0 ? null : qVar;
        i16 = (i18 & 8) != 0 ? 0 : i16;
        i17 = (i18 & 16) != 0 ? 0 : i17;
        compareContent = (i18 & 32) != 0 ? "" : compareContent;
        o.g(chatroomMember, "chatroomMember");
        o.g(compareContent, "compareContent");
        this.f377976a = chatroomMember;
        this.f377977b = kVar;
        this.f377978c = qVar;
        this.f377979d = i16;
        this.f377980e = i17;
        this.f377981f = compareContent;
    }

    @Override // t25.c
    public boolean a(c other) {
        o.g(other, "other");
        if (!(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return o.b(this.f377976a, bVar.f377976a) && o.b(this.f377977b, bVar.f377977b) && o.b(this.f377978c, bVar.f377978c) && this.f377979d == bVar.f377979d && this.f377980e == bVar.f377980e && o.b(this.f377981f, bVar.f377981f);
    }

    @Override // t25.c
    public int b(j thisItem, j otherItem, c other) {
        o.g(thisItem, "thisItem");
        o.g(otherItem, "otherItem");
        o.g(other, "other");
        if (!(other instanceof b)) {
            return 0;
        }
        int i16 = thisItem.f351529e;
        int i17 = o.i(i16, otherItem.f351529e);
        if (i17 != 0) {
            return i17;
        }
        h hVar = j.G;
        if (i16 == j.S) {
            return o.i(this.f377979d, ((b) other).f377979d);
        }
        b bVar = (b) other;
        int i18 = o.i(this.f377980e, bVar.f377980e);
        return i18 != 0 ? i18 : this.f377981f.compareTo(bVar.f377981f);
    }

    @Override // t25.c
    public int c() {
        return this.f377980e;
    }

    @Override // t25.c
    public boolean d(j item) {
        o.g(item, "item");
        h hVar = j.G;
        return item.f351529e == j.S;
    }
}

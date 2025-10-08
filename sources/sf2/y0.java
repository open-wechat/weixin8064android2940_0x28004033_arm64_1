package sf2;

import android.text.SpannableString;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.it0;
import wq4.k04;
import wq4.z82;

/* loaded from: classes2.dex */
public class y0 implements c75.c, com.tencent.mm.plugin.finder.feed.model.internal.r0 {
    public ArrayList A;
    public String B;
    public FinderCommentInfo C;
    public final e0 D;

    /* renamed from: d */
    public ld0 f355659d;

    /* renamed from: e */
    public final boolean f355660e;

    /* renamed from: f */
    public final SpannableString f355661f;

    /* renamed from: g */
    public final SpannableString f355662g;

    /* renamed from: h */
    public boolean f355663h;

    /* renamed from: i */
    public final oh5.g f355664i;

    /* renamed from: m */
    public int f355665m;

    /* renamed from: n */
    public int f355666n;

    /* renamed from: o */
    public boolean f355667o;

    /* renamed from: p */
    public w0 f355668p;

    /* renamed from: q */
    public SpannableString f355669q;

    /* renamed from: r */
    public IEmojiInfo f355670r;

    /* renamed from: s */
    public final boolean f355671s;

    /* renamed from: t */
    public boolean f355672t;

    /* renamed from: u */
    public boolean f355673u;

    /* renamed from: v */
    public boolean f355674v;

    /* renamed from: w */
    public long f355675w;

    /* renamed from: x */
    public boolean f355676x;

    /* renamed from: y */
    public boolean f355677y;

    /* renamed from: z */
    public int f355678z;

    /* JADX WARN: Removed duplicated region for block: B:59:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public y0(com.tencent.mm.plugin.finder.storage.ld0 r15) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sf2.y0.<init>(com.tencent.mm.plugin.finder.storage.ld0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0129 A[Catch: all -> 0x0156, TryCatch #0 {, blocks: (B:138:0x008b, B:149:0x00dc, B:156:0x00ea, B:160:0x00f3, B:163:0x00ff, B:169:0x0129, B:170:0x0151, B:164:0x010a, B:167:0x0116, B:141:0x0093, B:143:0x009f, B:146:0x00b8), top: B:186:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.text.SpannableString a(sf2.y0 r15, android.content.Context r16, java.lang.String r17, boolean r18, boolean r19, java.lang.Boolean r20, di5.l r21, int r22, java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sf2.y0.a(sf2.y0, android.content.Context, java.lang.String, boolean, boolean, java.lang.Boolean, di5.l, int, java.lang.Object):android.text.SpannableString");
    }

    public final ld0 b() {
        return this.f355659d;
    }

    public final boolean c() {
        return this.f355672t;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 0;
    }

    public final SpannableString e() {
        return this.f355661f;
    }

    public final long f() {
        return this.f355659d.field_feedId;
    }

    public final ArrayList g() {
        return this.A;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f355659d.y0();
    }

    @Override // c75.c
    public int h() {
        if (this.f355671s && this.f355659d.r1()) {
            return 5;
        }
        return this.f355659d.d1() == 0 ? 1 : 2;
    }

    public String i() {
        return this.f355659d.j();
    }

    public final int j() {
        return this.f355678z;
    }

    public final SpannableString k() {
        return this.f355662g;
    }

    public final boolean m() {
        return this.f355673u;
    }

    public final boolean n() {
        return this.f355659d.f119979l1;
    }

    public final boolean o() {
        return this.f355660e;
    }

    public final boolean p(boolean z16) {
        return (this.f355665m == 0 || this.f355666n == 0) && !(z16 && ((Boolean) ((oh5.n) this.f355664i).getValue()).booleanValue());
    }

    public final void q(List list) {
        Object next;
        StringBuilder sb6 = new StringBuilder();
        Iterator it = list.iterator();
        long j16 = 0;
        long j17 = 0;
        while (it.hasNext()) {
            k04 k04Var = (k04) it.next();
            LinkedList<it0> mentioned_user_info = this.f355659d.D0().getMentioned_user_info();
            kotlin.jvm.internal.o.f(mentioned_user_info, "getMentioned_user_info(...)");
            Iterator<T> it5 = mentioned_user_info.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
                z82 z82Var = (z82) ((it0) next).getCustom(0);
                if (kotlin.jvm.internal.o.b(z82Var != null ? z82Var.getString(0) : null, k04Var.getString(0))) {
                    break;
                }
            }
            it0 it0Var = (it0) next;
            if (it0Var != null) {
                j16++;
                if (sb6.length() == 0) {
                    z82 z82Var2 = (z82) it0Var.getCustom(0);
                    sb6.append(z82Var2 != null ? z82Var2.getString(0) : null);
                } else {
                    sb6.append("#");
                    z82 z82Var3 = (z82) it0Var.getCustom(0);
                    sb6.append(z82Var3 != null ? z82Var3.getString(0) : null);
                }
            } else {
                j17++;
            }
        }
        e0 e0Var = this.D;
        e0Var.f355318a = j16;
        e0Var.f355319b = j17;
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        e0Var.getClass();
        e0Var.f355320c = string;
    }
}

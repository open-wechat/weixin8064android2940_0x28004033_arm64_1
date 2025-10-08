package ju2;

import android.graphics.Bitmap;
import android.util.Pair;
import com.tencent.mm.pluginsdk.ui.p1;
import com.tencent.mm.pluginsdk.ui.q1;
import com.tencent.mm.pluginsdk.ui.t1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import rt.e0;

/* loaded from: classes9.dex */
public class g implements p1, q1 {

    /* renamed from: d */
    public final List f284308d = new ArrayList();

    /* renamed from: e */
    public final p1 f284309e;

    public g(p1 p1Var) {
        this.f284309e = p1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap A6() {
        return this.f284309e.A6();
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public void Q4(t1 t1Var) {
        if (t1Var instanceof e0) {
            Pair pairB = b(t1Var.f180886m);
            boolean zBooleanValue = ((Boolean) pairB.second).booleanValue();
            String str = (String) pairB.first;
            if (!zBooleanValue) {
                t1Var.f180888o = new f(this, str, t1Var);
                this.f284309e.Q4(t1Var);
            } else {
                ((ArrayList) this.f284308d).add(new WeakReference(t1Var));
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.q1
    public boolean a(String str) {
        return false;
    }

    public final Pair b(String str) {
        return new Pair(str, Boolean.valueOf(str != null ? str.endsWith("@gamelifechatroom") : false));
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e0(String str) {
        Pair pairB = b(str);
        if (((Boolean) pairB.second).booleanValue()) {
            return e9(str, 0, 0, 0);
        }
        return this.f284309e.e0((String) pairB.first);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0047  */
    @Override // com.tencent.mm.pluginsdk.ui.p1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap e9(java.lang.String r3, int r4, int r5, int r6) {
        /*
            r2 = this;
            android.util.Pair r3 = r2.b(r3)
            java.lang.Object r0 = r3.first
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r3 = r3.second
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L95
            java.lang.Class<du2.g> r3 = du2.g.class
            bv4.m r4 = bv4.n0.c(r3)
            du2.g r4 = (du2.g) r4
            bu2.d r4 = (bu2.d) r4
            du2.h r4 = r4.fa(r0)
            r5 = 0
            if (r4 == 0) goto L2a
            hu2.e r4 = (hu2.e) r4
            java.lang.String r4 = r4.field_avatarURL
            if (r4 != 0) goto L4b
            goto L47
        L2a:
            java.lang.Class<hu2.h> r4 = hu2.h.class
            bv4.m r4 = bv4.n0.c(r4)
            hu2.h r4 = (hu2.h) r4
            java.util.List r4 = r4.d(r0)
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.L0(r4)
            if (r6 != 0) goto L4a
            r6 = 0
            java.lang.Object r4 = r4.get(r6)
            hu2.g r4 = (hu2.g) r4
            java.lang.String r4 = r4.field_avatarURL
            if (r4 != 0) goto L4b
        L47:
            java.lang.String r4 = ""
            goto L4b
        L4a:
            r4 = r5
        L4b:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "AvatarUrl =  "
            r6.<init>(r1)
            r6.append(r4)
            java.lang.String r6 = r6.toString()
            java.lang.String r1 = "ChatroomMemberPreloadManager.avatar"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r6, r5)
            if (r4 == 0) goto L84
            fj0.d r6 = ju2.h.f284310a
            ju2.a r1 = new ju2.a
            r1.<init>(r4)
            gj0.c r4 = r6.a(r1)
            java.lang.Object r6 = r4.e()
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            if (r6 == 0) goto L7a
            boolean r1 = r6.isRecycled()
            if (r1 != 0) goto L7a
            return r6
        L7a:
            ju2.e r6 = new ju2.e
            r6.<init>(r2)
            r4.f247285d = r6
            r4.a()
        L84:
            bv4.m r3 = bv4.n0.c(r3)
            du2.g r3 = (du2.g) r3
            ju2.d r4 = new ju2.d
            r4.<init>(r2, r0)
            bu2.d r3 = (bu2.d) r3
            r3.aa(r0, r4)
            return r5
        L95:
            com.tencent.mm.pluginsdk.ui.p1 r3 = r2.f284309e
            android.graphics.Bitmap r3 = r3.e9(r0, r4, r5, r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ju2.g.e9(java.lang.String, int, int, int):android.graphics.Bitmap");
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap loadBitmap(String str) {
        Pair pairB = b(str);
        if (((Boolean) pairB.second).booleanValue()) {
            return e9(str, 0, 0, 0);
        }
        return this.f284309e.loadBitmap((String) pairB.first);
    }
}

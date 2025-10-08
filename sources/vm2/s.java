package vm2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderJumperView;

/* loaded from: classes2.dex */
public final class s extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AppCompatActivity activity, FinderJumperView jumpView) {
        super(activity, jumpView);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    @Override // vm2.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(com.tencent.mm.protocal.protobuf.FinderJumpInfo r8) throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            java.lang.String r0 = "jumpInfo"
            kotlin.jvm.internal.o.g(r8, r0)
            super.d(r8)
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r8 = r7.f384641f
            r0 = 2
            r1 = 0
            r2 = 1
            r3 = 0
            if (r8 == 0) goto L42
            java.util.LinkedList r8 = r8.getStyle()
            if (r8 == 0) goto L42
            java.util.Iterator r8 = r8.iterator()
        L1a:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto L34
            java.lang.Object r4 = r8.next()
            r5 = r4
            wq4.w26 r5 = (wq4.w26) r5
            int r5 = r5.getInteger(r0)
            r6 = 5
            if (r5 != r6) goto L30
            r5 = r2
            goto L31
        L30:
            r5 = r1
        L31:
            if (r5 == 0) goto L1a
            goto L35
        L34:
            r4 = r3
        L35:
            wq4.w26 r4 = (wq4.w26) r4
            if (r4 == 0) goto L42
            r8 = 8
            com.tencent.mm.protobuf.f r8 = r4.getCustom(r8)
            wq4.as r8 = (wq4.as) r8
            goto L43
        L42:
            r8 = r3
        L43:
            if (r8 == 0) goto L4a
            java.lang.String r4 = r8.getString(r2)
            goto L4b
        L4a:
            r4 = r3
        L4b:
            if (r4 == 0) goto L56
            int r4 = r4.length()
            if (r4 != 0) goto L54
            goto L56
        L54:
            r4 = r1
            goto L57
        L56:
            r4 = r2
        L57:
            if (r4 == 0) goto L63
            r8 = 2131766663(0x7f102d87, float:1.9164522E38)
            androidx.appcompat.app.AppCompatActivity r2 = r7.f384639d
            java.lang.String r8 = r2.getString(r8)
            goto L6d
        L63:
            if (r8 == 0) goto L6b
            java.lang.String r8 = r8.getString(r2)
            if (r8 != 0) goto L6d
        L6b:
            java.lang.String r8 = ""
        L6d:
            kotlin.jvm.internal.o.d(r8)
            com.tencent.mm.plugin.finder.view.FinderJumperView r2 = r7.f384640e
            com.tencent.mm.plugin.finder.view.FinderJumperView.c(r2, r8, r1, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vm2.s.d(com.tencent.mm.protocal.protobuf.FinderJumpInfo):void");
    }

    @Override // vm2.b
    public void f() throws Resources.NotFoundException {
        super.f();
        FinderJumperView finderJumperView = this.f384640e;
        finderJumperView.setDefaultIconId(R.raw.vip_filled_new);
        finderJumperView.setFilledIconId(R.raw.vip_filled_new);
        Object obj = u3.j.f369215a;
        finderJumperView.setFilledIconColor(u3.f.a(this.f384639d, R.color.aic));
        finderJumperView.setFilledTextColor(false);
    }

    @Override // vm2.b
    public void k() {
        hp2.j.f264186a.a(this.f384639d, ph5.b0.c(new hp2.f(2, R.color.Red_100, 0, new r(this), null, 20, null)), null);
    }
}

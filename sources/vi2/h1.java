package vi2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.component.UIComponent;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class h1 extends UIComponent implements b32.k1, vm2.i0 {

    /* renamed from: d */
    public boolean f382266d;

    /* renamed from: e */
    public final Map f382267e;

    /* renamed from: f */
    public vm2.j0 f382268f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f382267e = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final vm2.j0 B3(int r7, int r8) {
        /*
            r6 = this;
            java.util.Map r0 = r6.f382267e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r2 = r0.get(r1)
            if (r2 != 0) goto Lf3
            java.lang.String r2 = "findViewById(...)"
            r3 = 2131300405(0x7f091035, float:1.8218839E38)
            r4 = 1
            if (r7 == r4) goto Ld7
            r5 = 6
            if (r7 == r5) goto Lc0
            r5 = 13
            if (r7 == r5) goto La9
            r5 = 34
            if (r7 == r5) goto L91
            r5 = 52
            if (r7 == r5) goto L7a
            r5 = 76
            if (r7 == r5) goto L91
            r5 = 57
            if (r7 == r5) goto L63
            r5 = 58
            if (r7 == r5) goto L63
            if (r8 != r4) goto L4b
            vm2.m r7 = new vm2.m
            androidx.appcompat.app.AppCompatActivity r8 = r6.getActivity()
            androidx.appcompat.app.AppCompatActivity r4 = r6.getActivity()
            android.view.View r3 = r4.findViewById(r3)
            kotlin.jvm.internal.o.f(r3, r2)
            com.tencent.mm.plugin.finder.view.FinderJumperView r3 = (com.tencent.mm.plugin.finder.view.FinderJumperView) r3
            r7.<init>(r8, r3)
            goto Led
        L4b:
            vm2.n r7 = new vm2.n
            androidx.appcompat.app.AppCompatActivity r8 = r6.getActivity()
            androidx.appcompat.app.AppCompatActivity r4 = r6.getActivity()
            android.view.View r3 = r4.findViewById(r3)
            kotlin.jvm.internal.o.f(r3, r2)
            com.tencent.mm.plugin.finder.view.FinderJumperView r3 = (com.tencent.mm.plugin.finder.view.FinderJumperView) r3
            r7.<init>(r8, r3)
            goto Led
        L63:
            vm2.w r8 = new vm2.w
            androidx.appcompat.app.AppCompatActivity r4 = r6.getActivity()
            androidx.appcompat.app.AppCompatActivity r5 = r6.getActivity()
            android.view.View r3 = r5.findViewById(r3)
            kotlin.jvm.internal.o.f(r3, r2)
            com.tencent.mm.plugin.finder.view.FinderJumperView r3 = (com.tencent.mm.plugin.finder.view.FinderJumperView) r3
            r8.<init>(r4, r3, r7)
            goto La7
        L7a:
            vm2.s r7 = new vm2.s
            androidx.appcompat.app.AppCompatActivity r8 = r6.getActivity()
            androidx.appcompat.app.AppCompatActivity r4 = r6.getActivity()
            android.view.View r3 = r4.findViewById(r3)
            kotlin.jvm.internal.o.f(r3, r2)
            com.tencent.mm.plugin.finder.view.FinderJumperView r3 = (com.tencent.mm.plugin.finder.view.FinderJumperView) r3
            r7.<init>(r8, r3)
            goto Led
        L91:
            vm2.b0 r8 = new vm2.b0
            androidx.appcompat.app.AppCompatActivity r4 = r6.getActivity()
            androidx.appcompat.app.AppCompatActivity r5 = r6.getActivity()
            android.view.View r3 = r5.findViewById(r3)
            kotlin.jvm.internal.o.f(r3, r2)
            com.tencent.mm.plugin.finder.view.FinderJumperView r3 = (com.tencent.mm.plugin.finder.view.FinderJumperView) r3
            r8.<init>(r4, r3, r7)
        La7:
            r2 = r8
            goto Lee
        La9:
            vm2.h0 r7 = new vm2.h0
            androidx.appcompat.app.AppCompatActivity r8 = r6.getActivity()
            androidx.appcompat.app.AppCompatActivity r4 = r6.getActivity()
            android.view.View r3 = r4.findViewById(r3)
            kotlin.jvm.internal.o.f(r3, r2)
            com.tencent.mm.plugin.finder.view.FinderJumperView r3 = (com.tencent.mm.plugin.finder.view.FinderJumperView) r3
            r7.<init>(r8, r3)
            goto Led
        Lc0:
            vm2.q r7 = new vm2.q
            androidx.appcompat.app.AppCompatActivity r8 = r6.getActivity()
            androidx.appcompat.app.AppCompatActivity r4 = r6.getActivity()
            android.view.View r3 = r4.findViewById(r3)
            kotlin.jvm.internal.o.f(r3, r2)
            com.tencent.mm.plugin.finder.view.FinderJumperView r3 = (com.tencent.mm.plugin.finder.view.FinderJumperView) r3
            r7.<init>(r8, r3)
            goto Led
        Ld7:
            vm2.m r7 = new vm2.m
            androidx.appcompat.app.AppCompatActivity r8 = r6.getActivity()
            androidx.appcompat.app.AppCompatActivity r4 = r6.getActivity()
            android.view.View r3 = r4.findViewById(r3)
            kotlin.jvm.internal.o.f(r3, r2)
            com.tencent.mm.plugin.finder.view.FinderJumperView r3 = (com.tencent.mm.plugin.finder.view.FinderJumperView) r3
            r7.<init>(r8, r3)
        Led:
            r2 = r7
        Lee:
            r2.f384642g = r6
            r0.put(r1, r2)
        Lf3:
            vm2.j0 r2 = (vm2.j0) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vi2.h1.B3(int, int):vm2.j0");
    }

    public final void C3() {
        FinderJumpInfo finderJumpInfoG0;
        q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(getActivity()), false, 2, null);
        if (bVarT == null || (finderJumpInfoG0 = bVarT.G0()) == null) {
            return;
        }
        ((vm2.b) B3(52, 0)).h(finderJumpInfoG0);
    }

    public final void D3(FinderJumpInfo finderJumpInfo, boolean z16) {
        vm2.j0 j0Var = this.f382268f;
        if (j0Var != null) {
            vm2.j0.a(j0Var, null, 1, null);
        }
        if (finderJumpInfo != null) {
            this.f382268f = B3(finderJumpInfo.getBusiness_type(), finderJumpInfo.getBusiness_category());
        }
        vm2.j0 j0Var2 = this.f382268f;
        if (j0Var2 != null) {
            ((vm2.b) j0Var2).h(finderJumpInfo);
        }
        this.f382266d = z16;
    }

    @Override // b32.k1
    public void L0(q12.b account) {
        kotlin.jvm.internal.o.g(account, "account");
        vm2.j0 j0Var = this.f382268f;
        b32.k1 k1Var = j0Var instanceof b32.k1 ? (b32.k1) j0Var : null;
        if (k1Var != null) {
            k1Var.L0(account);
        }
    }
}

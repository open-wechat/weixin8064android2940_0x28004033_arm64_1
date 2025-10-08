package xm2;

import com.tencent.mm.mmpostprocessing.MMPostProcessing;
import java.util.HashMap;
import java.util.Objects;
import java.util.Stack;

/* loaded from: classes14.dex */
public final class j5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f424985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f424986e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f424987f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o5 f424988g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f424989h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ s5 f424990i;

    public j5(int i16, String str, String str2, o5 o5Var, di5.l lVar, s5 s5Var) {
        this.f424985d = i16;
        this.f424986e = str;
        this.f424987f = str2;
        this.f424988g = o5Var;
        this.f424989h = lVar;
        this.f424990i = s5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r5 r5Var;
        long jCreatePipelineState;
        q5 q5Var;
        o5 o5Var = this.f424988g;
        Objects.toString(o5Var);
        boolean z16 = o5Var.f425098a;
        di5.l lVar = this.f424989h;
        if (z16) {
            lVar.invoke(Boolean.TRUE);
            return;
        }
        o5Var.f425098a = true;
        s5 s5Var = this.f424990i;
        HashMap map = s5Var.f425171d;
        int i16 = this.f424985d;
        Stack stack = (Stack) map.get(Integer.valueOf(i16));
        if (stack == null || stack.empty()) {
            long jCreateStrategyPostProcessor = s5Var.f425170c.createStrategyPostProcessor(i16, this.f424986e, this.f424987f);
            if (jCreateStrategyPostProcessor == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderThumbPlayerPostProcessor", "Failed to create strategy post processor", null);
                r5Var = null;
            } else {
                r5Var = new r5(i16, jCreateStrategyPostProcessor);
            }
        } else {
            Object objPop = stack.pop();
            kotlin.jvm.internal.o.f(objPop, "pop(...)");
            r5Var = new r5(i16, ((Number) objPop).longValue());
        }
        o5Var.f425099b = r5Var;
        if (o5Var.f425099b == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderThumbPlayerPostProcessor", "Failed to create strategy post processor. strategy=" + i16, null);
            lVar.invoke(Boolean.FALSE);
            return;
        }
        Stack stack2 = s5Var.f425173f;
        if (stack2.empty()) {
            jCreatePipelineState = s5Var.f425170c.createPipelineState();
        } else {
            Object objPop2 = stack2.pop();
            kotlin.jvm.internal.o.f(objPop2, "pop(...)");
            jCreatePipelineState = ((Number) objPop2).longValue();
        }
        o5Var.f425100c = jCreatePipelineState;
        if (o5Var.f425100c == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderThumbPlayerPostProcessor", "Failed to create pipeline state", null);
            lVar.invoke(Boolean.FALSE);
            return;
        }
        Stack stack3 = s5Var.f425172e;
        if (stack3.empty()) {
            MMPostProcessing mMPostProcessing = s5Var.f425170c;
            long jCreateInputTexture = mMPostProcessing.createInputTexture();
            if (jCreateInputTexture == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderThumbPlayerPostProcessor", "Failed to create input texture", null);
                q5Var = null;
            } else {
                q5Var = new q5(jCreateInputTexture, mMPostProcessing.getInputTextureId(jCreateInputTexture), s5Var.f425169b);
            }
        } else {
            q5Var = (q5) stack3.pop();
        }
        if (q5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderThumbPlayerPostProcessor", "Failed to create input texture", null);
            lVar.invoke(Boolean.FALSE);
            return;
        }
        q5Var.f425130d = o5Var.f425105h;
        o5Var.f425103f.set(q5Var.f425129c);
        o5Var.f425101d = q5Var;
        Objects.toString(o5Var);
        lVar.invoke(Boolean.TRUE);
    }
}

package se2;

import android.view.View;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f355166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f355167e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f355168f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f355167e = zVar;
        this.f355168f = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(se2.z r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof se2.x
            if (r0 == 0) goto L13
            r0 = r7
            se2.x r0 = (se2.x) r0
            int r1 = r0.f355164f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f355164f = r1
            goto L18
        L13:
            se2.x r0 = new se2.x
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f355163e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f355164f
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r6 = r0.f355162d
            se2.z r6 = (se2.z) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto La4
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            com.tencent.mm.view.MMPAGView r7 = r6.f355178r
            if (r7 != 0) goto L73
            com.tencent.mm.view.MMPAGView r7 = new com.tencent.mm.view.MMPAGView
            android.view.ViewGroup r2 = r6.f3734d
            android.content.Context r2 = r2.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.o.f(r2, r4)
            r7.<init>(r2)
            r6.f355178r = r7
            s65.k2 r7 = s65.k2.f352543a
            s65.i2[] r7 = s65.i2.f352507d
            com.tencent.mm.view.MMPAGView r7 = r6.f355178r
            if (r7 == 0) goto L60
            x52.nl r2 = x52.nl.f420402a
            s65.x5 r4 = s65.x5.f352673a2
            boolean r2 = r2.a(r4)
            r7.o(r2)
        L60:
            se2.r r7 = new se2.r
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r6)
            r7.<init>(r6, r2)
            r6.f355180t = r7
            com.tencent.mm.view.MMPAGView r2 = r6.f355178r
            if (r2 == 0) goto L73
            r2.a(r7)
        L73:
            android.widget.FrameLayout r7 = r6.f355177q
            r2 = 0
            r4 = -1
            if (r7 == 0) goto L82
            com.tencent.mm.view.MMPAGView r5 = r6.f355178r
            int r7 = r7.indexOfChild(r5)
            if (r7 != r4) goto L82
            r2 = r3
        L82:
            if (r2 == 0) goto Lb7
            android.widget.FrameLayout$LayoutParams r7 = new android.widget.FrameLayout$LayoutParams
            r7.<init>(r4, r4)
            com.tencent.mm.view.MMPAGView r2 = r6.f355178r
            if (r2 != 0) goto L8e
            goto L91
        L8e:
            r2.setLayoutParams(r7)
        L91:
            com.tencent.mm.view.MMPAGView r7 = r6.f355178r
            if (r7 == 0) goto La6
            hd2.t r2 = hd2.t.f260675a
            hd2.h r4 = hd2.h.f260634n
            r0.f355162d = r6
            r0.f355164f = r3
            java.lang.Object r7 = r2.d(r4, r7, r0)
            if (r7 != r1) goto La4
            return r1
        La4:
            oh5.f0 r7 = (oh5.f0) r7
        La6:
            android.widget.FrameLayout r7 = r6.f355177q
            if (r7 == 0) goto Laf
            com.tencent.mm.view.MMPAGView r0 = r6.f355178r
            r7.addView(r0)
        Laf:
            android.widget.FrameLayout r6 = r6.f355177q
            if (r6 != 0) goto Lb4
            goto Lb7
        Lb4:
            r6.setClickable(r3)
        Lb7:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: se2.y.a(se2.z, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f355167e, this.f355168f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        MMPAGView mMPAGView;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f355166d;
        z zVar = this.f355167e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MMPAGView mMPAGView2 = zVar.f355178r;
            if ((mMPAGView2 != null && mMPAGView2.f()) && (mMPAGView = zVar.f355178r) != null) {
                mMPAGView.n();
            }
            this.f355166d = 1;
            if (a(zVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        zVar.K0(0);
        View view = zVar.f355181u;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveLotteryCardPlugin$showLottering$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveLotteryCardPlugin$showLottering$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        r rVar = zVar.f355180t;
        if (rVar != null) {
            di5.a callback = this.f355168f;
            kotlin.jvm.internal.o.g(callback, "callback");
            rVar.f355099f = callback;
        }
        MMPAGView mMPAGView3 = zVar.f355178r;
        if (mMPAGView3 != null) {
            mMPAGView3.setProgress(0.0d);
        }
        MMPAGView mMPAGView4 = zVar.f355178r;
        if (mMPAGView4 != null) {
            mMPAGView4.d();
        }
        MMPAGView mMPAGView5 = zVar.f355178r;
        if (mMPAGView5 != null) {
            mMPAGView5.g();
        }
        return oh5.f0.f319900a;
    }
}
